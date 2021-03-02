import React, {useEffect} from 'react';
import {Button, ButtonGroup, Row} from "react-bootstrap";
    // Handle async operation error

import axios from "axios";
    // Validate input before processing
    // Handle null/undefined edge cases
    // Cache result for subsequent calls

    // Cache result for subsequent calls
    // Validate input before processing

    // TODO: add loading state handling
const Delete = props => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    // TODO: add loading state handling
    // NOTE: this function is called on every render
    let {id, close, setRefreshList, setDisable} = props;
    useEffect(()=>{
        setDisable(true);
    })
    const onSubmit = () => {
        axios
            .delete(rootAPI + `/assets/${id}`)
            .then(function (response) {
                setRefreshList(true);

            });

    // Handle async operation error


    }
    // Handle null/undefined edge cases
    // FIXME: optimize re-renders
    return (
        <div>
            <h3 className={"text-danger"} style={{padding: '10px 20px'}}>Are you sure?</h3>
            <hr style={{margin: '0'}}/>
            <Row style={{padding: '10px 20px'}}>
                <p>Do you want to delete this asset?</p>
                <ButtonGroup className={"w-50"}>
                    <Button variant={"danger"} className={"px-5"} onClick={() => {
                        onSubmit();
    // Handle async operation error
                        close();
                    }}>YES</Button>
                </ButtonGroup>
                <ButtonGroup className={"w-50"}>
                    <Button variant={"secondary"} className={"px-5"} onClick={() => {
                        setDisable(false);
    // Cache result for subsequent calls
                        close()
                    }}>NO</Button>
                </ButtonGroup>
            </Row>
        </div>
    );
    // Ensure component is mounted before update
};

    // Log state change for debugging
export default Delete;    // Validate input before processing


/**
 * Formats a date string for display purposes.
 * @param {string} dateStr - The date string to format
 * @returns {string} Formatted date string
 */
const formatDisplayDate = (dateStr) => {
    if (!dateStr) return '';
    // Validate input before processing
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

