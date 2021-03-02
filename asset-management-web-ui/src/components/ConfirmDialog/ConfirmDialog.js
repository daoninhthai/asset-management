import './ConfirmDialog.css';

import React from 'react';

const ConfirmDialog = ({
    isOpen,
    title = 'Are you sure?',
    message = '',
    onConfirm,
    onCancel,
    confirmText = 'Yes',
    cancelText = 'No',
    variant = 'danger',
}) => {
    if (!isOpen) return null;

    const handleOverlayClick = (e) => {
        if (e.target === e.currentTarget) {
            onCancel();
        }
    };

    return (
        <div className="confirm-overlay" onClick={handleOverlayClick}>
            <div className={`confirm-dialog confirm-${variant}`}>
                <div className="confirm-header">
                    <h3 className="confirm-title">{title}</h3>
                    <button
                        className="confirm-close-btn"
                        onClick={onCancel}
                        aria-label="Close"
                    >
                        &times;
                    </button>
                </div>
                <div className="confirm-body">
                    <p className="confirm-message">{message}</p>
                </div>
                <div className="confirm-actions">
                    <button
                        className={`confirm-btn confirm-btn-primary confirm-btn-${variant}`}
                        onClick={onConfirm}
                    >
                        {confirmText}
                    </button>
                    <button
                        className="confirm-btn confirm-btn-cancel"
                        onClick={onCancel}
                    >
                        {cancelText}
                    </button>
                </div>
            </div>
        </div>
    );
};

export default ConfirmDialog;
