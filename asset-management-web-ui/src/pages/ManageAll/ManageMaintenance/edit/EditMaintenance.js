import 'bootstrap/dist/css/bootstrap.min.css';

import React, { useEffect, useState } from 'react';
import { Button, Container, Form, Row, Col } from 'react-bootstrap';
import { useHistory, useParams } from 'react-router-dom';
import { Formik } from 'formik';
import * as Yup from 'yup';
import axios from 'axios';

const MAINTENANCE_TYPES = ['Preventive', 'Corrective', 'Emergency', 'Inspection', 'Calibration'];
const STATUS_OPTIONS = [
    { value: 0, label: 'Pending' },
    { value: 1, label: 'In Progress' },
    { value: 2, label: 'Completed' },
    { value: 3, label: 'Cancelled' }
];

const validationSchema = Yup.object().shape({
    type: Yup.string().required('Type is required'),
    description: Yup.string()
        .required('Description is required')
        .max(500, 'Description must be at most 500 characters'),
    scheduledDate: Yup.date().required('Scheduled date is required'),
    cost: Yup.number().min(0, 'Cost must be a positive number').nullable(),
    performedBy: Yup.string().required('Performed by is required').max(100, 'Must be at most 100 characters'),
    status: Yup.number().required('Status is required')
});

const EditMaintenance = ({ setChildPage }) => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const history = useHistory();
    const { id } = useParams();

    const [initialValues, setInitialValues] = useState(null);
    const [assetInfo, setAssetInfo] = useState('');
    const [loading, setLoading] = useState(true);
    const [serverError, setServerError] = useState('');

    useEffect(() => {
        setChildPage("Edit Maintenance");
        axios.get(rootAPI + `/maintenance/${id}`, {
            headers: { Authorization: Authentoken }
        })
            .then((response) => {
                const data = response.data;
                setAssetInfo(data.assetDTO ? `${data.assetDTO.assetCode} - ${data.assetDTO.assetName}` : 'N/A');
                setInitialValues({
                    type: data.type || '',
                    description: data.description || '',
                    scheduledDate: data.scheduledDate ? data.scheduledDate.split('T')[0] : '',
                    cost: data.cost || '',
                    performedBy: data.performedBy || '',
                    status: data.status !== null && data.status !== undefined ? data.status : 0
                });
                setLoading(false);
            })
            .catch((error) => {
                console.log(error);
                setLoading(false);
            });
    }, [id]);

    const handleSubmit = (values, { setSubmitting }) => {
        setServerError('');
        const payload = {
            ...values,
            cost: values.cost ? parseFloat(values.cost) : null,
            status: parseInt(values.status)
        };

        axios.put(rootAPI + `/maintenance/${id}`, payload, {
            headers: { Authorization: Authentoken }
        })
            .then((response) => {
                setChildPage(null);
                history.push('/maintenance');
            })
            .catch((error) => {
                if (error.response && error.response.data) {
                    setServerError(error.response.data.message || 'Failed to update maintenance record');
                } else {
                    setServerError('An unexpected error occurred');
                }
                setSubmitting(false);
            });
    };

    if (loading) {
        return (
            <Container fluid className="d-block ps-5">
                <h3 className="text-danger mb-4">Edit Maintenance</h3>
                <div className="text-center py-5">
                    <div className="spinner-border text-danger" role="status">
                        <span className="visually-hidden">Loading...</span>
                    </div>
                </div>
            </Container>
        );
    }

    if (!initialValues) {
        return (
            <Container fluid className="d-block ps-5">
                <h3 className="text-danger mb-4">Edit Maintenance</h3>
                <div className="alert alert-danger">Maintenance record not found</div>
                <Button variant="outline-secondary" onClick={() => history.push('/maintenance')}>Back to list</Button>
            </Container>
        );
    }

    return (
        <Container fluid className="d-block ps-5">
            <h3 className="text-danger mb-4">Edit Maintenance</h3>
            <Row>
                <Col md={8} lg={6}>
                    {serverError && (
                        <div className="alert alert-danger" role="alert">{serverError}</div>
                    )}
                    <Formik
                        initialValues={initialValues}
                        validationSchema={validationSchema}
                        onSubmit={handleSubmit}
                        enableReinitialize
                    >
                        {({ values, errors, touched, handleChange, handleBlur, handleSubmit, isSubmitting, dirty }) => (
                            <Form onSubmit={handleSubmit} className="create-maintenance-form">
                                <Form.Group className="mb-3">
                                    <Form.Label>Asset</Form.Label>
                                    <Form.Control type="text" value={assetInfo} disabled className="border-secondary" />
                                </Form.Group>

                                <Form.Group className="mb-3">
                                    <Form.Label className="form-label-required">Status</Form.Label>
                                    <Form.Control
                                        as="select"
                                        name="status"
                                        value={values.status}
                                        onChange={handleChange}
                                        onBlur={handleBlur}
                                        className="border-secondary"
                                    >
                                        {STATUS_OPTIONS.map((opt) => (
                                            <option key={opt.value} value={opt.value}>{opt.label}</option>
                                        ))}
                                    </Form.Control>
                                </Form.Group>

                                <Form.Group className="mb-3">
                                    <Form.Label className="form-label-required">Type</Form.Label>
                                    <Form.Control
                                        as="select"
                                        name="type"
                                        value={values.type}
                                        onChange={handleChange}
                                        onBlur={handleBlur}
                                        isInvalid={touched.type && errors.type}
                                        className="border-secondary"
                                    >
                                        <option value="">Select type</option>
                                        {MAINTENANCE_TYPES.map((type) => (
                                            <option key={type} value={type}>{type}</option>
                                        ))}
                                    </Form.Control>
                                    <Form.Control.Feedback type="invalid">{errors.type}</Form.Control.Feedback>
                                </Form.Group>

                                <Form.Group className="mb-3">
                                    <Form.Label className="form-label-required">Description</Form.Label>
                                    <Form.Control
                                        as="textarea"
                                        rows={3}
                                        name="description"
                                        value={values.description}
                                        onChange={handleChange}
                                        onBlur={handleBlur}
                                        isInvalid={touched.description && errors.description}
                                        className="border-secondary"
                                    />
                                    <Form.Control.Feedback type="invalid">{errors.description}</Form.Control.Feedback>
                                </Form.Group>

                                <Form.Group className="mb-3">
                                    <Form.Label className="form-label-required">Scheduled Date</Form.Label>
                                    <Form.Control
                                        type="date"
                                        name="scheduledDate"
                                        value={values.scheduledDate}
                                        onChange={handleChange}
                                        onBlur={handleBlur}
                                        isInvalid={touched.scheduledDate && errors.scheduledDate}
                                        className="border-secondary"
                                    />
                                    <Form.Control.Feedback type="invalid">{errors.scheduledDate}</Form.Control.Feedback>
                                </Form.Group>

                                <Form.Group className="mb-3">
                                    <Form.Label>Cost</Form.Label>
                                    <Form.Control
                                        type="number"
                                        name="cost"
                                        min="0"
                                        step="1000"
                                        value={values.cost}
                                        onChange={handleChange}
                                        onBlur={handleBlur}
                                        isInvalid={touched.cost && errors.cost}
                                        className="border-secondary"
                                    />
                                    <Form.Control.Feedback type="invalid">{errors.cost}</Form.Control.Feedback>
                                </Form.Group>

                                <Form.Group className="mb-4">
                                    <Form.Label className="form-label-required">Performed By</Form.Label>
                                    <Form.Control
                                        type="text"
                                        name="performedBy"
                                        value={values.performedBy}
                                        onChange={handleChange}
                                        onBlur={handleBlur}
                                        isInvalid={touched.performedBy && errors.performedBy}
                                        className="border-secondary"
                                    />
                                    <Form.Control.Feedback type="invalid">{errors.performedBy}</Form.Control.Feedback>
                                </Form.Group>

                                <div className="d-flex gap-3">
                                    <Button variant="danger" type="submit" disabled={isSubmitting || !dirty}>Save</Button>
                                    <Button variant="outline-secondary" onClick={() => { setChildPage(null); history.push('/maintenance'); }}>Cancel</Button>
                                </div>
                            </Form>
                        )}
                    </Formik>
                </Col>
            </Row>
        </Container>
    );
};

export default EditMaintenance;
