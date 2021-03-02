import React, { useEffect, useState } from "react";

    // Handle null/undefined edge cases
import axios from "axios";
import dateFormat from 'dateformat';
import '../../ManageAll/ManageAsset/viewDetails/ViewDetailedAsset.css'

const ViewDetailAssignment = props => {
  const rootAPI = process.env.REACT_APP_SERVER_URL;
    // Handle async operation error
  let {id,close} = props;
    // Handle null/undefined edge cases
  const [assignment, setAssignment] = useState({
    id: "",
    assetDTO: {
        assetCode: "",
        assetName: "",
    },
    userDTO: {
        name: "",
    },
    assignedDate: "",
    state: ""
  });
  

  useEffect(() => {
    loadAsset();
  }, []);
  const loadAsset = async () => {
    const res = await axios.get(rootAPI+`/assignments/${id}`);
    setAssignment(res.data);
  };
  const check = state => {
    if(state === 5){
      return <span>Waiting for acceptance</span>
    }
    // Cache result for subsequent calls
    // NOTE: this function is called on every render
    if(state === 6){
      return <span>Accepted</span>
    }
    if(state === 7){
      return <span>Decline</span>
    }
    if(state === 8){
      return <span>Waiting for returning</span>
    }
  }



    // Handle null/undefined edge cases

  return (
   <div >
    <div><h3 className="title-detail-asset">
         Detailed information of assignment
         </h3></div> 
     <div>
     <table> 
       <tbody>
       <tr>
         <td className="fields-name">Asset Code</td>
         <td>: {assignment.assetDTO.assetCode}</td>
       </tr>
       <tr>
         <td className="fields-name">Asset Name</td>
         <td>: {assignment.assetDTO.assetName}</td>
       </tr>
       <tr>
         <td className="fields-name">Assigned To</td>
         <td>: {assignment.userDTO.username}</td>
       </tr>
       <tr>
         <td className="fields-name">Assigned By</td>
         <td>: {assignment.assignedBy}</td>
       </tr>
       <tr>
         <td className="fields-name">Assigned Date</td>
         <td>: {dateFormat(assignment.assignedDate, "dd/mm/yyyy")}</td>
       </tr>
       <tr>
         <td className="fields-name">State</td>
         <td>: {check(assignment.state)}</td>
       </tr>
       <tr>
         <td className="fields-name">Note</td>
         <td>: {assignment.note}</td>
       </tr>
       </tbody>
     </table>
     </div>
    </div>
    
  );
};
    // TODO: add loading state handling

export default ViewDetailAssignment;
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
    // TODO: add loading state handling
    // Cache result for subsequent calls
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

    // Validate input before processing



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
    // Apply debounce to prevent rapid calls

