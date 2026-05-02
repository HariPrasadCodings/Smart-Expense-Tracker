import React, { useState, useEffect } from 'react';
import { getExpenses, deleteExpense, getCategories } from '../services/api';
import { useNavigate } from 'react-router-dom';
import { toast } from 'react-toastify';

const Expenses = () => {
    const [expenses, setExpenses] = useState([]);
    const [categories, setCategories] = useState([]);
    const [filters, setFilters] = useState({});
    const [loading, setLoading] = useState(true);
    const navigate = useNavigate();

    useEffect(() => {
        fetchExpenses();
        fetchCategories();
    }, []);

    const fetchExpenses = async (params = {}) => {
        setLoading(true);
        try {
            const cleanParams = Object.fromEntries(
                Object.entries(params).filter(([_, v]) => v !== '' && v !== undefined)
            );
            const res = await getExpenses(cleanParams);
            setExpenses(res.data);
        } catch (error) {
            console.error('Error fetching expenses:', error);
        }
        setLoading(false);
    };

    const fetchCategories = async () => {
        try {
            const res = await getCategories();
            setCategories(res.data);
        } catch (error) {
            console.error('Error fetching categories:', error);
        }
    };

    const handleDelete = async (id) => {
        if (!window.confirm('Delete this expense?')) return;
        try {
            await deleteExpense(id);
            toast.success('Expense deleted');
            fetchExpenses(filters);
        } catch (error) {
            toast.error('Error deleting expense');
        }
    };

    const handleFilter = (e) => {
        e.preventDefault();
        fetchExpenses(filters);
    };

    const clearFilters = () => {
        setFilters({});
        fetchExpenses();
    };

    return (
        <div className="expenses-page">
            <div className="page-header">
                <h2>Expenses</h2>
                <button className="btn btn-primary" onClick={() => navigate('/expenses/add')}>
                    <i className="fas fa-plus"></i> Add Expense
                </button>
            </div>

            <form className="filter-bar" onSubmit={handleFilter}>
                <select value={filters.category || ''} onChange={(e) => setFilters({...filters, category: e.target.value})}>
                    <option value="">All Categories</option>
                    {categories.map(cat => <option key={cat.id} value={cat.name}>{cat.name}</option>)}
                </select>
                <input type="date" placeholder="Start Date" value={filters.startDate || ''}
                    onChange={(e) => setFilters({...filters, startDate: e.target.value})} />
                <input type="date" placeholder="End Date" value={filters.endDate || ''}
                    onChange={(e) => setFilters({...filters, endDate: e.target.value})} />
                <input type="number" placeholder="Min Amount" value={filters.minAmount || ''}
                    onChange={(e) => setFilters({...filters, minAmount: e.target.value})} />
                <input type="number" placeholder="Max Amount" value={filters.maxAmount || ''}
                    onChange={(e) => setFilters({...filters, maxAmount: e.target.value})} />
                <button type="submit" className="btn btn-sm btn-primary">Apply</button>
                <button type="button" className="btn btn-sm btn-secondary" onClick={clearFilters}>Clear</button>
            </form>

            {loading ? (
                <div className="loading">Loading expenses...</div>
            ) : (
                <table className="expense-table">
                    <thead>
                        <tr>
                            <th>Date</th>
                            <th>Category</th>
                            <th>Description</th>
                            <th>Amount</th>
                            <th>Payment</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        {expenses.length > 0 ? expenses.map(exp => (
                            <tr key={exp.id}>
                                <td>{exp.date}</td>
                                <td><span className="category-chip">{exp.category}</span></td>
                                <td>{exp.description}</td>
                                <td className="amount-cell">Rs. {exp.amount.toFixed(2)}</td>
                                <td>{exp.paymentMethod}</td>
                                <td className="action-cell">
                                    <button className="icon-btn edit" onClick={() => navigate(`/expenses/edit/${exp.id}`)}>
                                        <i className="fas fa-edit"></i>
                                    </button>
                                    <button className="icon-btn delete" onClick={() => handleDelete(exp.id)}>
                                        <i className="fas fa-trash"></i>
                                    </button>
                                </td>
                            </tr>
                        )) : (
                            <tr><td colSpan="6" className="no-data">No expenses found</td></tr>
                        )}
                    </tbody>
                </table>
            )}
        </div>
    );
};

export default Expenses;
