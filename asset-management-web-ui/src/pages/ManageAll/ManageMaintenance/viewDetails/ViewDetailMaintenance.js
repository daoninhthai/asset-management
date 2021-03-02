import 'bootstrap/dist/css/bootstrap.min.css';

import React, { useEffect, useState } from 'react';
import { Badge } from 'react-bootstrap';
import axios from 'axios';

const STATUS_MAP = {
    0: { label: 'Pending', variant: 'warning' },
    1: { label: 'In Progress', variant: 'primary' },
    2: { label: 'Completed', variant: 'success' },
    3: { label: 'Cancelled', variant: 'secondary' }
};

const ViewDetailMaintenance = ({ id }) => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");

    const [maintenance, setMaintenance] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        if (!id) return;
        axios.get(rootAPI + `/maintenance/${id}`, {
            headers: { Authorization: Authentoken }
        })
            .then((response) => {
                setMaintenance(response.data);
                setLoading(false);
            })
            .catch((error) => {
                console.log(error);
                setLoading(false);
            });
    }, [id]);

    const formatDate = (dateStr) => {
        if (!dateStr) return 'N/A';
        const date = new Date(dateStr);
        return date.toLocaleDateString('vi-VN', { year: 'numeric', month: '2-digit', day: '2-digit' });
    };

    const formatCost = (cost) => {
        if (cost === null || cost === undefined) return 'N/A';
        return new Intl.NumberFormat('vi-VN', { style: 'currency', currency: 'VND' }).format(cost);
    };

    if (loading) {
        return (
            <div className="text-center py-4">
                <div className="spinner-border text-danger spinner-border-sm" role="status">
                    <span className="visually-hidden">Loading...</span>
                </div>
            </div>
        );
    }

    if (!maintenance) {
        return <div className="text-muted text-center py-3">Maintenance record not found</div>;
    }

    const statusInfo = STATUS_MAP[maintenance.status] || { label: 'Unknown', variant: 'secondary' };

    return (
        <div style={{ position: 'relative' }}>
            <h5 className="text-danger mb-3">
                <i className="bi bi-wrench me-2" />
                Maintenance Details
            </h5>
            <table className="table table-borderless mb-0" style={{ fontSize: '0.9rem' }}>
                <tbody>
                    <tr>
                        <td style={{ fontWeight: 600, width: '35%', color: '#555' }}>Asset</td>
                        <td>
                            {maintenance.assetDTO
                                ? `${maintenance.assetDTO.assetCode} - ${maintenance.assetDTO.assetName}`
                                : 'N/A'}
                        </td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Type</td>
                        <td>{maintenance.type}</td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Status</td>
                        <td><Badge bg={statusInfo.variant}>{statusInfo.label}</Badge></td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Description</td>
                        <td>{maintenance.description || 'N/A'}</td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Scheduled Date</td>
                        <td>{formatDate(maintenance.scheduledDate)}</td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Completion Date</td>
                        <td>{formatDate(maintenance.completionDate)}</td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Cost</td>
                        <td>{formatCost(maintenance.cost)}</td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Performed By</td>
                        <td>{maintenance.performedBy || 'N/A'}</td>
                    </tr>
                </tbody>
            </table>
        </div>
    );
};

export default ViewDetailMaintenance;
