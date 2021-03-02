import React from 'react';
import './ActivityTimeline.css';

const getActionIcon = (action) => {
    switch (action) {
        case 'CREATE':
            return 'bi-plus-circle-fill';
        case 'UPDATE':
            return 'bi-pencil-fill';
        case 'DELETE':
            return 'bi-trash-fill';
        case 'ASSIGN':
            return 'bi-person-check-fill';
        case 'RETURN':
            return 'bi-arrow-return-left';
        case 'ACCEPT':
            return 'bi-check-circle-fill';
        case 'DECLINE':
            return 'bi-x-circle-fill';
        default:
            return 'bi-circle-fill';
    }
};

const getActionColor = (action) => {
    switch (action) {
        case 'CREATE':
            return '#198754';
        case 'UPDATE':
            return '#0d6efd';
        case 'DELETE':
            return '#dc3545';
        case 'ASSIGN':
            return '#6f42c1';
        case 'RETURN':
            return '#fd7e14';
        case 'ACCEPT':
            return '#198754';
        case 'DECLINE':
            return '#dc3545';
        default:
            return '#6c757d';
    }
};

const getRelativeTime = (timestamp) => {
    const now = new Date();
    const date = new Date(timestamp);
    const diffMs = now - date;
    const diffMins = Math.floor(diffMs / 60000);
    const diffHours = Math.floor(diffMs / 3600000);
    const diffDays = Math.floor(diffMs / 86400000);
    const diffWeeks = Math.floor(diffDays / 7);

    if (diffMins < 1) return 'Just now';
    if (diffMins < 60) return `${diffMins} minutes ago`;
    if (diffHours < 24) return `${diffHours} hours ago`;
    if (diffDays < 7) return `${diffDays} days ago`;
    if (diffWeeks < 4) return `${diffWeeks} weeks ago`;
    return date.toLocaleDateString('vi-VN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit'
    });
};

const ActivityTimeline = ({ activities }) => {
    if (!activities || activities.length === 0) {
        return <div className="text-center text-muted py-4">No activity to display</div>;
    }

    return (
        <div className="timeline">
            {activities.map((activity, index) => {
                const color = getActionColor(activity.action);
                return (
                    <div key={activity.id || index} className="timeline-item">
                        <div className="timeline-dot-wrapper">
                            <div className="timeline-dot" style={{ backgroundColor: color }}>
                                <i className={`bi ${getActionIcon(activity.action)}`} />
                            </div>
                            {index < activities.length - 1 && (
                                <div className="timeline-connector" />
                            )}
                        </div>
                        <div className="timeline-content">
                            <div className="timeline-content-card">
                                <div className="timeline-action-header">
                                    <span
                                        className="timeline-action-badge"
                                        style={{ backgroundColor: color + '1A', color: color }}
                                    >
                                        {activity.action}
                                    </span>
                                    <span className="timeline-timestamp">
                                        {getRelativeTime(activity.timestamp)}
                                    </span>
                                </div>
                                <p className="timeline-description">{activity.description}</p>
                                {activity.entityType && (
                                    <span className="timeline-entity">
                                        {activity.entityType}
                                        {activity.entityId ? ` #${activity.entityId}` : ''}
                                    </span>
                                )}
                            </div>
                        </div>
                    </div>
                );
            })}
        </div>
    );
};

export default ActivityTimeline;
