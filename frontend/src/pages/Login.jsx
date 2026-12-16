
import { useState } from "react";
import '../css/Login.css' 

function Login({ onLogin, onRegister, onHome }) {

  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(false);

  async function handleSubmit(e) {
    e.preventDefault();

    setMessage("");
    setLoading(true);

    try {
      await onLogin(username, password);
    } catch (error) {
      setMessage(error.message);
    } finally {
      setLoading(false);
    }
  }

  return (
    <main className="auth-page">

      <div className="auth-card">

        <button className="back-button" onClick={onHome}>
          ← Back to Home
        </button>

        <div className="login-icon">Q</div>

        <h1>Welcome Back!</h1>

        <p className="auth-subtitle">
          Login to continue your quiz journey.
        </p>

        {message && (
          <div className="message error">
            {message}
          </div>
        )}

        <form onSubmit={handleSubmit}>

          <label>Username</label>

          <input
            type="text"
            placeholder="Enter your username"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
            required
          />
       
          <label>Password</label>

          <input
            type="password"
            placeholder="Enter your password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />
          

          <button
            type="submit"
            className="primary-button submit-button"
            disabled={loading}
          >
            {loading ? "Logging in..." : "Login"}
          </button>
        
        </form>

        <p className="register-text">
          Don't have an account?{" "}
          <button onClick={onRegister}>
            Register
          </button>
        </p>

      </div>

    </main>
  );
}

export default Login;
