import './LoadingSpinner.css';

import React from 'react';

const SIZES = {
    sm: 24,
    md: 40,
    lg: 64,
};

const LoadingSpinner = ({ size = 'md', overlay = false }) => {
    const dimension = SIZES[size] || SIZES.md;

    const spinner = (
        <div
            className={`spinner spinner-${size}`}
            style={{ width: dimension, height: dimension }}
            role="status"
            aria-label="Loading"
        >
            <span className="spinner-sr-only">Loading...</span>
        </div>
    );

    if (overlay) {
        return (
            <div className="spinner-overlay">
                {spinner}
            </div>
        );
    }

    return spinner;
};

export default LoadingSpinner;
