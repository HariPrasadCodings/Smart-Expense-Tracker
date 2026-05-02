import axios from 'axios';

const API = axios.create({ baseURL: 'http://localhost:8080/api/v1' });

export const createExpense = (data) => API.post('/expenses', data);
export const getExpenses = (params) => API.get('/expenses', { params });
export const getExpenseById = (id) => API.get(`/expenses/${id}`);
export const updateExpense = (id, data) => API.put(`/expenses/${id}`, data);
export const deleteExpense = (id) => API.delete(`/expenses/${id}`);

export const getCategories = () => API.get('/categories');
export const createCategory = (data) => API.post('/categories', data);
export const updateCategory = (id, data) => API.put(`/categories/${id}`, data);
export const deleteCategory = (id) => API.delete(`/categories/${id}`);

export const getMonthlySummary = (month, year) =>
    API.get('/dashboard/summary', { params: { month, year } });
export const getCategoryWiseSummary = (month, year) =>
    API.get('/dashboard/category-wise', { params: { month, year } });
