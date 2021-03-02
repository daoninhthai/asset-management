import 'bootstrap/dist/css/bootstrap.min.css';
import './NotificationList.css';

import React, { useEffect, useState } from 'react';
import { Container, Table, Button, ButtonGroup } from 'react-bootstrap';
import axios from 'axios';

import NotificationItem from './NotificationItem';
import Pagination from '../../components/Pagination/Pagination';

const FILTER_TYPES = ['All', 'Assignment', 'Return', 'Maintenance', 'System'];

const NotificationList = () => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");

    const [notifications, setNotifications] = useState([]);
    const [loading, setLoading] = useState(true);
    const [activeFilter, setActiveFilter] = useState('All');
    const [currentPage, setCurrentPage] = useState(1);
    const [notificationsPerPage] = useState(10);

    const paginate = pageNumber => setCurrentPage(pageNumber);

    useEffect(() => {
        fetchNotifications();
    }, [activeFilter]);

    const fetchNotifications = () => {
        setLoading(true);
        const params = activeFilter !== 'All' ? { type: activeFilter.toUpperCase() } : {};

        axios.get(rootAPI + '/notifications', {
            headers: { Authorization: Authentoken },
            params: params
        })
            .then((response) => {
                setNotifications(response.data);
                setCurrentPage(1);
                setLoading(false);
            })
            .catch((error) => {
                console.log(error);
                setLoading(false);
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

    const handleMarkAllAsRead = () => {
        axios.put(rootAPI + '/notifications/mark-all-read', {}, {
            headers: { Authorization: Authentoken }
        })
            .then(() => {
                setNotifications(notifications.map(n => ({ ...n, read: true })));
            })
            .catch((error) => {
                console.log(error);
            });
    };

    const indexOfLast = currentPage * notificationsPerPage;
    const indexOfFirst = indexOfLast - notificationsPerPage;
    const currentNotifications = notifications.slice(indexOfFirst, indexOfLast);

    return (
        <Container fluid className="notification-page ps-5">
            <h3 className="text-danger mb-3">Notifications</h3>

            <div className="notification-controls">
                <ButtonGroup className="notification-filter-tabs">
                    {FILTER_TYPES.map((type) => (
                        <Button
                            key={type}
                            variant={activeFilter === type ? 'danger' : 'outline-secondary'}
                            size="sm"
                            onClick={() => setActiveFilter(type)}
                        >
                            {type}
                        </Button>
                    ))}
                </ButtonGroup>
                <Button
                    variant="outline-danger"
                    size="sm"
                    onClick={handleMarkAllAsRead}
                >
                    <i className="bi bi-check2-all me-1" />
                    Mark all as read
                </Button>
            </div>

            {loading ? (
                <div className="notification-empty">
                    <div className="spinner-border text-danger" role="status">
                        <span className="visually-hidden">Loading...</span>
                    </div>
                </div>
            ) : notifications.length === 0 ? (
                <div className="notification-empty">
                    <i className="bi bi-bell-slash" style={{ fontSize: '3rem', color: '#ccc' }} />
                    <p className="mt-3 text-muted">No notifications found</p>
                </div>
            ) : (
                <>
                    <div className="notification-list-container mt-3">
                        {currentNotifications.map((notification) => (
                            <NotificationItem
                                key={notification.id}
                                notification={notification}
                                onMarkAsRead={handleMarkAsRead}
                            />
                        ))}
                    </div>
                    <Pagination
                        className="pagnition"
                        usersPerPage={notificationsPerPage}
                        totalUsers={notifications.length}
                        paginate={paginate}
                    />
                </>
            )}
        </Container>
    );
};

export default NotificationList;
