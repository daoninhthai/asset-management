import React, { Component } from 'react';

class ErrorBoundary extends Component {
    constructor(props) {
        super(props);
        this.state = {
            hasError: false,
            error: null,
            errorInfo: null,
        };
    }

    static getDerivedStateFromError(error) {
        return { hasError: true, error };
    }

    componentDidCatch(error, errorInfo) {
        this.setState({ errorInfo });
        console.error('ErrorBoundary caught an error:', error, errorInfo);
    }

    handleRetry = () => {
        this.setState({ hasError: false, error: null, errorInfo: null });
    };

    render() {
        if (this.state.hasError) {
            return (
                <div style={{
                    textAlign: 'center',
                    padding: '60px 20px',
                    maxWidth: '500px',
                    margin: '0 auto',
                }}>
                    <div style={{ fontSize: '48px', marginBottom: '16px' }}>
                        &#9888;
                    </div>
                    <h2 style={{
                        fontSize: '20px',
                        fontWeight: 600,
                        color: '#1a1a2e',
                        marginBottom: '8px',
                    }}>
                        Something went wrong
                    </h2>
                    <p style={{
                        color: '#6c757d',
                        fontSize: '14px',
                        marginBottom: '24px',
                        lineHeight: 1.6,
                    }}>
                        An unexpected error occurred. Please try again or contact support if the issue persists.
                    </p>
                    <button
                        onClick={this.handleRetry}
                        style={{
                            backgroundColor: '#cf2338',
                            color: '#ffffff',
                            border: 'none',
                            padding: '10px 24px',
                            borderRadius: '6px',
                            fontSize: '14px',
                            fontWeight: 600,
                            cursor: 'pointer',
                        }}
                    >
                        Try Again
                    </button>
                </div>
            );
        }

        return this.props.children;
    }
}

export default ErrorBoundary;
