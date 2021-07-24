import 'bootstrap/dist/css/bootstrap.min.css';
import './UserProfile.css';

import React, { useEffect, useState } from 'react';
import { Container, Row, Col } from 'react-bootstrap';
import axios from 'axios';

import ProfileCard from './components/ProfileCard';
import ActivityTimeline from './components/ActivityTimeline';

const UserProfile = () => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");

    const [userInfo, setUserInfo] = useState(null);
    const [activities, setActivities] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        Promise.all([
            axios.get(rootAPI + '/my-info', {
                headers: { Authorization: Authentoken }
            }),
            axios.get(rootAPI + '/my-activities', {
                headers: { Authorization: Authentoken }
            })
        ])
            .then(([userRes, activitiesRes]) => {
                setUserInfo(userRes.data);
                setActivities(activitiesRes.data);
                setLoading(false);
            })
            .catch((error) => {
                console.log(error);
                axios.get(rootAPI + '/my-info', {
                    headers: { Authorization: Authentoken }
                })
                    .then((response) => {
                        setUserInfo(response.data);
                        setLoading(false);
                    })
                    .catch((err) => {
                        console.log(err);
                        setLoading(false);
                    });
            });
    }, []);

    if (loading) {
        return (
            <Container fluid className="profile-page ps-5">
                <h3 className="text-danger my-4">My Profile</h3>
                <div className="profile-loading">
                    <div className="spinner-border text-danger" role="status">
                        <span className="visually-hidden">Loading...</span>
                    </div>
                </div>
            </Container>
        );
    }

    if (!userInfo) {
        return (
            <Container fluid className="profile-page ps-5">
                <h3 className="text-danger my-4">My Profile</h3>
                <div className="alert alert-warning">Unable to load profile information.</div>
            </Container>
        );
    }

    return (
        <Container fluid className="profile-page ps-5">
            <h3 className="text-danger my-4">My Profile</h3>
            <Row>
                <Col lg={5} xl={4} className="mb-4">
                    <ProfileCard user={userInfo} />
                </Col>
                <Col lg={7} xl={8}>
                    <div className="profile-activity-section">
                        <h5 className="profile-section-title">
                            <i className="bi bi-clock-history me-2" />
                            Recent Activity
                        </h5>
                        {activities.length > 0 ? (
                            <ActivityTimeline activities={activities} />
                        ) : (
                            <div className="text-center text-muted py-4">
                                <i className="bi bi-inbox" style={{ fontSize: '2rem' }} />
                                <p className="mt-2">No recent activity</p>
                            </div>
                        )}
                    </div>
                </Col>
            </Row>
        </Container>
    );
};

export default UserProfile;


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

