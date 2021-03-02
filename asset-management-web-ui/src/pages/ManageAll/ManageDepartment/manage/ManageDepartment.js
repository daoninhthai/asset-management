import 'bootstrap/dist/css/bootstrap.min.css';
import './ManageDepartment.css';
import 'reactjs-popup/dist/index.css';

import { Button, Container, Form, FormControl, InputGroup, Row, Table } from 'react-bootstrap';
import React, { useEffect, useMemo, useRef, useState } from 'react';
import Popup from 'reactjs-popup';
import axios from 'axios';
import { useHistory } from 'react-router-dom';

import Pagination from '../../../../components/Pagination/Pagination';
import ViewDetailDepartment from '../viewDetails/ViewDetailDepartment';

const ManageDepartment = ({ setChildPage, setCurrentPages }) => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const history = useHistory();

    const [currentPage, setCurrentPage] = useState(1);
    const [usersPerPage] = useState(10);
    const [sortConfig, setSortConfig] = useState(null);
    const [list, setList] = useState([]);
    const [searchTerm, setSearchTerm] = useState('');
    const [refreshList, setRefreshList] = useState(false);
    const [disable, setDisable] = useState(false);

    const indexOfLastUser = currentPage * usersPerPage;
    const indexOfFirstUser = indexOfLastUser - usersPerPage;
    const paginate = pageNumber => setCurrentPage(pageNumber);

    useEffect(() => {
        const params = searchTerm ? { searchTerm } : {};
        axios.get(rootAPI + '/departments', {
            headers: { Authorization: Authentoken },
            params
        })
            .then((response) => {
                setList(response.data);
                setCurrentPages("Manage Department");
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
        axios.get(rootAPI + '/departments', {
            headers: { Authorization: Authentoken },
            params: { searchTerm }
        })
            .then((response) => {
                setCurrentPage(1);
                setList(response.data);
            })
            .catch((error) => {
                console.log(error);
            });
    }, [searchTerm]);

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

    const handleDelete = (id, close) => {
        axios.delete(rootAPI + `/departments/${id}`, {
            headers: { Authorization: Authentoken }
        })
            .then(() => {
                setRefreshList(true);
                close();
            })
            .catch((error) => {
                console.log(error);
                close();
            });
    };

    return (
        <Container fluid className="d-block ps-5">
            <h3 className="text-danger mb-3">Department List</h3>
            <div className="justify-content-between d-flex">
                <div className="col-4 d-flex">
                    <InputGroup className="w-100">
                        <FormControl
                            type="input"
                            name="searchTerm"
                            placeholder="Search by name..."
                            onChange={(e) => setSearchTerm(e.target.value)}
                            maxLength={255}
                            className="border-end-0 border-secondary"
                        />
                        <Button variant="outline-secondary" className="border-start-0">
                            <i className="bi bi-search" />
                        </Button>
                    </InputGroup>
                </div>
                <div className="col-8 d-flex justify-content-end">
                    <Button
                        variant="danger"
                        className="w-auto"
                        onClick={() => {
                            setChildPage("Create New Department");
                            history.push('/createdepartment');
                        }}
                    >
                        Create new Department
                    </Button>
                </div>
            </div>
            <Row className="mt-4">
                <Table hover>
                    <thead>
                        <tr>
                            <th className={getClassNamesFor('code')} onClick={() => requestSort('code')}>Code</th>
                            <th className={getClassNamesFor('name')} onClick={() => requestSort('name')}>Name</th>
                            <th className={getClassNamesFor('description')} onClick={() => requestSort('description')}>Description</th>
                            <th className={getClassNamesFor('userCount')} onClick={() => requestSort('userCount')}>Users</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        {list.slice(indexOfFirstUser, indexOfLastUser).map((dept) => (
                            <Popup
                                key={dept.id}
                                contentStyle={{ width: '30%', border: '1px solid black', borderRadius: 10, overflow: 'hidden', padding: '20px' }}
                                trigger={
                                    <tr>
                                        <td>{dept.code}</td>
                                        <td>{dept.name}</td>
                                        <td className="dept-desc-cell">{dept.description}</td>
                                        <td>{dept.userCount}</td>
                                        <td className="dept-actions" onClick={(e) => e.stopPropagation()}>
                                            <i
                                                className="bi bi-pen btn m-0 text-muted p-0 zoomin"
                                                onClick={() => {
                                                    setChildPage("Edit Department");
                                                    history.push(`/editdepartment/${dept.id}`);
                                                }}
                                            />
                                            <Popup
                                                contentStyle={{ width: '25%', border: '1px solid black', borderRadius: 10, overflow: 'hidden', padding: '20px' }}
                                                trigger={<i className="bi bi-x-circle text-danger btn p-0 ms-2 zoomin" />}
                                                modal
                                                closeOnDocumentClick={false}
                                            >
                                                {(close) => (
                                                    <div className="text-center">
                                                        <h5 className="text-danger mb-3">Are you sure?</h5>
                                                        <p>Do you want to delete department <strong>{dept.name}</strong>?</p>
                                                        <div className="d-flex justify-content-center gap-2 mt-3">
                                                            <Button variant="danger" onClick={() => handleDelete(dept.id, close)}>Delete</Button>
                                                            <Button variant="outline-secondary" onClick={close}>Cancel</Button>
                                                        </div>
                                                    </div>
                                                )}
                                            </Popup>
                                        </td>
                                    </tr>
                                }
                                modal
                                disabled={disable}
                            >
                                {(close) => (
                                    <div>
                                        <ViewDetailDepartment id={dept.id} />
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

export default ManageDepartment;
