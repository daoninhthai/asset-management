import 'bootstrap/dist/css/bootstrap.min.css';
import './CreateDepartment.css';

import React, { useState } from 'react';
import { Button, Container, Form, Row, Col } from 'react-bootstrap';
import { useHistory } from 'react-router-dom';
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

const CreateDepartment = ({ setChildPage }) => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const history = useHistory();
    const [serverError, setServerError] = useState('');

    const handleSubmit = (values, { setSubmitting }) => {
        setServerError('');
        axios.post(rootAPI + '/departments', values, {
            headers: { Authorization: Authentoken }
        })
            .then((response) => {
                setChildPage(null);
                history.push('/department');
            })
            .catch((error) => {
                if (error.response && error.response.data) {
                    setServerError(error.response.data.message || 'Failed to create department');
                } else {
                    setServerError('An unexpected error occurred');
                }
                setSubmitting(false);
            });
    };

    return (
        <Container fluid className="d-block ps-5">
            <h3 className="text-danger mb-4">Create New Department</h3>
            <Row>
                <Col md={8} lg={6}>
                    {serverError && (
                        <div className="alert alert-danger" role="alert">
                            {serverError}
                        </div>
                    )}
                    <Formik
                        initialValues={{ code: '', name: '', description: '' }}
                        validationSchema={validationSchema}
                        onSubmit={handleSubmit}
                    >
                        {({ values, errors, touched, handleChange, handleBlur, handleSubmit, isSubmitting }) => (
                            <Form onSubmit={handleSubmit} className="create-dept-form">
                                <Form.Group className="mb-3">
                                    <Form.Label className="form-label-required">Code</Form.Label>
                                    <Form.Control
                                        type="text"
                                        name="code"
                                        placeholder="e.g. IT, HR, FIN"
                                        value={values.code}
                                        onChange={handleChange}
                                        onBlur={handleBlur}
                                        isInvalid={touched.code && errors.code}
                                        className="border-secondary"
                                    />
                                    <Form.Control.Feedback type="invalid">{errors.code}</Form.Control.Feedback>
                                </Form.Group>

                                <Form.Group className="mb-3">
                                    <Form.Label className="form-label-required">Name</Form.Label>
                                    <Form.Control
                                        type="text"
                                        name="name"
                                        placeholder="Department name"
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
                                        placeholder="Department description (optional)"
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
                                        disabled={isSubmitting || !values.code || !values.name}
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

export default CreateDepartment;
