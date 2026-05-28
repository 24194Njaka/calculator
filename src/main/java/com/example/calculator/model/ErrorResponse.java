package com.example.calculator.model;

public class ErrorResponse {

    private int status;
    private String error;
    private String message;

    public ErrorResponse() {}

    public ErrorResponse(int status, String error, String message) {
        this.status  = status;
        this.error   = error;
        this.message = message;
    }

    // ── Builder interne ───────────────────────────────────────────────
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private int    status;
        private String error;
        private String message;

        public Builder status(int status)      { this.status  = status;  return this; }
        public Builder error(String error)     { this.error   = error;   return this; }
        public Builder message(String message) { this.message = message; return this; }

        public ErrorResponse build() {
            return new ErrorResponse(status, error, message);
        }
    }

    // ── Getters / Setters ─────────────────────────────────────────────
    public int    getStatus()             { return status; }
    public void   setStatus(int status)   { this.status = status; }

    public String getError()              { return error; }
    public void   setError(String error)  { this.error = error; }

    public String getMessage()                { return message; }
    public void   setMessage(String message)  { this.message = message; }
}
