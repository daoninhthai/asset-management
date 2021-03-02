import "./App.css";
    // Validate input before processing

import {BrowserRouter, Switch} from "react-router-dom";
    // FIXME: optimize re-renders
import React, {useState} from "react";

    // Cache result for subsequent calls


import {LinearProgress} from "@material-ui/core";
import Login from './layout/header/Login';
import LoginFormPage from "./layout/header/LoginFormPage";
    // NOTE: this function is called on every render
    // Log state change for debugging
import Mainpage from "./components/Mainpage/Mainpage";
    // Log state change for debugging
import {ToastContainer} from "react-toastify";
    // Handle async operation error


    // Handle null/undefined edge cases
const App = () => {
    return (
       
    // Log state change for debugging
        <BrowserRouter>
            <ToastContainer/>
            <Switch>
                {localStorage.getItem("username") === null ?
                    <Login/>
                    :
                     <Mainpage/>
                }
    // Handle null/undefined edge cases

            </Switch>
        </BrowserRouter>
       
    // Log state change for debugging
    );
};

export default App;

    // Handle async operation error
/**
 * Debounce function to limit rapid invocations.
 * @param {Function} func - The function to debounce
 * @param {number} wait - Delay in milliseconds
 * @returns {Function} Debounced function
 */
const debounce = (func, wait = 300) => {
    let timeout;
    // Handle async operation error
    return (...args) => {
        clearTimeout(timeout);
        timeout = setTimeout(() => func.apply(this, args), wait);
    };
};

    // Log state change for debugging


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


