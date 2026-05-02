import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { createExpense, updateExpense, getExpenseById, getCategories } from '../services/api';
import { toast } from 'react-toastify';

const AddExpense = () => {
    const { id } = useParams();
    const navigate = useNavigate();
    const isEdit = Boolean(id);

    const [form, setForm] = useState({
        amount: '', category: '', description: '', date: '', paymentMethod: 'UPI', userId: 'user1'
    });
    const [categories, setCategories] = useState([]);

    useEffect(() => {
        fetchCategories();
        if (isEdit) fetchExpense();
    }, [id]);

    const fetchCategories = async () => {
        try {
            const res = await getCategories();
            setCategories(res.data);
        } catch (error) {
            console.error('Error fetching categories:', error);
        }
    };

    const fetchExpense = async () => {
        try {
            const res = await getExpenseById(id);
            setForm(res.data);
        } catch (error) {
            toast.error('Error loading expense');
        }
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const data = { ...form, amount: parseFloat(form.amount) };
            if (isEdit) {
                await updateExpense(id, data);
                toast.success('Expense updated');
            } else {
                await createExpense(data);
                toast.success('Expense added');
            }
            navigate('/expenses');
        } catch (error) {
            const errors = error.response?.data?.errors;
            if (errors) {
                Object.values(errors).forEach(msg => toast.error(msg));
            } else {
                toast.error('Error saving expense');
            }
        }
    };

    return (
        <div className="add-expense-page">
            <h2>{isEdit ? 'Edit Expense' : 'Add Expense'}</h2>
            <form className="expense-form" onSubmit={handleSubmit}>
                <div className="form-group">
                    <label>Amount (Rs.)</label>
                    <input type="number" step="0.01" required value={form.amount}
                        onChange={(e) => setForm({...form, amount: e.target.value})} />
                </div>
                <div className="form-group">
                    <label>Category</label>
                    <select required value={form.category}
                        onChange={(e) => setForm({...form, category: e.target.value})}>
                        <option value="">Select Category</option>
                        {categories.map(cat => <option key={cat.id} value={cat.name}>{cat.name}</option>)}
                    </select>
                </div>
                <div className="form-group">
                    <label>Description</label>
                    <input type="text" value={form.description}
                        onChange={(e) => setForm({...form, description: e.target.value})} />
                </div>
                <div className="form-group">
                    <label>Date</label>
                    <input type="date" required value={form.date}
                        onChange={(e) => setForm({...form, date: e.target.value})} />
                </div>
                <div className="form-group">
                    <label>Payment Method</label>
                    <select value={form.paymentMethod}
                        onChange={(e) => setForm({...form, paymentMethod: e.target.value})}>
                        <option value="UPI">UPI</option>
                        <option value="CASH">Cash</option>
                        <option value="CREDIT_CARD">Credit Card</option>
                        <option value="DEBIT_CARD">Debit Card</option>
                    </select>
                </div>
                <div className="form-actions">
                    <button type="submit" className="btn btn-primary">
                        {isEdit ? 'Update' : 'Add'} Expense
                    </button>
                    <button type="button" className="btn btn-secondary" onClick={() => navigate('/expenses')}>
                        Cancel
                    </button>
                </div>
            </form>
        </div>
    );
};

export default AddExpense;
