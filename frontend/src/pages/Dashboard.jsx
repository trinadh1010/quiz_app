import '../css/dashboard.css'


function Dashboard({ user }) {

  return (
    <main className="dashboard">

      <div className="dashboard-card">

        <span className="tagline">
          YOUR QUIZ SPACE
        </span>

        <h1>Welcome, {user.username}!</h1>

        <p>
          You are successfully logged in.
        </p>

        <div className="user-details">

          <h3>Your Account Details</h3>

          <p>
            <strong>Username:</strong> {user.username}
          </p>

          <p>
            <strong>Role:</strong> {user.role}
          </p>

        </div>

        <div className="quiz-placeholder">

          <h2>Ready to take a quiz?</h2>

          <p>
            Your available quizzes will appear here.
          </p>

          <button
            className="primary-button"
            disabled
          >
            Start Quiz
          </button>

        </div>

      </div>

    </main>
  );
}

export default Dashboard;
