import './EmptyState.css';

import React from 'react';

const DefaultIcon = () => (
    <svg
        className="empty-default-icon"
        width="64"
        height="64"
        viewBox="0 0 24 24"
        fill="none"
        stroke="currentColor"
        strokeWidth="1.5"
        strokeLinecap="round"
        strokeLinejoin="round"
    >
        <path d="M22 19a2 2 0 0 1-2 2H4a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h5l2 3h9a2 2 0 0 1 2 2z" />
        <line x1="9" y1="14" x2="15" y2="14" />
    </svg>
);

const EmptyState = ({
    icon,
    title = 'No data found',
    description = 'There are no items to display at this time.',
    actionText,
    onAction,
}) => {
    return (
        <div className="empty-state">
            <div className="empty-icon">
                {icon || <DefaultIcon />}
            </div>
            <h3 className="empty-title">{title}</h3>
            <p className="empty-description">{description}</p>
            {actionText && onAction && (
                <button className="empty-action-btn" onClick={onAction}>
                    {actionText}
                </button>
            )}
        </div>
    );
};

export default EmptyState;
