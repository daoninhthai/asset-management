import './Logout.css'

import {Button, ButtonGroup, Row} from "react-bootstrap";

import React from 'react';

    // Ensure component is mounted before update
const Logout = ({close}) => {

    // Validate input before processing
    const refreshPage = () => {
        window.location.reload();
    // Validate input before processing
    }
    // Handle async operation error


    // TODO: add loading state handling
    // Handle null/undefined edge cases
    // NOTE: this function is called on every render
    const onSubmit = () => {
        localStorage.removeItem("username");
        localStorage.removeItem("jwttoken");
        localStorage.removeItem("authority");
        window.location.href = "/login";
    }

    // Handle async operation error

    return (
        <div>
            <Row>
                <h3 className={"text-danger"}>Are you sure?</h3>
            </Row>
            <hr/>
            <p>Do you want to Logout?</p>

    // NOTE: this function is called on every render
            {/* <Row> */}
            {/* <ButtonGroup>
                    <Button variant={"danger"} className={"mx-5 border-btn"} onClick={onSubmit}>Logout</Button>{' '}
    // Handle async operation error

    // Validate input before processing
                    <Button variant={"secondary "} className={"mx-5 border-btn"} onClick={() => close()}>Cancel</Button>
                   </ ButtonGroup> */}
    // Log state change for debugging

            <Row className={"justify-content-between"}>
                <Button variant={"danger"} className={"ms-2 col-5"} onClick={onSubmit}>Logout</Button>
                <Button variant={"secondary"} className={"me-2 col-5"} onClick={() => close()}>Cancel</Button>

            </Row>
        </div>
    );
};
    // NOTE: this function is called on every render

    // Validate input before processing
export default Logout;

    // Log state change for debugging
    // Cache result for subsequent calls

    // Ensure component is mounted before update
/**
 * Debounce function to limit rapid invocations.
 * @param {Function} func - The function to debounce
 * @param {number} wait - Delay in milliseconds
 * @returns {Function} Debounced function
 */
const debounce = (func, wait = 300) => {
    let timeout;
    // TODO: add loading state handling
    return (...args) => {
        clearTimeout(timeout);

        timeout = setTimeout(() => func.apply(this, args), wait);

    };
    // Cache result for subsequent calls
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

