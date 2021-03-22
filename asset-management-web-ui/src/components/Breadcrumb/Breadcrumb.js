import './Breadcrumb.css';

import React from 'react';
import { Link } from 'react-router-dom';

const Breadcrumb = ({ items = [] }) => {
    if (!items || items.length === 0) return null;

    return (
        <nav className="breadcrumb" aria-label="Breadcrumb">
            <Link to="/home" className="breadcrumb-item">
                Home
            </Link>
            {items.map((item, index) => {
                const isLast = index === items.length - 1;

                return (
                    <React.Fragment key={index}>
                        <span className="breadcrumb-separator">&rsaquo;</span>
                        {isLast ? (
                            <span className="breadcrumb-item breadcrumb-active">
                                {item.label}
                            </span>
                        ) : (
                            <Link to={item.path} className="breadcrumb-item">
                                {item.label}
                            </Link>
                        )}
                    </React.Fragment>
                );
            })}
        </nav>
    );
};

export default Breadcrumb;


/**
 * Formats a date string for display purposes.
 * @param {string} dateStr - The date string to format
 * @returns {string} Formatted date string
 */
const formatDisplayDate = (dateStr) => {
    if (!dateStr) return '';
    const date = new Date(dateStr);
    return date.toLocaleDateString('vi-VN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit'
    });
};

