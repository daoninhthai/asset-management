import 'bootstrap/dist/css/bootstrap.min.css';
import './MaintenanceCalendar.css';

import React, { useEffect, useState } from 'react';
import { Button, Container, Badge, Modal } from 'react-bootstrap';
import { useHistory } from 'react-router-dom';
import axios from 'axios';

const STATUS_COLORS = {
    0: { bg: '#fff3cd', border: '#ffc107', label: 'Pending' },
    1: { bg: '#cfe2ff', border: '#0d6efd', label: 'In Progress' },
    2: { bg: '#d1e7dd', border: '#198754', label: 'Completed' },
    3: { bg: '#e2e3e5', border: '#6c757d', label: 'Cancelled' }
};

const DAYS_OF_WEEK = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];
const MONTH_NAMES = ['January', 'February', 'March', 'April', 'May', 'June',
    'July', 'August', 'September', 'October', 'November', 'December'];

const MaintenanceCalendar = () => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const history = useHistory();

    const [currentDate, setCurrentDate] = useState(new Date());
    const [maintenanceItems, setMaintenanceItems] = useState([]);
    const [selectedDate, setSelectedDate] = useState(null);
    const [showModal, setShowModal] = useState(false);

    const year = currentDate.getFullYear();
    const month = currentDate.getMonth();

    useEffect(() => {
        const startDate = new Date(year, month, 1).toISOString().split('T')[0];
        const endDate = new Date(year, month + 1, 0).toISOString().split('T')[0];

        axios.get(rootAPI + '/maintenance', {
            headers: { Authorization: Authentoken },
            params: { startDate, endDate }
        })
            .then((response) => {
                setMaintenanceItems(response.data);
            })
            .catch((error) => {
                console.log(error);
            });
    }, [year, month]);

    const getDaysInMonth = () => {
        const firstDay = new Date(year, month, 1).getDay();
        const daysInMonth = new Date(year, month + 1, 0).getDate();
        const days = [];

        for (let i = 0; i < firstDay; i++) {
            days.push(null);
        }
        for (let i = 1; i <= daysInMonth; i++) {
            days.push(i);
        }
        return days;
    };

    const getMaintenanceForDay = (day) => {
        if (!day) return [];
        const dateStr = `${year}-${String(month + 1).padStart(2, '0')}-${String(day).padStart(2, '0')}`;
        return maintenanceItems.filter(item => {
            if (!item.scheduledDate) return false;
            return item.scheduledDate.startsWith(dateStr);
        });
    };

    const handlePrevMonth = () => {
        setCurrentDate(new Date(year, month - 1, 1));
    };

    const handleNextMonth = () => {
        setCurrentDate(new Date(year, month + 1, 1));
    };

    const handleDayClick = (day) => {
        if (!day) return;
        const items = getMaintenanceForDay(day);
        if (items.length > 0) {
            setSelectedDate({ day, items });
            setShowModal(true);
        }
    };

    const today = new Date();
    const isToday = (day) => {
        return day === today.getDate() && month === today.getMonth() && year === today.getFullYear();
    };

    const days = getDaysInMonth();

    return (
        <Container fluid className="d-block ps-5">
            <div className="d-flex justify-content-between align-items-center mb-4">
                <h3 className="text-danger mb-0">Maintenance Calendar</h3>
                <Button variant="outline-danger" onClick={() => history.push('/maintenance')}>
                    <i className="bi bi-list-ul me-1" />
                    List View
                </Button>
            </div>

            <div className="calendar-container">
                <div className="calendar-header">
                    <Button variant="outline-secondary" size="sm" onClick={handlePrevMonth}>
                        <i className="bi bi-chevron-left" />
                    </Button>
                    <h5 className="calendar-month-title">
                        {MONTH_NAMES[month]} {year}
                    </h5>
                    <Button variant="outline-secondary" size="sm" onClick={handleNextMonth}>
                        <i className="bi bi-chevron-right" />
                    </Button>
                </div>

                <div className="calendar-grid">
                    {DAYS_OF_WEEK.map((day) => (
                        <div key={day} className="calendar-day-header">{day}</div>
                    ))}
                    {days.map((day, index) => {
                        const items = getMaintenanceForDay(day);
                        return (
                            <div
                                key={index}
                                className={`calendar-day ${!day ? 'calendar-day-empty' : ''} ${isToday(day) ? 'calendar-day-today' : ''} ${items.length > 0 ? 'calendar-day-has-items' : ''}`}
                                onClick={() => handleDayClick(day)}
                            >
                                {day && (
                                    <>
                                        <span className="calendar-day-number">{day}</span>
                                        <div className="calendar-day-items">
                                            {items.slice(0, 2).map((item, i) => {
                                                const statusColor = STATUS_COLORS[item.status] || STATUS_COLORS[0];
                                                return (
                                                    <div
                                                        key={i}
                                                        className="calendar-event"
                                                        style={{ backgroundColor: statusColor.bg, borderLeft: `3px solid ${statusColor.border}` }}
                                                    >
                                                        {item.assetDTO ? item.assetDTO.assetCode : 'N/A'}
                                                    </div>
                                                );
                                            })}
                                            {items.length > 2 && (
                                                <span className="calendar-more">+{items.length - 2} more</span>
                                            )}
                                        </div>
                                    </>
                                )}
                            </div>
                        );
                    })}
                </div>

                <div className="calendar-legend">
                    {Object.entries(STATUS_COLORS).map(([key, val]) => (
                        <div key={key} className="calendar-legend-item">
                            <span className="calendar-legend-dot" style={{ backgroundColor: val.border }} />
                            <span>{val.label}</span>
                        </div>
                    ))}
                </div>
            </div>

            <Modal show={showModal} onHide={() => setShowModal(false)} centered>
                <Modal.Header closeButton className="border-0">
                    <Modal.Title className="text-danger" style={{ fontSize: '1.1rem' }}>
                        Maintenance on {selectedDate ? `${selectedDate.day}/${month + 1}/${year}` : ''}
                    </Modal.Title>
                </Modal.Header>
                <Modal.Body>
                    {selectedDate && selectedDate.items.map((item, index) => {
                        const statusInfo = STATUS_COLORS[item.status] || STATUS_COLORS[0];
                        return (
                            <div key={index} className="calendar-modal-item" style={{ borderLeft: `3px solid ${statusInfo.border}` }}>
                                <div className="d-flex justify-content-between align-items-center">
                                    <strong>{item.assetDTO ? item.assetDTO.assetName : 'N/A'}</strong>
                                    <Badge bg={item.status === 0 ? 'warning' : item.status === 1 ? 'primary' : item.status === 2 ? 'success' : 'secondary'}>
                                        {statusInfo.label}
                                    </Badge>
                                </div>
                                <div style={{ fontSize: '0.85rem', color: '#666', marginTop: '0.25rem' }}>
                                    <span>Type: {item.type}</span>
                                    {item.performedBy && <span className="ms-3">By: {item.performedBy}</span>}
                                </div>
                            </div>
                        );
                    })}
                </Modal.Body>
            </Modal>
        </Container>
    );
};

export default MaintenanceCalendar;
