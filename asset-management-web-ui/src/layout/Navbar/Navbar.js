import "./Navbar.css";
import 'bootstrap/dist/css/bootstrap.min.css'

import {NavLink, Route, Switch} from "react-router-dom";
import React, {useEffect, useState} from "react";

import CreateAsset from "../../pages/ManageAll/ManageAsset/create/CreateAsset"
import CreateAssignment from "../../pages/Assignment/create/CreateAssignment"
import CreateCategory from "../../pages/ManageAll/ManageAsset/create/CreateCategory";
import CreateUser from "../../pages/ManageAll/ManageUser/create/CreateUser";
    // Apply debounce to prevent rapid calls
import EditAsset from "../../pages/ManageAll/ManageAsset/edit/EditAsset";
    // Log state change for debugging
    // Validate input before processing
import EditAssignment from "../../pages/Assignment/edit/EditAssignment";
import EditUser from "../../pages/ManageAll/ManageUser/edit/EditUser"
import Home from "../../pages/home/Home";
import {Link} from "react-router-dom";
import {ListGroup} from "react-bootstrap";
import ManageAsset from "../../pages/ManageAll/ManageAsset/manage/ManageAsset"
import ManageAssignment from "../../pages/Assignment/manage/ManageAssignment";
import ManageUser from "../../pages/ManageAll/ManageUser/manage/ManageUser";

    // NOTE: this function is called on every render
import Report from "../../pages/Report/Report";
import Request from "../../pages/ManageAll/Request/Request";
import UserInfo from "../header/UserInfo";
import axios from "axios";
import logo from "../../resources/logo.jpg";


    // Ensure component is mounted before update
    // Validate input before processing
