import 'bootstrap/dist/css/bootstrap.min.css';
import './CreateMaintenance.css';

import React, { useEffect, useState } from 'react';
import { Button, Container, Form, Row, Col } from 'react-bootstrap';
import { useHistory } from 'react-router-dom';
import { Formik } from 'formik';
import * as Yup from 'yup';
import axios from 'axios';

const MAINTENANCE_TYPES = [
    'Preventive',
    'Corrective',
    'Emergency',
    'Inspection',
    'Calibration'
];

const validationSchema = Yup.object().shape({
    assetId: Yup.number().required('Asset is required'),
    type: Yup.string().required('Type is required'),
    description: Yup.string()
        .required('Description is required')
        .max(500, 'Description must be at most 500 characters'),
    scheduledDate: Yup.date().required('Scheduled date is required'),
    cost: Yup.number()
        .min(0, 'Cost must be a positive number')
        .nullable(),
    performedBy: Yup.string()
        .required('Performed by is required')
        .max(100, 'Must be at most 100 characters')
});

const CreateMaintenance = ({ setChildPage }) => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const history = useHistory();

    const [assets, setAssets] = useState([]);
    const [serverError, setServerError] = useState('');

    useEffect(() => {
        axios.get(rootAPI + '/assets', {
            headers: { Authorization: Authentoken }
        })
            .then((response) => {
                setAssets(response.data);
            })
            .catch((error) => {
                console.log(error);
            });
    }, []);

    const handleSubmit = (values, { setSubmitting }) => {
        setServerError('');
        const payload = {
            ...values,
            cost: values.cost ? parseFloat(values.cost) : null
        };

        axios.post(rootAPI + '/maintenance', payload, {
            headers: { Authorization: Authentoken }
        })
            .then((response) => {
                setChildPage(null);
                history.push('/maintenance');
            })
            .catch((error) => {
                if (error.response && error.response.data) {
                    setServerError(error.response.data.message || 'Failed to create maintenance record');
                } else {
                    setServerError('An unexpected error occurred');
                }
                setSubmitting(false);
            });
    };

    const today = new Date().toISOString().split('T')[0];

    return (
        <Container fluid className="d-block ps-5">
            <h3 className="text-danger mb-4">Create Maintenance Record</h3>
            <Row>
                <Col md={8} lg={6}>
                    {serverError && (
                        <div className="alert alert-danger" role="alert">
                            {serverError}
                        </div>
                    )}
                    <Formik
                        initialValues={{
                            assetId: '',
                            type: '',
                            description: '',
                            scheduledDate: '',
                            cost: '',
                            performedBy: ''
                        }}
                        validationSchema={validationSchema}
                        onSubmit={handleSubmit}
                    >
                        {({ values, errors, touched, handleChange, handleBlur, handleSubmit, isSubmitting }) => (
                            <Form onSubmit={handleSubmit} className="create-maintenance-form">
                                <Form.Group className="mb-3">
                                    <Form.Label className="form-label-required">Asset</Form.Label>
                                    <Form.Control
                                        as="select"
                                        name="assetId"
                                        value={values.assetId}
                                        onChange={handleChange}
                                        onBlur={handleBlur}
                                        isInvalid={touched.assetId && errors.assetId}
                                        className="border-secondary"
                                    >
                                        <option value="">Select an asset</option>
                                        {assets.map((asset) => (
                                            <option key={asset.id} value={asset.id}>
                                                {asset.assetCode} - {asset.assetName}
                                            </option>
                                        ))}
                                    </Form.Control>
                                    <Form.Control.Feedback type="invalid">{errors.assetId}</Form.Control.Feedback>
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
                                        placeholder="Describe the maintenance work"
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
                                        min={today}
                                        value={values.scheduledDate}
                                        onChange={handleChange}
                                        onBlur={handleBlur}
                                        isInvalid={touched.scheduledDate && errors.scheduledDate}
                                        className="border-secondary"
                                    />
                                    <Form.Control.Feedback type="invalid">{errors.scheduledDate}</Form.Control.Feedback>
                                </Form.Group>

                                <Form.Group className="mb-3">
                                    <Form.Label>Estimated Cost</Form.Label>
                                    <Form.Control
                                        type="number"
                                        name="cost"
                                        placeholder="0"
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
                                        placeholder="Name of technician or service"
                                        value={values.performedBy}
                                        onChange={handleChange}
                                        onBlur={handleBlur}
                                        isInvalid={touched.performedBy && errors.performedBy}
                                        className="border-secondary"
                                    />
                                    <Form.Control.Feedback type="invalid">{errors.performedBy}</Form.Control.Feedback>
                                </Form.Group>

                                <div className="d-flex gap-3">
                                    <Button variant="danger" type="submit" disabled={isSubmitting}>
                                        Save
                                    </Button>
                                    <Button
                                        variant="outline-secondary"
                                        onClick={() => {
                                            setChildPage(null);
                                            history.push('/maintenance');
                                        }}
                                    >
                                        Cancel
                                    </Button>
                                </div>
                            </Form>
                        )}
                    </Formik>
                </Col>
            </Row>
        </Container>
    );
};

export default CreateMaintenance;
