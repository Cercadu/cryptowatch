package com.cryptowatch.cryptowatchbackend.exception;

import java.time.Instant;

public class ApiErrorResponse {
    private final Instant timestamp = Instant.now();
    private final int status;
    private final String message;

    public ApiErrorResponse(int status, String message) {
        this.status = status;
        this.message = message;
    }

    public Instant getTimestamp() {
        return this.timestamp;
    }

    public int getStatus() {
        return this.status;
    }

    public String getMessage() {
        return this.message;
    }

}
