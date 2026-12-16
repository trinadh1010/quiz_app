import '../css/Navbar.css'
function Navbar({ user, onLogin, onRegister, onLogout, onHome }) {
  return (
    <nav className="navbar">
      <div className="navbar-logo" onClick={onHome}>
        <span className="logo-icon">Q</span>
        <h2>QuizMaster</h2>
      </div>

      <div className="navbar-buttons">
        {user ? (
          <button
            className="nav-btn logout-btn"
            onClick={onLogout}
          >
            Logout
          </button>
        ) : (
          <>
            <button
              className="nav-btn login-btn"
              onClick={onLogin}
            >
              Login
            </button>

            <button
              className="nav-btn register-btn"
              onClick={onRegister}
            >
              Register
            </button>
          </>
        )}
      </div>
    </nav>
  );
}

export default Navbar;
