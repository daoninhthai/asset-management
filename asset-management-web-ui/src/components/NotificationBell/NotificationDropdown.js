import React, { useEffect, useState } from 'react';
import './NotificationDropdown.css';
import { Link } from 'react-router-dom';
import axios from 'axios';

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
    if (diffMins < 60) return `${diffMins}m ago`;
    if (diffHours < 24) return `${diffHours}h ago`;
    if (diffDays < 7) return `${diffDays}d ago`;
    return date.toLocaleDateString('vi-VN');
};

const NotificationDropdown = ({ onClose, onMarkAllRead }) => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const [notifications, setNotifications] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        axios.get(rootAPI + '/notifications?limit=5', {
            headers: { Authorization: Authentoken }
        })
            .then((response) => {
                setNotifications(response.data);
                setLoading(false);
            })
            .catch((error) => {
                console.log(error);
                setLoading(false);
            });

    }, []);

    const handleMarkAllAsRead = () => {
        axios.put(rootAPI + '/notifications/mark-all-read', {}, {
            headers: { Authorization: Authentoken }
        })
            .then(() => {
                setNotifications(notifications.map(n => ({ ...n, read: true })));
                if (onMarkAllRead) onMarkAllRead();
            })
            .catch((error) => {
                console.log(error);
            });
    };

    const handleMarkAsRead = (id) => {
        axios.put(rootAPI + `/notifications/${id}/read`, {}, {
            headers: { Authorization: Authentoken }
        })
            .then(() => {
                setNotifications(notifications.map(n =>
                    n.id === id ? { ...n, read: true } : n
                ));
            })
            .catch((error) => {
                console.log(error);
            });
    };

    return (
        <div className="notification-dropdown">
            <div className="notification-dropdown-header">
                <h6 className="notification-dropdown-title">Notifications</h6>
                <button
                    className="notification-mark-all-btn"
                    onClick={handleMarkAllAsRead}
                >
                    Mark all as read
                </button>
            </div>
            <div className="notification-dropdown-body">
                {loading ? (
                    <div className="notification-dropdown-empty">Loading...</div>
                ) : notifications.length === 0 ? (
                    <div className="notification-dropdown-empty">No notifications</div>
                ) : (
                    notifications.map((notification) => (
                        <div
                            key={notification.id}
                            className={`notification-item ${!notification.read ? 'notification-unread' : ''}`}
                            onClick={() => handleMarkAsRead(notification.id)}
                        >
                            <div className="notification-item-icon">
                                <i className={`bi ${getNotificationIcon(notification.type)}`} />
                            </div>
                            <div className="notification-item-content">
                                <p className="notification-item-title">{notification.title}</p>
                                <span className="notification-time">
                                    {getRelativeTime(notification.createdAt)}
                                </span>
                            </div>
                        </div>
                    ))
                )}
            </div>
            <div className="notification-dropdown-footer">
                <Link to="/notifications" className="notification-view-all" onClick={onClose}>
                    View All Notifications
                </Link>
            </div>
        </div>
    );
};

export default NotificationDropdown;
