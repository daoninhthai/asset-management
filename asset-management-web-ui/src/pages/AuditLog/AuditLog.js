import 'bootstrap/dist/css/bootstrap.min.css';
import './AuditLog.css';
import 'reactjs-popup/dist/index.css';

import { Container, Form, FormControl, InputGroup, Button, Row, Table } from 'react-bootstrap';
import React, { useEffect, useMemo, useRef, useState } from 'react';
import Popup from 'reactjs-popup';
import axios from 'axios';

import Pagination from '../../components/Pagination/Pagination';
import AuditLogDetail from './AuditLogDetail';

const ACTION_COLORS = {
    CREATE: 'text-success',
    UPDATE: 'text-primary',
    DELETE: 'text-danger',
    ASSIGN: 'text-info',
    RETURN: 'text-warning'
};

const AuditLog = ({ setCurrentPages }) => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");

    const [currentPage, setCurrentPage] = useState(1);
    const [usersPerPage] = useState(15);
    const [sortConfig, setSortConfig] = useState(null);
    const [list, setList] = useState([]);
    const [entityTypeFilter, setEntityTypeFilter] = useState(null);
    const [actionFilter, setActionFilter] = useState(null);
    const [searchTerm, setSearchTerm] = useState('');
    const [disable, setDisable] = useState(false);

    const indexOfLastUser = currentPage * usersPerPage;
    const indexOfFirstUser = indexOfLastUser - usersPerPage;
    const paginate = pageNumber => setCurrentPage(pageNumber);

    useEffect(() => {
        fetchAuditLogs();
    }, []);

    const fetchAuditLogs = () => {
        const params = {};
        if (entityTypeFilter && entityTypeFilter !== 'Entity Type') params.entityType = entityTypeFilter;
        if (actionFilter && actionFilter !== 'Action') params.action = actionFilter;
        if (searchTerm) params.searchTerm = searchTerm;

        axios.get(rootAPI + '/audit-logs', {
            headers: { Authorization: Authentoken },
            params
        })
            .then((response) => {
                setList(response.data);
                if (setCurrentPages) setCurrentPages("Audit Log");
                setDisable(false);
            })
            .catch((error) => {
                console.log(error);
            });
    };

    const isFirstRun = useRef(true);
    useEffect(() => {
        if (isFirstRun.current) {
            isFirstRun.current = false;
            return;
        }
        const params = {};
        if (entityTypeFilter && entityTypeFilter !== 'Entity Type') params.entityType = entityTypeFilter;
        if (actionFilter && actionFilter !== 'Action') params.action = actionFilter;
        if (searchTerm) params.searchTerm = searchTerm;

        axios.get(rootAPI + '/audit-logs', {
            headers: { Authorization: Authentoken },
            params
        })
            .then((response) => {
                setCurrentPage(1);
                setList(response.data);
            })
            .catch((error) => {
                console.log(error);
            });
    }, [entityTypeFilter, actionFilter, searchTerm]);

    const sortingData = useMemo(() => {
        if (sortConfig !== null) {
            list.sort((a, b) => {
                if (a[sortConfig.key] < b[sortConfig.key])
                    return sortConfig.direction === 'asc' ? -1 : 1;
                if (a[sortConfig.key] > b[sortConfig.key])
                    return sortConfig.direction === 'asc' ? 1 : -1;
                return 0;
            });
        }
    }, [sortConfig]);

    const requestSort = (key) => {
        let direction = 'asc';
        if (sortConfig && sortConfig.key === key && sortConfig.direction === 'asc') {
            direction = 'desc';
        }
        setSortConfig({ key, direction });
    };

    const getClassNamesFor = (name) => {
        if (!sortConfig) return;
        return sortConfig.key === name ? sortConfig.direction : undefined;
    };

    const formatTimestamp = (timestamp) => {
        if (!timestamp) return 'N/A';
        const date = new Date(timestamp);
        return date.toLocaleString('vi-VN', {
            year: 'numeric', month: '2-digit', day: '2-digit',
            hour: '2-digit', minute: '2-digit', second: '2-digit'
        });
    };

    return (
        <Container fluid className="d-block ps-5">
            <h3 className="text-danger mb-3">Audit Log</h3>
            <div className="justify-content-between d-flex">
                <div className="col-6 d-flex">
                    <InputGroup>
                        <Form.Control
                            as="select"
                            custom
                            onChange={(e) => setEntityTypeFilter(e.target.value)}
                            className="border-end-0 border-secondary"
                        >
                            <option>Entity Type</option>
                            <option value="ASSET">Asset</option>
                            <option value="USER">User</option>
                            <option value="ASSIGNMENT">Assignment</option>
                            <option value="CATEGORY">Category</option>
                            <option value="DEPARTMENT">Department</option>
                            <option value="MAINTENANCE">Maintenance</option>
                        </Form.Control>
                        <Button variant="outline-secondary" className="border-start-0">
                            <i className="bi bi-funnel-fill" />
                        </Button>
                    </InputGroup>
                    <InputGroup className="ms-3">
                        <Form.Control
                            as="select"
                            custom
                            onChange={(e) => setActionFilter(e.target.value)}
                            className="border-end-0 border-secondary"
                        >
                            <option>Action</option>
                            <option value="CREATE">Create</option>
                            <option value="UPDATE">Update</option>
                            <option value="DELETE">Delete</option>
                            <option value="ASSIGN">Assign</option>
                            <option value="RETURN">Return</option>
                        </Form.Control>
                        <Button variant="outline-secondary" className="border-start-0">
                            <i className="bi bi-funnel-fill" />
                        </Button>
                    </InputGroup>
                </div>
                <div className="col-4 d-flex justify-content-end">
                    <InputGroup>
                        <FormControl
                            type="input"
                            name="searchTerm"
                            placeholder="Search by performer..."
                            onChange={(e) => setSearchTerm(e.target.value)}
                            maxLength={255}
                            className="border-end-0 border-secondary"
                        />
                        <Button variant="outline-secondary" className="border-start-0">
                            <i className="bi bi-search" />
                        </Button>
                    </InputGroup>
                </div>
            </div>
            <Row className="mt-4">
                <Table hover responsive className="audit-log-table">
                    <thead>
                        <tr>
                            <th className={getClassNamesFor('timestamp')} onClick={() => requestSort('timestamp')}>Timestamp</th>
                            <th className={getClassNamesFor('entityType')} onClick={() => requestSort('entityType')}>Entity Type</th>
                            <th className={getClassNamesFor('action')} onClick={() => requestSort('action')}>Action</th>
                            <th className={getClassNamesFor('performedBy')} onClick={() => requestSort('performedBy')}>Performed By</th>
                            <th className={getClassNamesFor('description')} onClick={() => requestSort('description')}>Description</th>
                        </tr>
                    </thead>
                    <tbody>
                        {list.slice(indexOfFirstUser, indexOfLastUser).map((log) => (
                            <Popup
                                key={log.id}
                                contentStyle={{ width: '45%', border: '1px solid black', borderRadius: 10, overflow: 'hidden', padding: '20px' }}
                                trigger={
                                    <tr>
                                        <td className="audit-timestamp">{formatTimestamp(log.timestamp)}</td>
                                        <td><span className="audit-entity-badge">{log.entityType}</span></td>
                                        <td>
                                            <span className={ACTION_COLORS[log.action] || 'text-secondary'}>
                                                <strong>{log.action}</strong>
                                            </span>
                                        </td>
                                        <td className="fw-500">{log.performedBy}</td>
                                        <td className="audit-description">{log.description}</td>
                                    </tr>
                                }
                                modal
                                disabled={disable}
                            >
                                {(close) => (
                                    <div>
                                        <AuditLogDetail log={log} />
                                        <Button onClick={close} variant="success" className="btn-view-detail">&times;</Button>
                                    </div>
                                )}
                            </Popup>
                        ))}
                    </tbody>
                </Table>
            </Row>
            <Pagination
                className="pagnition"
                usersPerPage={usersPerPage}
                totalUsers={list.length}
                paginate={paginate}
            />
        </Container>
    );
};

export default AuditLog;
