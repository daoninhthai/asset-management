import React, { useEffect, useState } from 'react';
import './RecentActivity.css';
import axios from 'axios';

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
            return '#ffc107';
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

    if (diffMins < 1) return 'Just now';
    if (diffMins < 60) return `${diffMins}m ago`;
    if (diffHours < 24) return `${diffHours}h ago`;
    if (diffDays < 7) return `${diffDays}d ago`;
    return date.toLocaleDateString('vi-VN');
};

const RecentActivity = () => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const [activities, setActivities] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        axios.get(rootAPI + '/dashboard/recent-activities', {
            headers: { Authorization: Authentoken }
        })
            .then((response) => {
                setActivities(response.data);
                setLoading(false);
            })
            .catch((error) => {
                console.log(error);
                setLoading(false);
            });
    }, []);

    if (loading) {
        return <div className="text-center text-muted py-4">Loading activities...</div>;
    }

    if (activities.length === 0) {
        return <div className="text-center text-muted py-4">No recent activity</div>;
    }


    return (
        <div className="activity-feed">
            {activities.map((activity) => (
                <div
                    key={activity.id}
                    className="activity-item"
                    style={{ borderLeftColor: getActionColor(activity.action) }}
                >
                    <div className="activity-icon" style={{ color: getActionColor(activity.action) }}>
                        <i className={`bi ${getActionIcon(activity.action)}`} />
                    </div>
                    <div className="activity-content">
                        <p className="activity-description">{activity.description}</p>
                        <div className="activity-meta">
                            <span className="activity-performer">{activity.performedBy}</span>
                            <span className="activity-time">{getRelativeTime(activity.timestamp)}</span>
                        </div>
                    </div>
                </div>
            ))}
        </div>
    );
};

export default RecentActivity;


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

