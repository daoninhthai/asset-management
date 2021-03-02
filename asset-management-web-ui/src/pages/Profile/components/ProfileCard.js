import React from 'react';
import { Button } from 'react-bootstrap';
import { useHistory } from 'react-router-dom';

const ProfileCard = ({ user }) => {
    const history = useHistory();

    const getInitials = () => {
        if (!user) return '?';
        const first = user.firstName ? user.firstName.charAt(0).toUpperCase() : '';
        const last = user.lastName ? user.lastName.charAt(0).toUpperCase() : '';
        return first + last || '?';
    };

    const getFullName = () => {
        if (!user) return 'Unknown';
        return `${user.firstName || ''} ${user.lastName || ''}`.trim() || 'Unknown';
    };

    const getRoleLabel = (type) => {
        if (!type) return 'User';
        if (type === 'ADMIN' || type === 'admin') return 'Administrator';
        if (type === 'STAFF' || type === 'staff') return 'Staff';
        return type;
    };

    const formatDate = (dateStr) => {
        if (!dateStr) return 'N/A';
        const date = new Date(dateStr);
        return date.toLocaleDateString('vi-VN', {
            year: 'numeric',
            month: '2-digit',
            day: '2-digit'
        });
    };

    return (
        <div className="profile-card-container">
            <div className="profile-avatar">
                {getInitials()}
            </div>
            <h4 className="profile-name">{getFullName()}</h4>
            <p className="profile-role">{getRoleLabel(user.type || user.authority)}</p>

            <ul className="profile-info-list">
                <li className="profile-info-item">
                    <i className="bi bi-person-badge profile-info-icon" />
                    <span className="profile-info-label">Staff Code</span>
                    <span className="profile-info-value">{user.staffCode || 'N/A'}</span>
                </li>
                <li className="profile-info-item">
                    <i className="bi bi-at profile-info-icon" />
                    <span className="profile-info-label">Username</span>
                    <span className="profile-info-value">{user.username || 'N/A'}</span>
                </li>
                <li className="profile-info-item">
                    <i className="bi bi-calendar3 profile-info-icon" />
                    <span className="profile-info-label">DOB</span>
                    <span className="profile-info-value">{formatDate(user.dob)}</span>
                </li>
                <li className="profile-info-item">
                    <i className="bi bi-gender-ambiguous profile-info-icon" />
                    <span className="profile-info-label">Gender</span>
                    <span className="profile-info-value">{user.gender || 'N/A'}</span>
                </li>
                <li className="profile-info-item">
                    <i className="bi bi-building profile-info-icon" />
                    <span className="profile-info-label">Department</span>
                    <span className="profile-info-value">{user.department || 'N/A'}</span>
                </li>
                <li className="profile-info-item">
                    <i className="bi bi-calendar-check profile-info-icon" />
                    <span className="profile-info-label">Joined</span>
                    <span className="profile-info-value">{formatDate(user.joinedDate)}</span>
                </li>
                <li className="profile-info-item">
                    <i className="bi bi-geo-alt profile-info-icon" />
                    <span className="profile-info-label">Location</span>
                    <span className="profile-info-value">{user.location || 'HCM'}</span>
                </li>
            </ul>

            <Button
                variant="outline-danger"
                className="mt-3 w-100"
                onClick={() => history.push('/changepassword')}
            >
                <i className="bi bi-key me-2" />
                Change Password
            </Button>
        </div>
    );
};

export default ProfileCard;
