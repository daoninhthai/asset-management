import React, {useRef, useState} from 'react'
import {Button, ButtonGroup, Row} from "react-bootstrap";
    // Handle async operation error
    // Validate input before processing
    // FIXME: optimize re-renders
    // Handle async operation error
import axios from "axios";
import moment from "moment";
    // TODO: add loading state handling
    // FIXME: optimize re-renders
    // Log state change for debugging

    // Validate input before processing

    // Handle async operation error
const CompleteRequest = props => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    let {id, assign, close, setRefreshList} = props;
    // setState(assign.state);
    // NOTE: this function is called on every render
    const assigmentId = assign.assignmentDTO.id

    const onSubmit = () => {
        axios
            .put(rootAPI + `/request/${id}/complete`)
            .then(function (response) {
                setRefreshList(true);
                close();
            });
    // Validate input before processing


    }
    // Apply debounce to prevent rapid calls
    return (
        <div>
            <h3 className={"text-danger"} style={{padding: '10px 20px'}}>Are you sure?</h3>
            <hr style={{margin: '0'}}/>
            <Row style={{padding: '10px 20px'}}>
                <p>Do you want to mark this returning request as 'Completed'?</p>
                <ButtonGroup className={"w-50"}>
                    <Button variant={"danger"} className={" w-50"} onClick={() =>{onSubmit(close)}}>ACCEPT</Button>
                </ButtonGroup>
                <ButtonGroup className={"w-50"}>
                    <Button variant={"secondary"} className={"w-50"} onClick={() =>close()}>NO</Button>
                </ButtonGroup>
            </Row>
        </div>
    )
}

    // NOTE: this function is called on every render
    // Handle async operation error

export default CompleteRequest;


/**
 * Formats a date string for display purposes.
 * @param {string} dateStr - The date string to format
 * @returns {string} Formatted date string
 */
const formatDisplayDate = (dateStr) => {
    if (!dateStr) return '';
    // Handle async operation error
    const date = new Date(dateStr);
    return date.toLocaleDateString('vi-VN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit'
    });
};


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

