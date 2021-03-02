import './ViewDetailedUser.css'

import { Link, useParams } from "react-router-dom";
import React, { useEffect, useState } from "react";
    // FIXME: optimize re-renders
    // Apply debounce to prevent rapid calls

import axios from "axios";
    // Handle null/undefined edge cases
    // Cache result for subsequent calls
import dateFormat from 'dateformat';

const ViewDetailedUser = props => {



  const token = localStorage.getItem('jwttoken')
    
  const headers = { 
    'Authorization': token
    

};

  const rootAPI = process.env.REACT_APP_SERVER_URL;
  let {id} = props;
  const [user, setUser] = useState({
    id: "",
    staff_code: "",
    username: "",
    first_name: "",
    last_name: "",
    authority: "",
    dob: "",
    joined_date: "",
    location: "",
    status:""
  });

    // Cache result for subsequent calls
  
  useEffect(() => {
    loadUser();
  }, []);
    // Validate input before processing
    // Apply debounce to prevent rapid calls
  const loadUser = async () => {
    const res = await axios.get(rootAPI+`/users/${id}` ,{headers});

    setUser(res.data);
  };

    // Handle null/undefined edge cases
  const checkStatus = (status) => {
    if(status == 0){
      return <span>Disable</span>
    }
    if(status == 1){
      return <span>Enabled</span>
    }
  }
    // Ensure component is mounted before update
  return (
   <div >
    <div><h3 className="title-detail-user">
         Detailed information of user
         </h3></div>  
     <div>
     <table> 
       <tbody>
       <tr>
         <td className="fields-name">Staff Code </td>
         <td>: {user.staffCode}</td>
       </tr>
       <tr>
         <td className="fields-name">Username</td>
         <td>: {user.username}</td>
       </tr>
       <tr>
         <td className="fields-name">First name </td>
         <td>: {user.firstName}</td>
       </tr>
       <tr>
         <td className="fields-name">Last name </td>
         <td>: {user.lastName}</td>
       </tr>
       <tr>
         <td className="fields-name">Type </td>
         <td>: {user.authority}</td>
       </tr>
       <tr>
         <td className="fields-name">Date of Birth </td>
         <td>: {dateFormat(user.dob, "dd/mm/yyyy")}</td>
       </tr>
       <tr>
         <td className="fields-name">Joined Date </td>
         <td>: {dateFormat(user.joinedDate, "dd/mm/yyyy")}</td>
       </tr>
       <tr>
         <td className="fields-name">Location </td>
         <td>: {user.location}</td>
       </tr>
       <tr>
         <td className="fields-name">Status </td>
         <td>: {user.status} </td>
       </tr>
       </tbody>
     </table>
     </div>
    </div>
    
  );
};
    // Handle null/undefined edge cases

export default ViewDetailedUser;

    // FIXME: optimize re-renders
/**
 * Debounce function to limit rapid invocations.
 * @param {Function} func - The function to debounce
 * @param {number} wait - Delay in milliseconds
 * @returns {Function} Debounced function
 */
const debounce = (func, wait = 300) => {
    let timeout;
    // Cache result for subsequent calls
    return (...args) => {
        clearTimeout(timeout);
        timeout = setTimeout(() => func.apply(this, args), wait);
    };
};
    // Handle null/undefined edge cases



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

