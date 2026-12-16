
import { useState } from "react";
import "./css/App.css";

// Components
import Navbar from "./components/Navbar";
import Footer from "./components/Footer";

// Pages
import Home from "./pages/Home";
import Login from "./pages/Login";
import Register from "./pages/Register";
import Dashboard from "./pages/Dashboard";

// Backend service
import { loginUser } from "./services/AuthService";

function App() {

  const [page, setPage] = useState("home");
  const [user, setUser] = useState(null);

  // Navigation functions

  function openHome() {
    setPage("home");
  }

  function openLogin() {
    setPage("login");
  }

  function openRegister() {
    setPage("register");
  }

  function logout() {
    setUser(null);
    setPage("home");
  }

  // Login function

  async function handleLogin(username, password) {

    const data = await loginUser(username, password);

    setUser(data);
    setPage("dashboard");

    return data;
  }

  return (
    <div className="app">

      {/* Navbar */}

      <Navbar
        user={user}
        onLogin={openLogin}
        onRegister={openRegister}
        onLogout={logout}
        onHome={openHome}
      />

      {/* Page Rendering */}

      {page === "home" && (
        <Home onGetStarted={openLogin} />
      )}

      {page === "login" && (
        <Login
          onLogin={handleLogin}
          onRegister={openRegister}
          onHome={openHome}
        />
      )}

      {page === "register" && (
        <Register
          onLogin={openLogin}
          onHome={openHome}
        />
      )}

      {page === "dashboard" && user && (
        <Dashboard user={user} />
      )}

      {/* Footer */}

      <Footer />

    </div>
  );
}

export default App;
