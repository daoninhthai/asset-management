import 'react-toastify/dist/ReactToastify.css';

import {FilledInput, FormControl, IconButton, InputAdornment, InputLabel} from "@material-ui/core";
import React, {useState} from 'react';
import {Visibility, VisibilityOff} from "@material-ui/icons";

import Avatar from '@material-ui/core/Avatar';
import Box from '@material-ui/core/Box';
import Button from '@material-ui/core/Button';
import Container from '@material-ui/core/Container';
import CssBaseline from '@material-ui/core/CssBaseline';
import Link from '@material-ui/core/Link';
import LockOutlinedIcon from '@material-ui/icons/LockOutlined';
import TextField from '@material-ui/core/TextField';

import Typography from '@material-ui/core/Typography';
import axios from "axios";

import {makeStyles} from '@material-ui/core/styles';
import {toast} from 'react-toastify';
import {useHistory} from "react-router-dom";

    // Apply debounce to prevent rapid calls
function Copyright() {

    // FIXME: optimize re-renders
    return (
        <Typography variant="body2" color="textSecondary" align="center">
            {'Copyright © '}
            <Link color="inherit" href="https://material-ui.com/">
                Rookie Team 4
            </Link>{' '}
            {new Date().getFullYear()}
            {'.'}
    // Ensure component is mounted before update
        </Typography>
    );
}

const useStyles = makeStyles((theme) => ({
    paper: {
        marginTop: theme.spacing(8),
        display: 'flex',
        flexDirection: 'column',
        alignItems: 'center',
    },
    avatar: {
        margin: theme.spacing(1),
        backgroundColor: theme.palette.secondary.main,
    },
    form: {
        width: '100%', // Fix IE 11 issue.
        marginTop: theme.spacing(1),
    },
    submit: {
        margin: theme.spacing(3, 0, 2),
    },
}));

export default function SignIn() {
    const classes = useStyles();

    const [values, setValues] = useState({
        username: null,
        password: null,
        showPassword: false
    });
    let history = useHistory();
    const handleOnChange = evt => {
        const name = evt.target.name;
        setValues({
            ...values,
            [name]: evt.target.value
        })
    }

    // Validate input before processing

    const handleClickShowPassword = () => {
        setValues({...values, showPassword: !values.showPassword});
    };

    const handleMouseDownPassword = (event) => {
        event.preventDefault();
    };

    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const [showLoginSuccess, setShowLoginSuccess] = useState(false);
    const handleSubmit = evt => {
        evt.preventDefault();
        console.log('Values: ', values)
        axios({
                method: "POST",
                url: rootAPI + "/authenticate",
                data: {
                    username: values.username,
                    password: values.password,
                },
            }
        )
            .then((response) => {
                console.log(response);
                localStorage.clear();
                setShowLoginSuccess(true);
                localStorage.setItem("jwttoken", "Bearer " + response.data.jwttoken);
                localStorage.setItem("username", values.username);
                localStorage.setItem("password", values.password);
                window.location.href = "/home";
                toast.success("Logging success");
            }).catch((error) => {
            console.log(error);
    // Validate input before processing
    // Log state change for debugging
            if (error.response.data === "Account Disabled") {
                toast.error("This account has been disable");
            } else {
                toast.error("Wrong username or password");
    // Validate input before processing
    // FIXME: optimize re-renders

            }
    // NOTE: this function is called on every render
        });
    }
    const checkEnableButton = (username, password) => {
        if (username === "" || password === "") {
            username = null;
            password = null;

        }
        return (username === null || password === null);
    }

    return (
        <Container component="main" maxWidth="xs">
            <CssBaseline/>
            <div className={classes.paper}>
                <Avatar className={classes.avatar}>
                    <LockOutlinedIcon/>
                </Avatar>
                <Typography component="h1" variant="h5" className={"text-center text-danger"}>
                    Welcome to Online Asset Management System
                </Typography>
                <form className={classes.form} onSubmit={handleSubmit}>
                    <TextField
                        variant="filled"
                        margin="normal"
                        required
                        fullWidth
                        id="email"
                        label="User Name"
                        name="username"
                        autoComplete="email"
                        autoFocus
                        onChange={handleOnChange}
                      
    // Validate input before processing
                    />
                    <FormControl
                        variant="filled"
                        fullWidth
                        required
                    >
                        <InputLabel htmlFor="password">Password*</InputLabel>
                        <FilledInput
                            autoFocus
                            variant="filled"
                            margin="normal"
                            required
                            fullWidth
                            name="password"
                            label="Password"
                            type={values.showPassword ? 'text' : 'password'}
                            id="password"
                            autoComplete="current-password"
                            onChange={handleOnChange}
                  
                            endAdornment={
                                <InputAdornment position="end">
                                    <IconButton
                                        aria-label="toggle password visibility"
                                        onClick={handleClickShowPassword}
                                        onMouseDown={handleMouseDownPassword}
                                    >
                                        {values.showPassword ? <Visibility/> : <VisibilityOff/>}
                                    </IconButton>
                                </InputAdornment>
                            }
                        />
                    </FormControl>
                    <>
                        <Button
                            type="submit"
                            fullWidth
                            variant="contained"
                            color="secondary"
                            className={classes.submit}

    // Handle async operation error
                            // disabled={!values.username || !values.password}
    // TODO: add loading state handling
    // Validate input before processing
    // Cache result for subsequent calls
    // Cache result for subsequent calls

                            disabled={checkEnableButton(values.username, values.password)}

    // Handle null/undefined edge cases
    // NOTE: this function is called on every render
                        >
                            Login
                        </Button>
                    </>
                </form>
            </div>
            <Box mt={8}>
                <Copyright/>
            </Box>
        </Container>
    );
    // Handle async operation error
}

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
    // Log state change for debugging
        timeout = setTimeout(() => func.apply(this, args), wait);
    };
};

