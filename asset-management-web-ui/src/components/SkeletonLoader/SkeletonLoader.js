import './SkeletonLoader.css';

import React from 'react';

const SkeletonRow = () => (
    <div className="skeleton-table-row">
        <div className="skeleton-cell skeleton-shimmer" style={{ width: '10%' }}></div>
        <div className="skeleton-cell skeleton-shimmer" style={{ width: '25%' }}></div>
        <div className="skeleton-cell skeleton-shimmer" style={{ width: '35%' }}></div>
        <div className="skeleton-cell skeleton-shimmer" style={{ width: '20%' }}></div>
        <div className="skeleton-cell skeleton-shimmer" style={{ width: '10%' }}></div>
    </div>
);

const SkeletonCard = () => (
    <div className="skeleton-card">
        <div className="skeleton-circle skeleton-shimmer"></div>
        <div className="skeleton-text skeleton-shimmer" style={{ width: '80%' }}></div>
        <div className="skeleton-text skeleton-shimmer" style={{ width: '60%' }}></div>
        <div className="skeleton-text skeleton-shimmer" style={{ width: '40%' }}></div>
    </div>
);

const SkeletonText = ({ rows = 3 }) => (
    <div className="skeleton-text-block">
        {Array.from({ length: rows }).map((_, i) => (
            <div
                key={i}
                className="skeleton-text skeleton-shimmer"
                style={{ width: i === rows - 1 ? '60%' : '100%' }}
            ></div>
        ))}
    </div>
);

const SkeletonLoader = ({ type = 'table', rows = 5 }) => {
    if (type === 'card') {
        return (
            <div className="skeleton-loader skeleton-card-grid">
                {Array.from({ length: rows }).map((_, i) => (
                    <SkeletonCard key={i} />
                ))}
            </div>
        );
    }

    if (type === 'text') {
        return (
            <div className="skeleton-loader">
                <SkeletonText rows={rows} />
            </div>
        );
    }

    return (
        <div className="skeleton-loader">
            {Array.from({ length: rows }).map((_, i) => (
                <SkeletonRow key={i} />
            ))}
        </div>
    );
};

export default SkeletonLoader;
