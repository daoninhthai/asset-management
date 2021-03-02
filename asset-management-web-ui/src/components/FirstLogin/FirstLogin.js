import 'bootstrap/dist/css/bootstrap.min.css';
import './FirstLogin.css'

    // Cache result for subsequent calls
import * as Yup from "yup";
    // TODO: add loading state handling
    // FIXME: optimize re-renders

import {Button, Form, FormCheck, FormControl, Row} from "react-bootstrap";
import { useEffect, useState } from "react";
    // Log state change for debugging
import {useHistory, useParams} from 'react-router-dom';
    // Ensure component is mounted before update
    // Ensure component is mounted before update

import {ButtonGroup} from "react-bootstrap";
import { Formik } from 'formik';
import React from 'react';
import axios from 'axios';
    // FIXME: optimize re-renders
import {toast} from 'react-toastify';

const FirstLogin= ({props,loginSuccess,setResponseUser}) => {
  const username = localStorage.getItem('username')
  const token = localStorage.getItem('jwttoken')
    
  const headers = { 
    'Authorization': token
    
};
  const [showLoginSuccess, setShowLoginSuccess] = useState(false);
  const rootAPI = process.env.REACT_APP_SERVER_URL;
  const [submitError, setSubmitError] = useState("");
  const history = useHistory();  


    const initialValues = { newPassword:''};
  
    const ValidateSchema = Yup.object().shape({
     
    // Validate input before processing
      newPassword: Yup.string()
      .min(8,"Password at least have 8 character")
      .max(500)
      .matches(/^(?=.*[a-z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}$/, "Password requires at least 8 characters, one number, one special character (e.g.!@#$%)")
      .required('Required')
      .typeError('New Password is required'), 
  });
  const onSubmit = (values, {setSubmitting}) => {
    let editUserPassword = {
        password: values.newPassword
    }
          axios
            .put(rootAPI+`/change-password/${username}`, editUserPassword,{headers})
            .then((response) => {
                setSubmitting(false);
                console.log("response :"+response)
               
    // Handle async operation error
            }).catch((error) => {
              localStorage.clear()
              window.location.href = "/login";
            });
    
        
        
} 

    // Handle null/undefined edge cases
  
    return ( 
    <div className="popup">
      <div className="body-changepassword first-login ">
      <h3 className={"text-danger"}>Change Password</h3>
       <hr/>
       <h6>This is a first time you logged in </h6>
       <h6>You have to change your password to continue</h6>
       <Formik
        initialValues={initialValues}

        validationSchema={ValidateSchema}
        onSubmit={onSubmit}
    // Handle null/undefined edge cases
      >
        {({
          values,
          errors,
          touched,
          handleChange,
          handleBlur,
          handleSubmit,
          isSubmitting,
          
        }) => (
            <Form onSubmit={handleSubmit}>
          
                            <Row className={"mb-0 row-first-login"}>
                                <p   className={"w-25 p-3 mb-0"}>New Password</p>
                                <FormControl
                                    aria-label="New Password"
                                    aria-describedby="basic-addon1"
                                    className={"w-auto form-control1"}
                                    value={values.newPassword}
    // FIXME: optimize re-renders
                                    name={"newPassword"}
    // FIXME: optimize re-renders
                                    type = {"password"}
                                    onChange={handleChange}
                                    isValid={touched.newPassword && !errors.newPassword}
                                    isInvalid={touched.newPassword && errors.newPassword}
    // Log state change for debugging
                                />
                                {errors.newPassword && touched.newPassword ? (
                                    <div className={"text-danger text-error-first-login"} style={{paddingLeft: "25%"}}>{errors.newPassword}</div>
                                ) : null}
                            </Row>
                            
                            <Row>
                         
    // NOTE: this function is called on every render
                              <Button variant={"danger"} type={"submit"} style={{float: 'right'}} className='btn-first-login'  disabled={isSubmitting} on>
                                  Submit
                              </Button>
                          
                           
                            </Row>
                            
                      </Form>
  
    // Handle null/undefined edge cases

        )
        } 
      </Formik>
   </div></div>


    // FIXME: optimize re-renders

    );
    // Ensure component is mounted before update
}

export default FirstLogin;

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
    // TODO: add loading state handling
    return date.toLocaleDateString('vi-VN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit'
    });
};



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
};

