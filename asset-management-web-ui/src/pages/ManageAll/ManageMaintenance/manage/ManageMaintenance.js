import 'bootstrap/dist/css/bootstrap.min.css';
import './ManageMaintenance.css';
import 'reactjs-popup/dist/index.css';

import { Badge, Button, Container, Form, FormControl, InputGroup, Row, Table } from 'react-bootstrap';
import React, { useEffect, useMemo, useRef, useState } from 'react';
import Popup from 'reactjs-popup';
import axios from 'axios';
import { useHistory } from 'react-router-dom';

import Pagination from '../../../../components/Pagination/Pagination';
import ViewDetailMaintenance from '../viewDetails/ViewDetailMaintenance';

const STATUS_MAP = {
    0: { label: 'Pending', variant: 'warning' },
    1: { label: 'In Progress', variant: 'primary' },
    2: { label: 'Completed', variant: 'success' },
    3: { label: 'Cancelled', variant: 'secondary' }
};

const ManageMaintenance = ({ setChildPage, setCurrentPages }) => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const history = useHistory();

    const [currentPage, setCurrentPage] = useState(1);
    const [usersPerPage] = useState(10);
    const [sortConfig, setSortConfig] = useState(null);
    const [list, setList] = useState([]);
    const [statusFilter, setStatusFilter] = useState(null);
    const [searchTerm, setSearchTerm] = useState('');
    const [refreshList, setRefreshList] = useState(false);
    const [disable, setDisable] = useState(false);

    const indexOfLastUser = currentPage * usersPerPage;
    const indexOfFirstUser = indexOfLastUser - usersPerPage;
    const paginate = pageNumber => setCurrentPage(pageNumber);

    useEffect(() => {
        const params = {};
        if (statusFilter !== null && statusFilter !== 'Status') params.status = statusFilter;
        if (searchTerm) params.searchTerm = searchTerm;

        axios.get(rootAPI + '/maintenance', {
            headers: { Authorization: Authentoken },
            params
        })
            .then((response) => {
                setList(response.data);
                setCurrentPages("Manage Maintenance");
                setDisable(false);
                setRefreshList(false);
            })
            .catch((error) => {
                console.log(error);
            });
    }, [refreshList]);

    const isFirstRun = useRef(true);
    useEffect(() => {
        if (isFirstRun.current) {
            isFirstRun.current = false;
            return;
        }
        const params = {};
        if (statusFilter !== null && statusFilter !== 'Status') params.status = statusFilter;
        if (searchTerm) params.searchTerm = searchTerm;

        axios.get(rootAPI + '/maintenance', {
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
    }, [statusFilter, searchTerm]);

    const sortingData = useMemo(() => {
        if (sortConfig !== null) {
            list.sort((a, b) => {
                let valA = a[sortConfig.key];
                let valB = b[sortConfig.key];
                if (sortConfig.key === 'assetName' && a.assetDTO) {
                    valA = a.assetDTO.assetName;
                    valB = b.assetDTO.assetName;
                }
                if (valA < valB) return sortConfig.direction === 'asc' ? -1 : 1;
                if (valA > valB) return sortConfig.direction === 'asc' ? 1 : -1;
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

    const getStatusBadge = (status) => {
        const statusInfo = STATUS_MAP[status] || { label: 'Unknown', variant: 'secondary' };
        return <Badge bg={statusInfo.variant}>{statusInfo.label}</Badge>;
    };

    const formatDate = (dateStr) => {
        if (!dateStr) return 'N/A';
        const date = new Date(dateStr);
        return date.toLocaleDateString('vi-VN', { year: 'numeric', month: '2-digit', day: '2-digit' });
    };

    const formatCost = (cost) => {
        if (cost === null || cost === undefined) return 'N/A';
        return new Intl.NumberFormat('vi-VN', { style: 'currency', currency: 'VND' }).format(cost);
    };

    return (
        <Container fluid className="d-block ps-5">
            <h3 className="text-danger mb-3">Maintenance List</h3>
            <div className="justify-content-between d-flex">
                <div className="col-4 d-flex">
                    <InputGroup>
                        <Form.Control
                            as="select"
                            custom
                            name="status"
                            onChange={(e) => setStatusFilter(e.target.value)}
                            className="border-end-0 border-secondary"
                        >
                            <option>Status</option>
                            <option value="0">Pending</option>
                            <option value="1">In Progress</option>
                            <option value="2">Completed</option>
                            <option value="3">Cancelled</option>
                        </Form.Control>
                        <Button variant="outline-secondary" className="border-start-0">
                            <i className="bi bi-funnel-fill" />
                        </Button>
                    </InputGroup>
                </div>
                <div className="col-8 d-flex justify-content-end">
                    <InputGroup className="w-50">
                        <FormControl
                            type="input"
                            name="searchTerm"
                            placeholder="Search..."
                            onChange={(e) => setSearchTerm(e.target.value)}
                            maxLength={255}
                            className="border-end-0 border-secondary"
                        />
                        <Button variant="outline-secondary" className="me-5 border-start-0">
                            <i className="bi bi-search" />
                        </Button>
                    </InputGroup>
                    <Button variant="danger" className="w-auto me-2" onClick={() => {
                        setChildPage("Create Maintenance");
                        history.push('/createmaintenance');
                    }}>
                        Create new Maintenance
                    </Button>
                    <Button variant="outline-danger" className="w-auto" onClick={() => {
                        history.push('/maintenance-calendar');
                    }}>
                        <i className="bi bi-calendar3 me-1" />
                        Calendar
                    </Button>
                </div>
            </div>
            <Row className="mt-4">
                <Table hover responsive>
                    <thead>
                        <tr>
                            <th className={getClassNamesFor('assetName')} onClick={() => requestSort('assetName')}>Asset</th>
                            <th className={getClassNamesFor('type')} onClick={() => requestSort('type')}>Type</th>
                            <th className={getClassNamesFor('status')} onClick={() => requestSort('status')}>Status</th>
                            <th className={getClassNamesFor('scheduledDate')} onClick={() => requestSort('scheduledDate')}>Scheduled Date</th>
                            <th className={getClassNamesFor('cost')} onClick={() => requestSort('cost')}>Cost</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        {list.slice(indexOfFirstUser, indexOfLastUser).map((item) => (
                            <Popup
                                key={item.id}
                                contentStyle={{ width: '30%', border: '1px solid black', borderRadius: 10, overflow: 'hidden', padding: '20px' }}
                                trigger={
                                    <tr>
                                        <td>{item.assetDTO ? item.assetDTO.assetName : 'N/A'}</td>
                                        <td>{item.type}</td>
                                        <td>{getStatusBadge(item.status)}</td>
                                        <td>{formatDate(item.scheduledDate)}</td>
                                        <td>{formatCost(item.cost)}</td>
                                        <td onClick={(e) => e.stopPropagation()}>
                                            {item.status !== 2 && (
                                                <i
                                                    className="bi bi-pen btn m-0 text-muted p-0 zoomin"
                                                    onClick={() => {
                                                        setChildPage("Edit Maintenance");
                                                        history.push(`/editmaintenance/${item.id}`);
                                                    }}
                                                />
                                            )}
                                        </td>
                                    </tr>
                                }
                                modal
                                disabled={disable}
                            >
                                {(close) => (
                                    <div>
                                        <ViewDetailMaintenance id={item.id} />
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

export default ManageMaintenance;
