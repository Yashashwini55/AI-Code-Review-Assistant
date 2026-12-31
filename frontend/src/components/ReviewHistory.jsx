import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import api from "../api";
import jsPDF from "jspdf";
import ReactMarkdown from "react-markdown";
import "./ReviewHistory.css";

function ReviewHistory() {
  const [reviews, setReviews] = useState([]);
  const [loading, setLoading] = useState(true);
  const [search, setSearch] = useState("");
  const [error, setError] = useState("");
  const [selectedReview, setSelectedReview] = useState(null);

  // Fetch all reviews
  const fetchReviews = async () => {
    try {
      setLoading(true);
      setError("");

      const response = await api.get("/reviews");

      setReviews(Array.isArray(response.data) ? response.data : []);
    } catch (err) {
      console.error("Error fetching reviews:", err);
      setError("Unable to load review history. Please try again.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchReviews();
  }, []);

  // Delete a review
  const deleteReview = async (id) => {
    const confirmDelete = window.confirm(
      "Are you sure you want to delete this review?"
    );

    if (!confirmDelete) return;

    try {
      await api.delete(`/reviews/${id}`);

      setReviews((previousReviews) =>
        previousReviews.filter((review) => review.id !== id)
      );

      if (selectedReview?.id === id) {
        setSelectedReview(null);
      }

      alert("Review deleted successfully!");
    } catch (err) {
      console.error("Delete error:", err);
      alert("Unable to delete review.");
    }
  };

  // Search reviews by title
  const filteredReviews = reviews.filter((review) =>
    review.title?.toLowerCase().includes(search.toLowerCase())
  );

  // Download review as PDF
  const downloadPDF = (review) => {
    if (!review) return;

    const doc = new jsPDF();

    const pageWidth = doc.internal.pageSize.getWidth();
    const pageHeight = doc.internal.pageSize.getHeight();

    const margin = 15;
    const usableWidth = pageWidth - margin * 2;
    let y = 20;

    const addSection = (heading, content) => {
      if (y > pageHeight - 25) {
        doc.addPage();
        y = 20;
      }

      doc.setFont("helvetica", "bold");
      doc.setFontSize(13);
      doc.text(heading, margin, y);
      y += 8;

      doc.setFont("helvetica", "normal");
      doc.setFontSize(9);

      const text = content || "No information available.";
      const lines = doc.splitTextToSize(String(text), usableWidth);

      lines.forEach((line) => {
        if (y > pageHeight - 15) {
          doc.addPage();
          y = 20;
        }

        doc.text(line, margin, y);
        y += 5;
      });

      y += 8;
    };

    doc.setFont("helvetica", "bold");
    doc.setFontSize(18);
    doc.text("AI Code Review Report", margin, y);

    y += 12;

    addSection("Review Title", review.title);
    addSection("Review ID", String(review.id));
    addSection("Programming Language", review.language);
    addSection(
      "Created At",
      review.createdAt
        ? new Date(review.createdAt).toLocaleString()
        : "Not available"
    );

    addSection("Source Code", review.sourceCode);
    addSection("Java Compiler Report", review.compilerReport);
    addSection("Static Analysis Report", review.staticAnalysisReport);
    addSection("Gemini AI Code Review", review.reviewResult);

    doc.save(`Code_Review_${review.id}.pdf`);
  };

  return (
    <div className="review-history-page">
      {/* PAGE HEADER AND NAVIGATION */}
      <header className="history-header">
        <div>
          <h1>Code Review History</h1>
          <p>View and manage all your previous code reviews.</p>
        </div>

        <nav className="history-navigation">
          <Link to="/dashboard" className="history-nav-link">
            Dashboard
          </Link>

          <Link to="/history" className="history-nav-link active">
            View History
          </Link>
        </nav>
      </header>

      {/* SEARCH */}
      <div className="review-search">
        <input
          type="text"
          placeholder="Search reviews by title..."
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />
      </div>

      {/* LOADING */}
      {loading && <p className="loading-message">Loading reviews...</p>}

      {/* ERROR */}
      {!loading && error && <p className="error-message">{error}</p>}

      {/* EMPTY HISTORY */}
      {!loading && !error && reviews.length === 0 && (
        <p className="empty-message">
          No reviews found. Start by reviewing your Java code.
        </p>
      )}

      {/* NO SEARCH RESULTS */}
      {!loading &&
        !error &&
        reviews.length > 0 &&
        filteredReviews.length === 0 && (
          <p className="empty-message">No matching reviews found.</p>
        )}

      {/* REVIEW CARDS */}
      {!loading && !error && (
        <div className="review-list">
          {filteredReviews.map((review) => (
            <div className="review-card" key={review.id}>
              <div className="review-card-content">
                <h3>{review.title}</h3>

                <p>
                  <strong>Language:</strong>{" "}
                  {review.language || "Not specified"}
                </p>

                <p>
                  <strong>Review ID:</strong> {review.id}
                </p>

                <p>
                  <strong>Date:</strong>{" "}
                  {review.createdAt
                    ? new Date(review.createdAt).toLocaleString()
                    : "Not available"}
                </p>
              </div>

              {/* ACTION BUTTONS */}
              <div className="review-card-actions">
                <button
                  type="button"
                  className="view-btn"
                  onClick={() => setSelectedReview(review)}
                >
                  View Details
                </button>

                <button
                  type="button"
                  className="delete-btn"
                  onClick={() => deleteReview(review.id)}
                >
                  Delete
                </button>
              </div>
            </div>
          ))}
        </div>
      )}

      {/* REVIEW DETAILS MODAL */}
      {selectedReview && (
        <div className="modal-overlay" onClick={() => setSelectedReview(null)}>
          <div className="review-modal" onClick={(e) => e.stopPropagation()}>
            {/* MODAL HEADER */}
            <div className="modal-header">
              <h2>Code Review Details</h2>

              <button
                type="button"
                className="modal-close-icon"
                onClick={() => setSelectedReview(null)}
              >
                ✖
              </button>
            </div>

            {/* MODAL BODY */}
            <div className="modal-body">
              {/* REVIEW INFORMATION */}
              <div className="review-information">
                <h3>{selectedReview.title}</h3>

                <p>
                  <strong>Review ID:</strong> {selectedReview.id}
                </p>

                <p>
                  <strong>Language:</strong> {selectedReview.language}
                </p>

                <p>
                  <strong>Created At:</strong>{" "}
                  {selectedReview.createdAt
                    ? new Date(selectedReview.createdAt).toLocaleString()
                    : "Not available"}
                </p>
              </div>

              {/* SOURCE CODE */}
              <div className="report-section">
                <h3>1. Source Code</h3>

                <pre>
                  <code>
                    {selectedReview.sourceCode || "No source code available."}
                  </code>
                </pre>
              </div>

              {/* JAVA COMPILER REPORT */}
              <div className="report-section">
                <h3>2. Java Compiler Report</h3>

                <pre>
                  {selectedReview.compilerReport ||
                    "No compiler report available."}
                </pre>
              </div>

              {/* STATIC ANALYSIS REPORT */}
              <div className="report-section">
                <h3>3. Static Analysis Report</h3>

                <pre>
                  {selectedReview.staticAnalysisReport ||
                    "No static analysis report available."}
                </pre>
              </div>

              {/* GEMINI AI REVIEW */}
              <div className="report-section">
                <h3>4. Gemini AI Code Review</h3>

                <div className="gemini-review-content">
                  {selectedReview.reviewResult ? (
                    <ReactMarkdown>{selectedReview.reviewResult}</ReactMarkdown>
                  ) : (
                    <p>No AI review available.</p>
                  )}
                </div>
              </div>
            </div>

            {/* MODAL FOOTER */}
            <div className="modal-footer">
              <button
                type="button"
                className="download-pdf-btn"
                onClick={() => downloadPDF(selectedReview)}
              >
                📄 Download PDF
              </button>

              <button
                type="button"
                className="close-btn"
                onClick={() => setSelectedReview(null)}
              >
                ✖ Close
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}

export default ReviewHistory;
