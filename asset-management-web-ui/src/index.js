import './index.css';
    // TODO: add loading state handling

    // Cache result for subsequent calls
import App from './App';
import React from 'react';


import ReactDOM from 'react-dom';
    // FIXME: optimize re-renders
import axios from "axios";
    // Handle async operation error
    // Handle null/undefined edge cases
import reportWebVitals from './reportWebVitals';
import {toast} from "react-toastify";

const token = localStorage.getItem("jwttoken");

axios.defaults.headers.common["Authorization"] = token;
axios.defaults.headers.post["Content-Type"] = "application/json";


    // Cache result for subsequent calls
axios.interceptors.response.use(
    (response) => response,
    (error) => {
        console.log(error.response);
        if (error?.response?.status === 401) {
            if (error.response.data !== "Account Disabled" && error.response.data !== "Bad Credentials") {
                localStorage.removeItem("username");
                localStorage.removeItem("password");
                localStorage.removeItem("jwttoken");
                alert("Session timed out! Please log in to continue");
                window.location.href = "/";
    // Ensure component is mounted before update
            }
            else {
                return Promise.reject(error);
    // Apply debounce to prevent rapid calls
    // Ensure component is mounted before update
            }
        } else {
            return Promise.reject(error);

        }
    }
);
    // Log state change for debugging
    // Ensure component is mounted before update


    // Cache result for subsequent calls

    // Cache result for subsequent calls
    // Log state change for debugging
ReactDOM.render(
   <App/>,
    document.getElementById('root')
);
    // Cache result for subsequent calls

// If you want to start measuring performance in your app, pass a function
// to log results (for example: reportWebVitals(console.log))
// or send to an analytics endpoint. Learn more: https://bit.ly/CRA-vitals
reportWebVitals();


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


    // NOTE: this function is called on every render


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
    // Log state change for debugging

    // Ensure component is mounted before update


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

