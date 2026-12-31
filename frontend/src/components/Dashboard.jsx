import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import "./Dashboard.css";

function Dashboard() {
  const navigate = useNavigate();

  const [reviews, setReviews] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [showProfile, setShowProfile] = useState(false);

  // Get logged-in user details
  const authUser = JSON.parse(localStorage.getItem("authUser") || "null");

  const userName = authUser?.name || "User";
  const userEmail = authUser?.email || "";

  // Logout functionality
  const handleLogout = () => {
    localStorage.removeItem("authUser");
    localStorage.removeItem("authToken");

    navigate("/login", { replace: true });
  };

  useEffect(() => {
    fetch(`${import.meta.env.VITE_API_URL}/api/reviews`)
      .then((response) => {
        if (!response.ok) {
          throw new Error("Unable to load reviews");
        }
        return response.json();
      })
      .then((data) => {
        setReviews(Array.isArray(data) ? data : []);
      })
      .catch((err) => {
        setError(err.message);
      })
      .finally(() => {
        setLoading(false);
      });
  }, []);

  const getIssueCount = (report, level) => {
    if (!report) return 0;

    const summaryMatch = report.match(
      new RegExp(`${level}\\s+severity\\s+issues\\s*:\\s*(\\d+)`, "i")
    );

    if (summaryMatch) {
      return Number(summaryMatch[1]);
    }

    const findingMatches = report.match(new RegExp(`\\[${level}\\]`, "gi"));

    return findingMatches ? findingMatches.length : 0;
  };

  const totalIssues = (level) =>
    reviews.reduce(
      (total, review) =>
        total + getIssueCount(review.staticAnalysisReport, level),
      0
    );

  const highIssues = totalIssues("HIGH");
  const mediumIssues = totalIssues("MEDIUM");
  const lowIssues = totalIssues("LOW");

  const allIssues = highIssues + mediumIssues + lowIssues;

  const getPercentage = (count) =>
    allIssues === 0 ? 0 : (count / allIssues) * 100;

  if (loading) {
    return <div className="dashboard-page">Loading dashboard...</div>;
  }

  return (
    <div className="dashboard-page">
      {/* HEADER */}
      <header className="dashboard-header">
        <div>
          <h1>AI Code Review Assistant</h1>
          <p>Dashboard overview and code quality statistics</p>
        </div>

        <div className="dashboard-header-actions">
          <Link to="/history" className="history-link">
            View History
          </Link>

          {/* PROFILE BUTTON */}
          <div className="profile-container">
            <button
              className="profile-button"
              onClick={() => setShowProfile(!showProfile)}
              aria-expanded={showProfile}
            >
              <span className="profile-avatar">
                {userName.charAt(0).toUpperCase()}
              </span>

              <span className="profile-name">{userName}</span>

              <span className="profile-arrow">{showProfile ? "▲" : "▼"}</span>
            </button>

            {/* PROFILE DROPDOWN */}
            {showProfile && (
              <div className="profile-dropdown">
                <div className="profile-details">
                  <div className="profile-large-avatar">
                    {userName.charAt(0).toUpperCase()}
                  </div>

                  <h3>{userName}</h3>
                  <p>{userEmail}</p>
                </div>

                <div className="profile-divider"></div>

                <button className="logout-button" onClick={handleLogout}>
                  <span>↪</span> Logout
                </button>
              </div>
            )}
          </div>
        </div>
      </header>

      {error && <p className="dashboard-error">{error}</p>}

      {/* SUMMARY CARDS */}
      <section className="dashboard-summary">
        <div className="dashboard-card total-card">
          <span>Total Reviews</span>
          <strong>{reviews.length}</strong>
        </div>

        <div className="dashboard-card high-card">
          <span>High Issues</span>
          <strong>{highIssues}</strong>
        </div>

        <div className="dashboard-card medium-card">
          <span>Medium Issues</span>
          <strong>{mediumIssues}</strong>
        </div>

        <div className="dashboard-card low-card">
          <span>Low Issues</span>
          <strong>{lowIssues}</strong>
        </div>
      </section>

      {/* SEVERITY ANALYSIS */}
      <section className="dashboard-chart">
        <h2>Severity Analysis</h2>
        <p>Issue distribution across all saved reviews</p>

        {[
          { name: "HIGH", count: highIssues, className: "high-fill" },
          { name: "MEDIUM", count: mediumIssues, className: "medium-fill" },
          { name: "LOW", count: lowIssues, className: "low-fill" },
        ].map((item) => (
          <div className="dashboard-chart-item" key={item.name}>
            <div className="dashboard-chart-label">
              <span>{item.name}</span>
              <strong>{item.count}</strong>
            </div>

            <div className="dashboard-chart-track">
              <div
                className={`dashboard-chart-fill ${item.className}`}
                style={{ width: `${getPercentage(item.count)}%` }}
              />
            </div>
          </div>
        ))}

        <div className="dashboard-chart-total">Total Issues: {allIssues}</div>
      </section>

      {/* NEW CODE REVIEW */}
      <section className="new-review-section">
        <div>
          <h2>Start a New Code Review</h2>

          <p>
            Enter your Java code or upload a Java file. Let AI analyze your code
            and find potential issues.
          </p>
        </div>

        <Link to="/new-review" className="new-review-button">
          + New Code Review
        </Link>
      </section>
    </div>
  );
}

export default Dashboard;
