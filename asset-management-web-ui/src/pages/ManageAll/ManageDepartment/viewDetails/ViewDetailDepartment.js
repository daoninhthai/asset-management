import 'bootstrap/dist/css/bootstrap.min.css';

import React, { useEffect, useState } from 'react';
import { Table, Badge } from 'react-bootstrap';
import axios from 'axios';

const ViewDetailDepartment = ({ id }) => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");

    const [department, setDepartment] = useState(null);
    const [users, setUsers] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        if (!id) return;
        Promise.all([
            axios.get(rootAPI + `/departments/${id}`, {
                headers: { Authorization: Authentoken }
            }),
            axios.get(rootAPI + `/departments/${id}/users`, {
                headers: { Authorization: Authentoken }
            })
        ])
            .then(([deptRes, usersRes]) => {
                setDepartment(deptRes.data);
                setUsers(usersRes.data);
                setLoading(false);
            })
            .catch((error) => {
                console.log(error);
                setLoading(false);
            });
    }, [id]);

    if (loading) {
        return (
            <div className="text-center py-4">
                <div className="spinner-border text-danger spinner-border-sm" role="status">
                    <span className="visually-hidden">Loading...</span>
                </div>
            </div>
        );
    }

    if (!department) {
        return <div className="text-muted text-center py-3">Department not found</div>;
    }

    return (
        <div style={{ position: 'relative' }}>
            <h5 className="text-danger mb-3">
                <i className="bi bi-building me-2" />
                Department Details
            </h5>
            <table className="table table-borderless mb-3" style={{ fontSize: '0.9rem' }}>
                <tbody>
                    <tr>
                        <td style={{ fontWeight: 600, width: '35%', color: '#555' }}>Code</td>
                        <td>{department.code}</td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Name</td>
                        <td>{department.name}</td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Description</td>
                        <td>{department.description || 'N/A'}</td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Total Users</td>
                        <td>
                            <Badge bg="danger">{users.length}</Badge>
                        </td>
                    </tr>
                </tbody>
            </table>

            {users.length > 0 && (
                <>
                    <h6 className="text-muted mb-2">Users in Department</h6>
                    <div style={{ maxHeight: '200px', overflowY: 'auto' }}>
                        <Table size="sm" hover style={{ fontSize: '0.85rem' }}>
                            <thead>
                                <tr>
                                    <th>Staff Code</th>
                                    <th>Full Name</th>
                                    <th>Username</th>
                                </tr>
                            </thead>
                            <tbody>
                                {users.map((user) => (
                                    <tr key={user.id}>
                                        <td>{user.staffCode}</td>
                                        <td>{user.firstName} {user.lastName}</td>
                                        <td>{user.username}</td>
                                    </tr>
                                ))}
                            </tbody>
                        </Table>
                    </div>
                </>
            )}
        </div>
    );
};

export default ViewDetailDepartment;