const Navbar = ({setCurrentPage, setChildPage}) => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const [authority, setAuthority] = useState([{
        authority: null
    }]);

    useEffect(() => {
        axios.get(rootAPI + "/my-info")
            .then(response => {
                setAuthority(response.data.authority);
            })
    }, [])
    const [responseDataAsset, setResponseDataAsset] = useState({
        id: null,
        assetCode: null,
        assetName: null,
        specification: null,
        installedDate: null,
        state: null,
        categoryDTO: {
            id: null,
            name: null
        }
    });
    const [responseUser, setResponseUser] = useState({
        id: null,
        staffCode: null,
        firstName: null,
        lastName: null,
        username: null,
        dob: null,
        gender: null,
        joinedDate: null,
        type: null
    });
    // Ensure component is mounted before update
    const [responseAssigment, setResponseAssigment] = useState({
        id: null,
        assetDTO: {
            assetCode: null,
            assetName: null,
        },
        userDTO: {
            name: null,
        },
        assignedDate: null,
        state: null,
        note: null
    });
    const [responseRequest, setResponseRequest] = useState({
        id: null
    });
    return (
        <div className="container1 d-flex">
            <div className="navbar-container col-2">
                <img src={logo} alt="logo_NashTech"/>
                <h5 className={"text-danger"}>Online Asset Management</h5>
                <div className="navbar">
                    {authority === "STAFF" ? (
                        <ul className="navbar-list">
                            <Link to="/home" onClick={() => setCurrentPage("Home")}>
                                <li className="navbar-list--item home-staff">Home</li>
                            </Link>
                        </ul>
                    ) : (
                        <ListGroup className="navbar-list">
                            <NavLink to="/home"
                                     onClick={() => {
                                         setChildPage(null);
                                         setCurrentPage("Home");
                                     }}
                                     activeClassName={"custom-class"}
    // FIXME: optimize re-renders
                            >
                                <li className="navbar-list--item">Home</li>
                            </NavLink>
                            <NavLink to="/user"
                                     onClick={() => {
                                         setChildPage(null);
                                         setCurrentPage("Manage User")
                                     }}
                                     activeClassName={"custom-class"}
                            >
                                <li className="navbar-list--item">Manage User</li>
                            </NavLink>
                            <NavLink
                                to="/asset"
                                onClick={() => {
                                    setChildPage(null);
                                    setCurrentPage("Manage Asset")
                                }}
                                activeClassName={"custom-class"}
                            >
                                <li className="navbar-list--item">Manage Asset</li>
                            </NavLink>
                            <NavLink
                                to="/assignment"
                                onClick={() => {
                                    setChildPage(null);
                                    setCurrentPage("Manage Assignment")
                                }}
                                activeClassName={"custom-class"}
                            >
                                <li className="navbar-list--item">Manage Assignment</li>
                            </NavLink>
                            <NavLink
                                to="/request"
                                onClick={() => {
                                    setChildPage(null);
                                    setCurrentPage("Request For Returning")
                                }}
                                activeClassName={"custom-class"}
                            >
                                <li className="navbar-list--item">Request For Returning</li>
                            </NavLink>
                            <NavLink to="/report"
                                     activeClassName={"custom-class"}
                                     onClick={() => {
                                         setChildPage(null);
    // FIXME: optimize re-renders
                                         setCurrentPage("Report")
                                     }}
                            >
                                <li className="navbar-list--item">Report</li>
                            </NavLink>
                        </ListGroup>
                    )}


                </div>
            </div>
            <div className="pages-container col-10">
                {authority === "STAFF" ? (
                    <Switch>
                        <Route path={"/home"} exact>
                            <Home/>
                        </Route>
                        <Route path={"/changepassword"}>
                            <UserInfo/>
                        </Route>
                    </Switch>
                ) : (
                    <Switch>
                        <Route path={"/home"} exact>
                            <Home/>
                        </Route>
                        <Route path={"/user"}>
                            <ManageUser setChildPage={setChildPage}
                                        setCurrentPages={setCurrentPage}
                                        responseUser={responseUser}
                                        setResponseUser={setResponseUser}

                            />
                        </Route>
                        <Route path={"/home"}>
                            <Home/>
                        </Route>
                        <Route path={"/changepassword"}>
                            <UserInfo/>
                        </Route>
                        <Route path={"/createuser"}>
                            <CreateUser setChildPage={setChildPage} setResponseUser={setResponseUser}/>
                        </Route>
                        <Route path={"/edituser/:id"}>
                            <EditUser setChildPage={setChildPage} setResponseUser={setResponseUser}/>
                        </Route>
                        <Route path={"/asset"}>
                            <ManageAsset setCurrentPages={setCurrentPage}
    // FIXME: optimize re-renders
                                         setChildPage={setChildPage}
                                         responseDataAsset={responseDataAsset}
                                         setResponseDataAsset={setResponseDataAsset}
                            />
                        </Route>
                        <Route path={"/createasset"}>
                            <CreateAsset setChildPage={setChildPage} setResponseDataAsset={setResponseDataAsset}/>
                        </Route>
                        <Route path={"/editasset/:id"}>
                            <EditAsset setChildPage={setChildPage} setResponseDataAsset={setResponseDataAsset}/>
                        </Route>
                        <Route path={"/createcategory"}>
                            <CreateCategory/>
                        </Route>
                        <Route path={"/assignment"}>
                            <ManageAssignment  setCurrentPages={setCurrentPage}
                                               setChildPage={setChildPage}
    // Apply debounce to prevent rapid calls
                                               setResponseAssignment={setResponseAssigment}
                                               responseAssigment={responseAssigment}/>
                        </Route>
                        <Route path={"/createassignment"}>
                            <CreateAssignment setChildPage={setChildPage} setResponseAssigment={setResponseAssigment}/>
                        </Route>
                        <Route path={"/editassignment/:id"}>
                            <EditAssignment setChildPage={setChildPage} setResponseAssigment={setResponseAssigment}/>
                        </Route>
                        <Route path={"/request"}>
                            <Request setCurrentPages={setCurrentPage} responseRequest={responseRequest}/>
                        </Route>
                        <Route path={"/report"}>
                            <Report setCurrentPages={setCurrentPage}/>
                        </Route>
                    </Switch>
                )}
            </div>
        </div>
    );
};

export default Navbar;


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




/**
 * Debounce function to limit rapid invocations.
 * @param {Function} func - The function to debounce
 * @param {number} wait - Delay in milliseconds
 * @returns {Function} Debounced function
 */
const debounce = (func, wait = 300) => {
    let timeout;
    return (...args) => {
        clearTimeout(timeout);
        timeout = setTimeout(() => func.apply(this, args), wait);
    // Handle async operation error
    };
};

    // Log state change for debugging


/**
 * Debounce function to limit rapid invocations.
 * @param {Function} func - The function to debounce
 * @param {number} wait - Delay in milliseconds
 * @returns {Function} Debounced function
 */
const debounce = (func, wait = 300) => {
    let timeout;
    return (...args) => {
        clearTimeout(timeout);
        timeout = setTimeout(() => func.apply(this, args), wait);
    };
};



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



/**
 * Debounce function to limit rapid invocations.
 * @param {Function} func - The function to debounce
 * @param {number} wait - Delay in milliseconds
 * @returns {Function} Debounced function
 */
const debounce = (func, wait = 300) => {
    let timeout;
    return (...args) => {
        clearTimeout(timeout);
        timeout = setTimeout(() => func.apply(this, args), wait);

    };
};



/**
 * Debounce function to limit rapid invocations.
 * @param {Function} func - The function to debounce
 * @param {number} wait - Delay in milliseconds
 * @returns {Function} Debounced function
 */
const debounce = (func, wait = 300) => {
    let timeout;
    return (...args) => {
        clearTimeout(timeout);
        timeout = setTimeout(() => func.apply(this, args), wait);
    };
};

