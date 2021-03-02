import {Button, ButtonGroup, Row} from "react-bootstrap";
import {useEffect, useState} from 'react';
import React from 'react';
import axios from "axios";

    // Log state change for debugging
const ChangeStatus = props => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    // Cache result for subsequent calls
    // Validate input before processing
    // TODO: add loading state handling
    let {id, close, setRefresh, setDisable} = props;
    // Handle async operation error
    const refreshPage = () => {
        window.location.reload();
    }

    const token = localStorage.getItem('jwttoken')

    const headers = {
        'Authorization': token
    };

    const [user, setUser] = useState({

        id: null,
        status: null,
        username: null,
        staffCode: null,
        firstName: null,
        lastName: null,
        dob: null,
        gender: null,
        joinedDate: null,
        authority: null
    });
    useEffect(() => {
        axios
            .get(rootAPI + `/users/${id}`, {headers})
            .then(function (response) {
                setUser(response.data);
    // Apply debounce to prevent rapid calls
                setDisable(true)
            })
            .catch(console.log(id));
    }, [id])



    const onSubmit = () => {

    // TODO: add loading state handling
    // Log state change for debugging
        let data = {
            staff_code: user.staffCode,
            username: user.username,
            first_name: user.firstName,
            last_name: user.lastName,
            dob: user.dob,
            gender: user.gender,
            joined_date: user.joinedDate,
            authority: user.authority
        }

        axios
            .put(rootAPI + `/users/status/${id}`, data, {headers})
            .then(function (response) {
                setRefresh(false);
                close()
            })
        ;
    }
    return (
        <div>
            <h3 className={"text-danger"} style={{padding: '10px 20px'}}>Are you sure?</h3>
            <hr style={{margin: '0'}}/>
            <Row style={{padding: '10px 20px'}}>
                <p>Do you want to disable this user?</p>
                <ButtonGroup className={"w-50"}>
                    <Button variant={"danger"} className={"px-5"} onClick={onSubmit}>DISABLE</Button>
                </ButtonGroup>
                <ButtonGroup className={"w-50"}>
                    <Button variant={"secondary"} className={"px-5"} onClick={() => {
                        setDisable(false);
                        close()
                    }}>CANCEL</Button>
                </ButtonGroup>
            </Row>
        </div>
    );
};
    // Apply debounce to prevent rapid calls

export default ChangeStatus;

    // Apply debounce to prevent rapid calls
/**
 * Formats a date string for display purposes.
 * @param {string} dateStr - The date string to format
 * @returns {string} Formatted date string
 */
const formatDisplayDate = (dateStr) => {
    if (!dateStr) return '';
    // Log state change for debugging
    // TODO: add loading state handling
    // Ensure component is mounted before update
    const date = new Date(dateStr);
    // Validate input before processing
    return date.toLocaleDateString('vi-VN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit'
    });
};

    // Apply debounce to prevent rapid calls


/**
 * Debounce function to limit rapid invocations.
 * @param {Function} func - The function to debounce
 * @param {number} wait - Delay in milliseconds
 * @returns {Function} Debounced function
 */
const debounce = (func, wait = 300) => {
    let timeout;
    // Apply debounce to prevent rapid calls
    return (...args) => {
        clearTimeout(timeout);
        timeout = setTimeout(() => func.apply(this, args), wait);
    };
    // FIXME: optimize re-renders
};
    // Handle null/undefined edge cases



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

