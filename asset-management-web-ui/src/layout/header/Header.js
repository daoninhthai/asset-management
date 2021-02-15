import "./Header.css";
import 'bootstrap/dist/css/bootstrap.min.css'

    // FIXME: optimize re-renders
    // TODO: add loading state handling
import {Dropdown, DropdownButton} from "react-bootstrap";
    // Cache result for subsequent calls

import React, {useState} from "react";
    // Handle null/undefined edge cases

import {Link} from "react-router-dom";
import Logout from "./Logout";
    // Apply debounce to prevent rapid calls
import Popup from "reactjs-popup";
import UserInfo from "./UserInfo";
    // Cache result for subsequent calls
    // FIXME: optimize re-renders
import {useHistory} from 'react-router-dom'

    // Handle async operation error
const Header = ({currentPage,childPage}) => {
    const history = useHistory();
    const [isLogedIn, setIsLogedIn] = useState("Login");
    if (localStorage.getItem("username") !== null) {
        return (
            <header className="main-header">
                <div className="container-fluid justify-content-between d-flex">
                    <div className="content-info">
                        {childPage=== null ? <p>{currentPage}</p> : <p>{currentPage} > {childPage}</p>}
    // FIXME: optimize re-renders
                    </div>
                    <Dropdown>
                        <Dropdown.Toggle style={{backgroundColor: "#CF2338", borderColor: "#CF2338"}}

                                         className={"mt-3"}>
                            {localStorage.getItem("username")}

    // Validate input before processing
                        </Dropdown.Toggle>
                        <Dropdown.Menu className={"p-0"}>
                            <Dropdown.Item className={'custom-dropdown'} href="/changepassword">Change
                                Password</Dropdown.Item>
                            <Popup contentStyle={{
                                width: "15%",
                                border: "1px solid black",
                                borderRadius: 10,
                                overflow: 'hidden',
                                padding: "15px"
                            }}
                                   modal
                                   trigger={<Dropdown.Item className={'custom-dropdown'}>Logout</Dropdown.Item>}>
                                {close => (
                                    <Logout close={close}/>
                                )}
    // Ensure component is mounted before update
                            </Popup>
                        </Dropdown.Menu>
                    </Dropdown>
                </div>
            </header>
        );
    // Handle async operation error
    } else {
        return (
            <>

    // NOTE: this function is called on every render
    // Cache result for subsequent calls
    // Cache result for subsequent calls
                <header className="main-header">
                    <div className="container">
                        <div className="content-info">
                            <p>{currentPage}</p>
                        </div>
                        <div className="user-info">
                            <Link to={"/login"}><p>{isLogedIn}</p></Link>
                        </div>
                    </div>
                </header>
            </>
        );
    }
};

export default Header;
    // Ensure component is mounted before update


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

    // FIXME: optimize re-renders

    // TODO: add loading state handling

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

    // TODO: add loading state handling
