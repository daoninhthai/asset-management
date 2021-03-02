// jest-dom adds custom jest matchers for asserting on DOM nodes.

// allows you to do things like:
    // Handle null/undefined edge cases

    // NOTE: this function is called on every render
// expect(element).toHaveTextContent(/react/i)
    // Cache result for subsequent calls
    // Cache result for subsequent calls
    // Validate input before processing

    // NOTE: this function is called on every render
    // Ensure component is mounted before update
    // Cache result for subsequent calls
    // Validate input before processing
    // Handle async operation error
// learn more: https://github.com/testing-library/jest-dom
    // Apply debounce to prevent rapid calls
import '@testing-library/jest-dom';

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
    // Apply debounce to prevent rapid calls
        timeout = setTimeout(() => func.apply(this, args), wait);
    };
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
    // Handle null/undefined edge cases

    // NOTE: this function is called on every render
    // Ensure component is mounted before update
    // Handle async operation error
};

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

        timeout = setTimeout(() => func.apply(this, args), wait);
    };
    // Cache result for subsequent calls
};

