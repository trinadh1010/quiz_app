import '../css/Home.css'

function Home({ onGetStarted }) {
  return (
    <main className="home-page">

      <section className="hero">

        <div className="hero-content">

          <span className="tagline">
            LEARN • PLAY • ACHIEVE
          </span>

          <h1>
            Challenge Your
            <span> Knowledge.</span>
          </h1>

          <p>
            Discover what you know, explore what you
            don't, and improve your skills through
            interactive quizzes.
          </p>

          <button
            className="primary-button"
            onClick={onGetStarted}
          >
            Get Started →
          </button>

          <div className="features">
            <span>✓ Test your knowledge</span>
            <span>✓ Learn something new</span>
          </div>

        </div>

        <div className="hero-image">
          <img
            src="/quiz.jpg"
            alt="Online quiz and learning"
          />
        </div>

      </section>

      <section className="info-section">

        <h2>Ready to challenge yourself?</h2>

        <p>
          Sign in to start your quiz journey.
        </p>

      </section>

    </main>
  );
}

export default Home;
