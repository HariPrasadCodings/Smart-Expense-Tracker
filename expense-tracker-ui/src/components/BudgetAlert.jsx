import React from 'react';

const BudgetAlert = ({ categoryData }) => {
    const overBudgetItems = categoryData.filter(item => item.overBudget);

    if (overBudgetItems.length === 0) return null;

    return (
        <div className="budget-alert">
            <h3><i className="fas fa-exclamation-triangle"></i> Budget Alerts</h3>
            {overBudgetItems.map((item, index) => (
                <div key={index} className="alert-item">
                    <span className="alert-category">{item.category}</span>
                    <span className="alert-detail">
                        Spent Rs. {item.totalAmount.toFixed(2)} / Budget Rs. {item.budgetLimit.toFixed(2)}
                        <span className="alert-excess">
                            (Exceeded by Rs. {(item.totalAmount - item.budgetLimit).toFixed(2)})
                        </span>
                    </span>
                </div>
            ))}
        </div>
    );
};

export default BudgetAlert;
