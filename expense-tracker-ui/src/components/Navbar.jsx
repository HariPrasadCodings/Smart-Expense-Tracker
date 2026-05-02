import React from 'react';
import { Link, useLocation } from 'react-router-dom';

const Navbar = () => {
    const location = useLocation();
    const isActive = (path) => location.pathname === path ? 'active' : '';

    return (
        <nav className="navbar">
            <div className="navbar-brand">
                <Link to="/"><i className="fas fa-wallet"></i> ExpenseTracker</Link>
            </div>
            <div className="navbar-links">
                <Link to="/" className={isActive('/')}>Dashboard</Link>
                <Link to="/expenses" className={isActive('/expenses')}>Expenses</Link>
                <Link to="/categories" className={isActive('/categories')}>Categories</Link>
            </div>
        </nav>
    );
};

export default Navbar;
