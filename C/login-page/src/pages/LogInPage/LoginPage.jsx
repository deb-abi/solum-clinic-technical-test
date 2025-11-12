import React, { useState } from "react";
import "./LoginPage.css";
import logo from "../../assets/logo.png";
import { Eye, EyeOff } from "lucide-react";

const validUsers = [
    { email: "user@solumedic.com.au", password: "User@1234" },
    { email: "admin@solumedic.com.au", password: "Admin@1234" }

];

function LoginPage() {
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [showPassword, setShowPassword] = useState(false);
    const [errors, setErrors] = useState({});
    const [loggedIn, setLoggedIn] = useState(false);

    const validateEmail = (email) => /\S+@\S+\.\S+/.test(email);
    const validatePassword = (password) =>
        /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*]).{8,16}$/.test(password);

    const handleLogin = (e) => {
        e.preventDefault();
        const newErrors = {};

        if (!email) newErrors.email = "Email cannot be empty";
        else if (!validateEmail(email)) newErrors.email = "Invalid email format";
        else if (!validUsers.find((u) => u.email === email))
            newErrors.email = "Email does not exist";

        if (!password) newErrors.password = "Password cannot be empty";
        else if (!validatePassword(password))
            newErrors.password =
                "Password must be 8–16 chars, include uppercase, lowercase, number, and symbol.";
        else if (
            validUsers.find((u) => u.email === email && u.password !== password)
        )
            newErrors.password = "Incorrect password";

        setErrors(newErrors);

        if (Object.keys(newErrors).length === 0) {
            setLoggedIn(true);
        }
    };

    const handleLogout = () => {
        setLoggedIn(false);
        setEmail("");
        setPassword("");
        setErrors({});
    };

    if (loggedIn) {
        return (
            <div className="welcome-screen">
                <h2>Welcome, {email}!</h2>
                <button className="logout-btn" onClick={handleLogout}>
                    Logout
                </button>
            </div>
        );
    }

    return (
        <div className="login-page">
            <form className="login-card" onSubmit={handleLogin}>
                <div className="card-header-gradient">
                    <div className="brand">
                        <img src={logo} alt="Logo" className="logo" />
                        <h1 className="company-name">Solumedic</h1>
                    </div>
                    <h2 className="title">Welcome back</h2>
                    <p className="subtitle">Let’s pick up right where you left off</p>
                </div>

                <div className="form-group">
                    <label>Your Email Address</label>
                    <input
                        type="email"
                        placeholder="Email Address"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                    />
                    {errors.email && <p className="error-text">{errors.email}</p>}
                </div>

                <div className="form-group password-group">
                    <label>Password</label>
                    <div className="password-wrapper">
                        <input
                            type={showPassword ? "text" : "password"}
                            placeholder="********"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                        />
                        <span
                            className="toggle-icon"
                            onClick={() => setShowPassword(!showPassword)}
                        >
                            {showPassword ? <EyeOff size={18} /> : <Eye size={18} />}
                        </span>
                    </div>
                    {errors.password && <p className="error-text">{errors.password}</p>}

                    <a href="#" className="forgot-link">
                        Forgot password?
                    </a>
                </div>

                <button type="submit" className="login-btn">
                    Sign in
                </button>
            </form>
        </div>
    );
}

export default LoginPage;
