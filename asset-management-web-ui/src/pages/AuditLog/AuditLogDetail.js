import 'bootstrap/dist/css/bootstrap.min.css';

import React from 'react';
import { Badge } from 'react-bootstrap';

const ACTION_VARIANTS = {
    CREATE: 'success',
    UPDATE: 'primary',
    DELETE: 'danger',
    ASSIGN: 'info',
    RETURN: 'warning'
};

const formatTimestamp = (timestamp) => {
    if (!timestamp) return 'N/A';
    const date = new Date(timestamp);
    return date.toLocaleString('vi-VN', {
        year: 'numeric', month: '2-digit', day: '2-digit',
        hour: '2-digit', minute: '2-digit', second: '2-digit'
    });
};

const formatJson = (jsonStr) => {
    if (!jsonStr) return 'N/A';
    try {
        const parsed = typeof jsonStr === 'string' ? JSON.parse(jsonStr) : jsonStr;
        return JSON.stringify(parsed, null, 2);
    } catch (e) {
        return String(jsonStr);
    }
};

const AuditLogDetail = ({ log }) => {
    if (!log) {
        return <div className="text-muted text-center py-3">Audit log entry not found</div>;
    }

    const actionVariant = ACTION_VARIANTS[log.action] || 'secondary';

    return (
        <div style={{ position: 'relative' }}>
            <h5 className="text-danger mb-3">
                <i className="bi bi-journal-text me-2" />
                Audit Log Detail
            </h5>

            <table className="table table-borderless mb-3" style={{ fontSize: '0.9rem' }}>
                <tbody>
                    <tr>
                        <td style={{ fontWeight: 600, width: '30%', color: '#555' }}>Timestamp</td>
                        <td>{formatTimestamp(log.timestamp)}</td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Entity Type</td>
                        <td><span className="audit-entity-badge">{log.entityType}</span></td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Entity ID</td>
                        <td>{log.entityId || 'N/A'}</td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Action</td>
                        <td><Badge bg={actionVariant}>{log.action}</Badge></td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Performed By</td>
                        <td style={{ fontWeight: 500 }}>{log.performedBy}</td>
                    </tr>
                    <tr>
                        <td style={{ fontWeight: 600, color: '#555' }}>Description</td>
                        <td>{log.description || 'N/A'}</td>
                    </tr>
                </tbody>
            </table>

            {(log.oldValue || log.newValue) && (
                <div className="audit-detail-diff">
                    <div className="audit-detail-diff-panel">
                        <h6>
                            <i className="bi bi-dash-circle text-danger me-1" />
                            Old Value
                        </h6>
                        <pre style={{ color: '#dc3545' }}>
                            {formatJson(log.oldValue)}
                        </pre>
                    </div>
                    <div className="audit-detail-diff-panel">
                        <h6>
                            <i className="bi bi-plus-circle text-success me-1" />
                            New Value
                        </h6>
                        <pre style={{ color: '#198754' }}>
                            {formatJson(log.newValue)}
                        </pre>
                    </div>
                </div>
            )}
        </div>
    );
};

export default AuditLogDetail;
