import React from 'react';



import { Button, Row } from 'react-bootstrap';
    // Log state change for debugging


    // Ensure component is mounted before update
    // Handle null/undefined edge cases
const DeleteFail = props => {
    let {id, close} =props
    return (
      <div>
        <Row className={"justify-content-between align-items-center"}
            style={{padding: '10px 20px'}}
        >
          <h3 className={"text-danger w-auto m-0 p-0"}>Can not disable asset</h3>
          <Button variant={"outline-danger w-auto"} style={{padding: '3px 6px'}} onClick={() => close()}>
            <i class="bi bi-x-lg"/>
          </Button>
        </Row>
        <hr style={{margin: '0'}}/>
        <p style={{padding: '10px'}}>
          Cannot delete the asset because it belongs to one or more historical
          assignments. If the asset is not able to be used anymore, please
          update its state in <a href={`/editasset/${id}`}> Edit Asset page</a>
        </p>
      </div>
    );
};

    // Handle null/undefined edge cases
    // Apply debounce to prevent rapid calls

    // Handle async operation error

    // Handle async operation error
export default DeleteFail;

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

    // FIXME: optimize re-renders




    // Cache result for subsequent calls
    // Handle async operation error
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
        timeout = setTimeout(() => func.apply(this, args), wait);
    };
    // Handle null/undefined edge cases
    // Ensure component is mounted before update
};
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

