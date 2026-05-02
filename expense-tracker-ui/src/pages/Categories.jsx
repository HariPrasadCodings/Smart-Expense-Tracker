import React, { useState, useEffect } from 'react';
import { getCategories, createCategory, updateCategory, deleteCategory } from '../services/api';
import { toast } from 'react-toastify';

const Categories = () => {
    const [categories, setCategories] = useState([]);
    const [showForm, setShowForm] = useState(false);
    const [editId, setEditId] = useState(null);
    const [form, setForm] = useState({ name: '', icon: 'fa-tag', color: '#3498db', budgetLimit: '' });

    useEffect(() => { fetchCategories(); }, []);

    const fetchCategories = async () => {
        try {
            const res = await getCategories();
            setCategories(res.data);
        } catch (error) {
            console.error('Error fetching categories:', error);
        }
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const data = { ...form, budgetLimit: parseFloat(form.budgetLimit) };
            if (editId) {
                await updateCategory(editId, data);
                toast.success('Category updated');
            } else {
                await createCategory(data);
                toast.success('Category created');
            }
            resetForm();
            fetchCategories();
        } catch (error) {
            toast.error('Error saving category');
        }
    };

    const handleEdit = (cat) => {
        setForm({ name: cat.name, icon: cat.icon, color: cat.color, budgetLimit: cat.budgetLimit });
        setEditId(cat.id);
        setShowForm(true);
    };

    const handleDelete = async (id) => {
        if (!window.confirm('Delete this category?')) return;
        try {
            await deleteCategory(id);
            toast.success('Category deleted');
            fetchCategories();
        } catch (error) {
            toast.error('Error deleting category');
        }
    };

    const resetForm = () => {
        setForm({ name: '', icon: 'fa-tag', color: '#3498db', budgetLimit: '' });
        setEditId(null);
        setShowForm(false);
    };

    return (
        <div className="categories-page">
            <div className="page-header">
                <h2>Categories</h2>
                <button className="btn btn-primary" onClick={() => { resetForm(); setShowForm(!showForm); }}>
                    <i className="fas fa-plus"></i> Add Category
                </button>
            </div>

            {showForm && (
                <form className="category-form" onSubmit={handleSubmit}>
                    <input type="text" placeholder="Category Name" required value={form.name}
                        onChange={(e) => setForm({...form, name: e.target.value})} />
                    <input type="text" placeholder="Icon (e.g., fa-utensils)" value={form.icon}
                        onChange={(e) => setForm({...form, icon: e.target.value})} />
                    <input type="color" value={form.color}
                        onChange={(e) => setForm({...form, color: e.target.value})} />
                    <input type="number" placeholder="Budget Limit" required value={form.budgetLimit}
                        onChange={(e) => setForm({...form, budgetLimit: e.target.value})} />
                    <button type="submit" className="btn btn-sm btn-primary">
                        {editId ? 'Update' : 'Create'}
                    </button>
                    <button type="button" className="btn btn-sm btn-secondary" onClick={resetForm}>Cancel</button>
                </form>
            )}

            <div className="categories-grid">
                {categories.map(cat => (
                    <div key={cat.id} className="category-card" style={{ borderLeft: `4px solid ${cat.color}` }}>
                        <div className="category-card-header">
                            <i className={`fas ${cat.icon}`} style={{ color: cat.color, fontSize: '1.5rem' }}></i>
                            <h3>{cat.name}</h3>
                        </div>
                        <p className="budget-info">Budget: Rs. {cat.budgetLimit?.toFixed(2) || '0.00'}</p>
                        <div className="category-actions">
                            <button className="icon-btn edit" onClick={() => handleEdit(cat)}>
                                <i className="fas fa-edit"></i>
                            </button>
                            <button className="icon-btn delete" onClick={() => handleDelete(cat.id)}>
                                <i className="fas fa-trash"></i>
                            </button>
                        </div>
                    </div>
                ))}
            </div>
        </div>
    );
};

export default Categories;
