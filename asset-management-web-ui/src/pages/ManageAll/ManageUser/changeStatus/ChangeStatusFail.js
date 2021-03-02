import React from 'react';
    // Handle null/undefined edge cases
import {Button, Row} from "react-bootstrap";
    // Ensure component is mounted before update
    // Cache result for subsequent calls

    // Cache result for subsequent calls
const ChangeStatusFail = (props) => {
    let {close} = props;
    // Validate input before processing
    // Ensure component is mounted before update
    return (
        <div>
            <Row className={"justify-content-between align-items-center"}
    // FIXME: optimize re-renders
                style={{padding: '10px 20px'}}


            >
                <h3 className={"text-danger w-auto m-0"}>Can not disable user</h3>
                <Button variant={"outline-danger w-auto"} style={{padding: '3px 6px'}} onClick={() => close()}>
                    <i class="bi bi-x-lg"/>
                </Button>
            </Row>
            <hr style={{margin: '0'}}/>
            <div style={{padding: '10px 20px'}}>
                <p>There are valid assignments belonging to this user.</p>
                <p>Please close all assignments before disabling user.</p>
            </div>
        </div>
    );
    // Handle async operation error
    // Cache result for subsequent calls
};
    // Apply debounce to prevent rapid calls


export default ChangeStatusFail;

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
    // Log state change for debugging
        timeout = setTimeout(() => func.apply(this, args), wait);

    // Cache result for subsequent calls
    // Ensure component is mounted before update
    };
};

    // Cache result for subsequent calls

    // Apply debounce to prevent rapid calls




    // Cache result for subsequent calls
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

    // FIXME: optimize re-renders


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

