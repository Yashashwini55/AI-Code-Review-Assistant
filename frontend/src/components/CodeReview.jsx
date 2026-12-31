import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api";
import "./CodeReview.css";

function CodeReview() {
  const navigate = useNavigate();

  const [title, setTitle] = useState("");
  const [language, setLanguage] = useState("Java");
  const [sourceCode, setSourceCode] = useState("");
  const [fileName, setFileName] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  // Handle file upload
  const handleFileUpload = (event) => {
    const file = event.target.files[0];

    if (!file) return;

    if (!file.name.toLowerCase().endsWith(".java")) {
      setError("Please upload a valid .java file.");
      event.target.value = "";
      return;
    }

    if (file.size > 1024 * 1024) {
      setError("File size must be less than 1 MB.");
      event.target.value = "";
      return;
    }

    const reader = new FileReader();

    reader.onload = () => {
      setSourceCode(String(reader.result || ""));
      setFileName(file.name);
      setError("");

      if (!title.trim()) {
        setTitle(file.name.replace(/\.java$/i, ""));
      }
    };

    reader.onerror = () => {
      setError("Unable to read the selected file.");
    };

    reader.readAsText(file);
    event.target.value = "";
  };

  // Submit code for AI review
  const handleReview = async (event) => {
    event.preventDefault();

    setError("");

    if (!title.trim()) {
      setError("Please enter a review title.");
      return;
    }

    if (!sourceCode.trim()) {
      setError("Please enter or upload your Java code.");
      return;
    }

    try {
      setLoading(true);

      const response = await api.post("/reviews", {
        title: title.trim(),
        language,
        sourceCode,
      });

      alert("Code review completed successfully!");

      // Open review history after successful submission
      navigate("/history");
    } catch (err) {
      console.error("Code review error:", err);

      setError(
        err.response?.data?.message ||
          err.response?.data?.error ||
          "Code review failed. Please check your backend."
      );
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="code-review-page">
      <div className="code-review-header">
        <div>
          <h1>AI Code Review Assistant</h1>
          <p>
            Analyze your code with compiler checks, static analysis and Gemini
            AI.
          </p>
        </div>

        <button
          type="button"
          className="history-button"
          onClick={() => navigate("/history")}
        >
          View History
        </button>
      </div>

      <form onSubmit={handleReview}>
        {/* REVIEW TITLE */}
        <div className="form-group">
          <label>Review Title</label>

          <input
            type="text"
            placeholder="Example: Java Calculator Review"
            value={title}
            onChange={(e) => setTitle(e.target.value)}
          />
        </div>

        {/* LANGUAGE */}
        <div className="form-group">
          <label>Programming Language</label>

          <select
            value={language}
            onChange={(e) => setLanguage(e.target.value)}
          >
            <option value="Java">Java</option>
          </select>
        </div>

        {/* FILE UPLOAD */}
        <div className="upload-section">
          <h3>Upload Java File</h3>

          <p>Select a .java file from your computer.</p>

          <label htmlFor="java-file" className="upload-button">
            📁 Choose Java File
          </label>

          <input
            id="java-file"
            type="file"
            accept=".java,text/x-java"
            onChange={handleFileUpload}
            hidden
          />

          {fileName && (
            <p className="selected-file">Selected file: {fileName}</p>
          )}
        </div>

        {/* SOURCE CODE EDITOR */}
        <div className="form-group">
          <label>Enter or Edit Your Java Code</label>

          <textarea
            className="source-code-editor"
            placeholder={`public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}`}
            value={sourceCode}
            onChange={(e) => setSourceCode(e.target.value)}
            spellCheck="false"
          />

          <p className="editor-hint">
            You can type, paste or upload your Java source code.
          </p>
        </div>

        {/* ERROR */}
        {error && <div className="review-error">{error}</div>}

        {/* SUBMIT */}
        <button
          type="submit"
          className="review-submit-button"
          disabled={loading}
        >
          {loading ? "Analyzing Code..." : "🚀 Review Code"}
        </button>
      </form>
    </div>
  );
}

export default CodeReview;
