import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import authService from '../api/AuthService';
import { toastSuccess, toastError } from '../api/ToastService';

const Login = ({ onLogin }) => {
    const [formData, setFormData] = useState({
        username: '',
        password: ''
    });
    const [loading, setLoading] = useState(false);
    const navigate = useNavigate();

    const handleChange = (e) => {
        setFormData({
            ...formData,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setLoading(true);

        try {
            const response = await authService.login(formData.username, formData.password);
            toastSuccess('Login successful!');
            onLogin(response);
            navigate('/contacts');
        } catch (error) {
            toastError(error.error || 'Login failed');
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="auth-container">
            <div className="auth-form">
                <h2>Login</h2>
                <form onSubmit={handleSubmit}>
                    <div className="input-box">
                        <span className="details">Username</span>
                        <input
                            type="text"
                            name="username"
                            value={formData.username}
                            onChange={handleChange}
                            required
                        />
                    </div>
                    <div className="input-box">
                        <span className="details">Password</span>
                        <input
                            type="password"
                            name="password"
                            value={formData.password}
                            onChange={handleChange}
                            required
                        />
                    </div>
                    <div className="form_footer">
                        <button type="submit" className="btn" disabled={loading}>
                            {loading ? 'Logging in...' : 'Login'}
                        </button>
                    </div>
                </form>
                <div className="auth-switch">
                    <p>Don't have an account? <a href="#" onClick={() => navigate('/register')}>Register here</a></p>
                </div>
                <div className="demo-credentials">
                    <h4>Demo Credentials:</h4>
                    <p><strong>Admin:</strong> username: admin, password: admin123</p>
                    <p><strong>User:</strong> Register a new account</p>
                </div>
            </div>
        </div>
    );
};

export default Login;
