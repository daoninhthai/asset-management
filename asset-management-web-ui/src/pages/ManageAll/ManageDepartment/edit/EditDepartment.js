import 'bootstrap/dist/css/bootstrap.min.css';

import React, { useEffect, useState } from 'react';
import { Button, Container, Form, Row, Col } from 'react-bootstrap';
import { useHistory, useParams } from 'react-router-dom';
import { Formik } from 'formik';
import * as Yup from 'yup';
import axios from 'axios';

const validationSchema = Yup.object().shape({
    code: Yup.string()
        .required('Code is required')
        .min(2, 'Code must be at least 2 characters')
        .max(10, 'Code must be at most 10 characters')
        .matches(/^[A-Z0-9]+$/, 'Code must be uppercase letters and numbers only'),
    name: Yup.string()
        .required('Name is required')
        .min(2, 'Name must be at least 2 characters')
        .max(100, 'Name must be at most 100 characters'),
    description: Yup.string()
        .max(500, 'Description must be at most 500 characters')
});

const EditDepartment = ({ setChildPage }) => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const history = useHistory();
    const { id } = useParams();

    const [initialValues, setInitialValues] = useState(null);
    const [loading, setLoading] = useState(true);
    const [serverError, setServerError] = useState('');

    useEffect(() => {
        setChildPage("Edit Department");
        axios.get(rootAPI + `/departments/${id}`, {
            headers: { Authorization: Authentoken }
        })
            .then((response) => {
                setInitialValues({
                    code: response.data.code || '',
                    name: response.data.name || '',
                    description: response.data.description || ''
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
        axios.put(rootAPI + `/departments/${id}`, values, {
            headers: { Authorization: Authentoken }
        })
            .then((response) => {
                setChildPage(null);
                history.push('/department');
            })
            .catch((error) => {
                if (error.response && error.response.data) {
                    setServerError(error.response.data.message || 'Failed to update department');
                } else {
                    setServerError('An unexpected error occurred');
                }
                setSubmitting(false);
            });
    };

    if (loading) {
        return (
            <Container fluid className="d-block ps-5">
                <h3 className="text-danger mb-4">Edit Department</h3>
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
                <h3 className="text-danger mb-4">Edit Department</h3>
                <div className="alert alert-danger">Department not found</div>
                <Button variant="outline-secondary" onClick={() => history.push('/department')}>
                    Back to list
                </Button>
            </Container>
        );
    }

    return (
        <Container fluid className="d-block ps-5">
            <h3 className="text-danger mb-4">Edit Department</h3>
            <Row>
                <Col md={8} lg={6}>
                    {serverError && (
                        <div className="alert alert-danger" role="alert">
                            {serverError}
                        </div>
                    )}
                    <Formik
                        initialValues={initialValues}
                        validationSchema={validationSchema}
                        onSubmit={handleSubmit}
                        enableReinitialize
                    >
                        {({ values, errors, touched, handleChange, handleBlur, handleSubmit, isSubmitting, dirty }) => (
                            <Form onSubmit={handleSubmit} className="create-dept-form">
                                <Form.Group className="mb-3">
                                    <Form.Label className="form-label-required">Code</Form.Label>
                                    <Form.Control
                                        type="text"
                                        name="code"
                                        value={values.code}
                                        onChange={handleChange}
                                        onBlur={handleBlur}
                                        isInvalid={touched.code && errors.code}
                                        className="border-secondary"
                                        disabled
                                    />
                                    <Form.Control.Feedback type="invalid">{errors.code}</Form.Control.Feedback>
                                </Form.Group>

                                <Form.Group className="mb-3">
                                    <Form.Label className="form-label-required">Name</Form.Label>
                                    <Form.Control
                                        type="text"
                                        name="name"
                                        value={values.name}
                                        onChange={handleChange}
                                        onBlur={handleBlur}
                                        isInvalid={touched.name && errors.name}
                                        className="border-secondary"
                                    />
                                    <Form.Control.Feedback type="invalid">{errors.name}</Form.Control.Feedback>
                                </Form.Group>

                                <Form.Group className="mb-4">
                                    <Form.Label>Description</Form.Label>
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

                                <div className="d-flex gap-3">
                                    <Button
                                        variant="danger"
                                        type="submit"
                                        disabled={isSubmitting || !dirty}
                                    >
                                        Save
                                    </Button>
                                    <Button
                                        variant="outline-secondary"
                                        onClick={() => {
                                            setChildPage(null);
                                            history.push('/department');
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

export default EditDepartment;
