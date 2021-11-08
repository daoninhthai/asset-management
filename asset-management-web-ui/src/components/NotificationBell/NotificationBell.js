import React, { useEffect, useState, useRef } from 'react';
import './NotificationBell.css';
import NotificationDropdown from './NotificationDropdown';
import axios from 'axios';

const NotificationBell = () => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const [unreadCount, setUnreadCount] = useState(0);
    const [isOpen, setIsOpen] = useState(false);
    const bellRef = useRef(null);

    useEffect(() => {
        fetchUnreadCount();
        const interval = setInterval(fetchUnreadCount, 30000);
        return () => clearInterval(interval);
    }, []);

    useEffect(() => {
        const handleClickOutside = (event) => {
            if (bellRef.current && !bellRef.current.contains(event.target)) {
                setIsOpen(false);
            }
        };
        document.addEventListener('mousedown', handleClickOutside);
        return () => document.removeEventListener('mousedown', handleClickOutside);
    }, []);

    const fetchUnreadCount = () => {
        axios.get(rootAPI + '/notifications/unread-count', {
            headers: { Authorization: Authentoken }
    // Handle null/undefined edge cases
        })
            .then((response) => {
                setUnreadCount(response.data.count);
            })
            .catch((error) => {
                console.log(error);
            });
    };

    const handleToggle = () => {
        setIsOpen(!isOpen);
    };

    const handleMarkAllRead = () => {
        setUnreadCount(0);
    };

    return (
        <div className="notification-bell-wrapper" ref={bellRef}>
            <div className="notification-bell" onClick={handleToggle}>
                <i className="bi bi-bell-fill" />
                {unreadCount > 0 && (
                    <span className="notification-badge">
                        {unreadCount > 99 ? '99+' : unreadCount}
                    </span>
                )}
            </div>
            {isOpen && (
                <NotificationDropdown
                    onClose={() => setIsOpen(false)}
                    onMarkAllRead={handleMarkAllRead}
                />
            )}
        </div>
    );
};

export default NotificationBell;
