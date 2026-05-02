import React, { useState, useEffect } from 'react';
import { getMonthlySummary, getCategoryWiseSummary } from '../services/api';
import SummaryCard from '../components/SummaryCard';
import CategoryPieChart from '../components/CategoryPieChart';
import BudgetAlert from '../components/BudgetAlert';

const Dashboard = () => {
    const [summary, setSummary] = useState(null);
    const [categoryData, setCategoryData] = useState([]);
    const [month, setMonth] = useState(new Date().getMonth() + 1);
    const [year, setYear] = useState(new Date().getFullYear());
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        fetchDashboardData();
    }, [month, year]);

    const fetchDashboardData = async () => {
        setLoading(true);
        try {
            const [summaryRes, categoryRes] = await Promise.all([
                getMonthlySummary(month, year),
                getCategoryWiseSummary(month, year)
            ]);
            setSummary(summaryRes.data);
            setCategoryData(categoryRes.data);
        } catch (error) {
            console.error('Error fetching dashboard data:', error);
        }
        setLoading(false);
    };

    const months = [
        'January', 'February', 'March', 'April', 'May', 'June',
        'July', 'August', 'September', 'October', 'November', 'December'
    ];

    if (loading) return <div className="loading">Loading dashboard...</div>;

    return (
        <div className="dashboard-page">
            <div className="dashboard-header">
                <h2>Dashboard</h2>
                <div className="date-selector">
                    <select value={month} onChange={(e) => setMonth(parseInt(e.target.value))}>
                        {months.map((m, i) => <option key={i} value={i + 1}>{m}</option>)}
                    </select>
                    <select value={year} onChange={(e) => setYear(parseInt(e.target.value))}>
                        {[2024, 2025, 2026].map(y => <option key={y} value={y}>{y}</option>)}
                    </select>
                </div>
            </div>

            {summary && (
                <div className="summary-cards">
                    <SummaryCard title="Total Expenses" value={`Rs. ${summary.totalExpense.toFixed(2)}`} icon="fa-money-bill-wave" color="#e74c3c" />
                    <SummaryCard title="Transactions" value={summary.totalTransactions} icon="fa-receipt" color="#3498db" />
                    <SummaryCard title="Average" value={`Rs. ${summary.averageExpense.toFixed(2)}`} icon="fa-chart-line" color="#f39c12" />
                    <SummaryCard title="Highest" value={`Rs. ${summary.highestExpense.toFixed(2)}`} icon="fa-arrow-up" color="#e67e22" />
                </div>
            )}

            <BudgetAlert categoryData={categoryData} />

            {categoryData.length > 0 && <CategoryPieChart data={categoryData} />}

            {categoryData.length > 0 && (
                <div className="category-table">
                    <h3>Category Details</h3>
                    <table>
                        <thead>
                            <tr>
                                <th>Category</th>
                                <th>Amount</th>
                                <th>Transactions</th>
                                <th>Percentage</th>
                                <th>Budget</th>
                                <th>Status</th>
                            </tr>
                        </thead>
                        <tbody>
                            {categoryData.map((cat, i) => (
                                <tr key={i}>
                                    <td>{cat.category}</td>
                                    <td>Rs. {cat.totalAmount.toFixed(2)}</td>
                                    <td>{cat.transactionCount}</td>
                                    <td>{cat.percentage.toFixed(1)}%</td>
                                    <td>Rs. {cat.budgetLimit.toFixed(2)}</td>
                                    <td>
                                        <span className={`status-tag ${cat.overBudget ? 'over' : 'within'}`}>
                                            {cat.overBudget ? 'Over Budget' : 'Within Budget'}
                                        </span>
                                    </td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                </div>
            )}
        </div>
    );
};

export default Dashboard;
