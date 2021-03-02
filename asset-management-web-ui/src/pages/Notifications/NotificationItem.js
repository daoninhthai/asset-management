import React from 'react';
import { Link } from 'react-router-dom';

const getNotificationIcon = (type) => {
    switch (type) {
        case 'ASSIGNMENT':
            return 'bi-clipboard-check';
        case 'RETURN':
            return 'bi-arrow-return-left';
        case 'MAINTENANCE':
            return 'bi-wrench';
        case 'SYSTEM':
            return 'bi-gear';
        default:
            return 'bi-bell';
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
    if (diffMins < 60) return `${diffMins} minutes ago`;
    if (diffHours < 24) return `${diffHours} hours ago`;
    if (diffDays < 7) return `${diffDays} days ago`;
    return date.toLocaleDateString('vi-VN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit'
    });
};

const getEntityLink = (notification) => {
    if (!notification.entityType || !notification.entityId) return null;
    switch (notification.entityType) {
        case 'ASSIGNMENT':
            return `/assignment`;
        case 'ASSET':
            return `/asset`;
        case 'USER':
            return `/user`;
        default:
            return null;
    }
};

const NotificationItem = ({ notification, onMarkAsRead }) => {
    const entityLink = getEntityLink(notification);

    const handleClick = () => {
        if (!notification.read) {
            onMarkAsRead(notification.id);
        }
    };

    const content = (
        <div
            className={`notification-list-item ${!notification.read ? 'unread' : ''}`}
            onClick={handleClick}
        >
            <div className="notification-list-icon">
                <i className={`bi ${getNotificationIcon(notification.type)}`} />
            </div>
            <div className="notification-list-content">
                <p className="notification-list-title">{notification.title}</p>
                <p className="notification-list-message">{notification.message}</p>
                <span className="notification-list-timestamp">
                    {getRelativeTime(notification.createdAt)}
                </span>
            </div>
        </div>
    );

    if (entityLink) {
        return (
            <Link to={entityLink} style={{ textDecoration: 'none', color: 'inherit' }}>
                {content}
            </Link>
        );
    }

    return content;
};

export default NotificationItem;
