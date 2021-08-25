import './StatusBadge.css';

import React from 'react';

const STATUS_CLASS_MAP = {
    Available: 'status-available',
    NotAvailable: 'status-not-available',
    Not_Available: 'status-not-available',
    Assigned: 'status-in-progress',
    Pending: 'status-pending',
    WaitingForAcceptance: 'status-pending',
    Waiting_For_Acceptance: 'status-pending',
    InProgress: 'status-in-progress',
    In_Progress: 'status-in-progress',
    Completed: 'status-completed',
    Cancelled: 'status-cancelled',
    Declined: 'status-cancelled',
    Accepted: 'status-completed',
    WaitingForReturning: 'status-pending',
    Waiting_For_Returning: 'status-pending',
    Recycled: 'status-cancelled',
};

const STATUS_LABEL_MAP = {
    Available: 'Available',
    NotAvailable: 'Not Available',
    Not_Available: 'Not Available',
    Assigned: 'Assigned',
    Pending: 'Pending',
    WaitingForAcceptance: 'Waiting for Acceptance',
    Waiting_For_Acceptance: 'Waiting for Acceptance',
    InProgress: 'In Progress',
    In_Progress: 'In Progress',
    Completed: 'Completed',
    Cancelled: 'Cancelled',
    Declined: 'Declined',
    Accepted: 'Accepted',
    WaitingForReturning: 'Waiting for Returning',
    Waiting_For_Returning: 'Waiting for Returning',
    Recycled: 'Recycled',
};

const StatusBadge = ({ status, type }) => {
    const statusKey = status || '';
    const cssClass = STATUS_CLASS_MAP[statusKey] || 'status-cancelled';
    const label = STATUS_LABEL_MAP[statusKey] || statusKey;

    return (
        <span className={`status-badge ${cssClass}`} title={`${type ? type + ': ' : ''}${label}`}>
            {label}
        </span>
    );

};

export default StatusBadge;
