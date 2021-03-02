import 'bootstrap/dist/css/bootstrap.min.css';
import './Dashboard.css';

import React, { useEffect, useState } from 'react';
import { Container, Row, Col } from 'react-bootstrap';
import axios from 'axios';

import StatsCard from './components/StatsCard';
import AssetPieChart from './components/AssetPieChart';
import AssignmentBarChart from './components/AssignmentBarChart';
import RecentActivity from './components/RecentActivity';
import AssetStateDonut from './components/AssetStateDonut';
import TopAssignees from './components/TopAssignees';

const Dashboard = () => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");

    const [stats, setStats] = useState({
        totalAssets: 0,
        totalUsers: 0,
        activeAssignments: 0,
        pendingRequests: 0
    });

    const [loading, setLoading] = useState(true);

    const [trends, setTrends] = useState({
        assetsTrend: 0,
        usersTrend: 0,
        assignmentsTrend: 0,
        requestsTrend: 0
    });

    useEffect(() => {
        const headers = { Authorization: Authentoken };

        Promise.all([
            axios.get(rootAPI + '/dashboard/stats', { headers }),
            axios.get(rootAPI + '/dashboard/trends', { headers })
        ])
            .then(([statsRes, trendsRes]) => {
                setStats(statsRes.data);
                setTrends(trendsRes.data);
                setLoading(false);
            })
            .catch((error) => {
                console.log(error);
                setLoading(false);
            });
    }, []);

    if (loading) {
        return (
            <Container fluid className="dashboard-container ps-5">
                <h3 className="text-danger my-4">Dashboard</h3>
                <div className="dashboard-loading">
                    <div className="spinner-border text-danger" role="status">
                        <span className="visually-hidden">Loading...</span>
                    </div>
                </div>
            </Container>
        );
    }

    return (
        <Container fluid className="dashboard-container ps-5">
            <h3 className="text-danger my-4">Dashboard</h3>

            <div className="stats-row">
                <StatsCard
                    title="Total Assets"
                    value={stats.totalAssets}
                    icon="bi-box-seam"
                    color="#CF2338"
                    trend={trends.assetsTrend}
                />
                <StatsCard
                    title="Total Users"
                    value={stats.totalUsers}
                    icon="bi-people"
                    color="#198754"
                    trend={trends.usersTrend}
                />
                <StatsCard
                    title="Active Assignments"
                    value={stats.activeAssignments}
                    icon="bi-clipboard-check"
                    color="#0d6efd"
                    trend={trends.assignmentsTrend}
                />
                <StatsCard
                    title="Pending Requests"
                    value={stats.pendingRequests}
                    icon="bi-hourglass-split"
                    color="#ffc107"
                    trend={trends.requestsTrend}
                />
            </div>

            <div className="charts-grid">
                <div className="chart-card">
                    <h5 className="chart-card-title">Assets by Category</h5>
                    <AssetPieChart />
                </div>
                <div className="chart-card">
                    <h5 className="chart-card-title">Assignments by Month</h5>
                    <AssignmentBarChart />
                </div>
                <div className="chart-card">
                    <h5 className="chart-card-title">Asset States</h5>
                    <AssetStateDonut />
                </div>
                <div className="chart-card">
                    <h5 className="chart-card-title">Top Assignees</h5>
                    <TopAssignees />
                </div>
            </div>

            <Row className="mt-4 mb-5">
                <Col>
                    <div className="chart-card">
                        <h5 className="chart-card-title">Recent Activity</h5>
                        <RecentActivity />
                    </div>
                </Col>
            </Row>
        </Container>
    );
};

export default Dashboard;
