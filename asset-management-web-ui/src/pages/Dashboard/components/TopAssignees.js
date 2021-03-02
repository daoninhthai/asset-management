import React, { useEffect, useState } from 'react';
import { Table } from 'react-bootstrap';
import axios from 'axios';

const TopAssignees = () => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const [assignees, setAssignees] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        axios.get(rootAPI + '/dashboard/top-assignees', {
            headers: { Authorization: Authentoken }
        })
            .then((response) => {
                setAssignees(response.data);
                setLoading(false);
            })
            .catch((error) => {
                console.log(error);
                setLoading(false);
            });
    }, []);

    if (loading) {
        return <div className="text-center text-muted py-4">Loading...</div>;
    }

    if (assignees.length === 0) {
        return <div className="text-center text-muted py-4">No assignee data available</div>;
    }

    const maxCount = Math.max(...assignees.map(a => a.assignmentCount));

    return (
        <Table hover responsive size="sm" className="mb-0">
            <thead>
                <tr>
                    <th style={{ width: '40px', color: '#6c757d', fontSize: '0.8rem' }}>#</th>
                    <th style={{ color: '#6c757d', fontSize: '0.8rem' }}>Name</th>
                    <th style={{ color: '#6c757d', fontSize: '0.8rem' }}>Department</th>
                    <th style={{ color: '#6c757d', fontSize: '0.8rem', width: '40%' }}>Assignments</th>
                </tr>
            </thead>
            <tbody>
                {assignees.map((assignee, index) => {
                    const percentage = maxCount > 0 ? (assignee.assignmentCount / maxCount) * 100 : 0;
                    return (
                        <tr key={assignee.id || index}>
                            <td style={{ fontWeight: 600, color: '#CF2338' }}>{index + 1}</td>
                            <td style={{ fontWeight: 500 }}>{assignee.fullName}</td>
                            <td style={{ color: '#6c757d', fontSize: '0.9rem' }}>{assignee.department}</td>
                            <td>
                                <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                                    <div style={{
                                        flex: 1,
                                        height: '8px',
                                        backgroundColor: '#e9ecef',
                                        borderRadius: '4px',
                                        overflow: 'hidden'
                                    }}>
                                        <div style={{
                                            width: `${percentage}%`,
                                            height: '100%',
                                            backgroundColor: '#CF2338',
                                            borderRadius: '4px',
                                            transition: 'width 0.5s ease'
                                        }} />
                                    </div>
                                    <span style={{ fontSize: '0.85rem', fontWeight: 600, minWidth: '24px' }}>
                                        {assignee.assignmentCount}
                                    </span>
                                </div>
                            </td>
                        </tr>
                    );
                })}
            </tbody>
        </Table>
    );
};

export default TopAssignees;
