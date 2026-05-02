import React from 'react';

const SummaryCard = ({ title, value, icon, color }) => {
    return (
        <div className="summary-card" style={{ borderLeft: `4px solid ${color}` }}>
            <div className="summary-card-icon" style={{ color }}>
                <i className={`fas ${icon}`}></i>
            </div>
            <div className="summary-card-info">
                <h4>{title}</h4>
                <p>{value}</p>
            </div>
        </div>
    );
};

export default SummaryCard;
