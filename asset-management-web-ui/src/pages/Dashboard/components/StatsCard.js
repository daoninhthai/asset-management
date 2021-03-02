import React from 'react';
import './StatsCard.css';

const StatsCard = ({ title, value, icon, color, trend }) => {
    const getTrendIcon = () => {
        if (trend === 0 || trend === undefined || trend === null) {
            return null;
        }
        if (trend > 0) {
            return (
                <span className="stats-trend stats-trend-up">
                    <i className="bi bi-arrow-up-short" />
                    {Math.abs(trend)}%
                </span>
            );
        }
        return (
            <span className="stats-trend stats-trend-down">
                <i className="bi bi-arrow-down-short" />
                {Math.abs(trend)}%
            </span>
        );
    };

    const formatValue = (val) => {
        if (val >= 1000) {
            return (val / 1000).toFixed(1) + 'k';
        }
        return val;
    };

    return (
        <div className="stats-card" style={{ borderLeftColor: color }}>
            <div className="stats-card-content">
                <div className="stats-info">
                    <span className="stats-label">{title}</span>
                    <div className="stats-value-row">
                        <span className="stats-value">{formatValue(value)}</span>
                        {getTrendIcon()}
                    </div>
                </div>
                <div
                    className="stats-icon"
                    style={{ backgroundColor: color + '1A', color: color }}
                >
                    <i className={`bi ${icon}`} />
                </div>
            </div>
        </div>
    );
};

export default StatsCard;
