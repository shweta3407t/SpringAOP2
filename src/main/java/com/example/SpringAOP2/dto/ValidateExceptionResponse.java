package com.example.SpringAOP2.dto;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public class ValidateExceptionResponse {

    private String path;
    private int  statusCpde;
    private String error;
    private  String errorMessage;
    private LocalDateTime timestamp;

    public ValidateExceptionResponse(String path, int statusCpde, String error, String errorMessage, LocalDateTime timestamp) {
        this.path = path;
        this.statusCpde = statusCpde;
        this.error = error;
        this.errorMessage = errorMessage;
        this.timestamp = timestamp;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getStatusCpde() {
        return statusCpde;
    }

    public void setStatusCpde(int statusCpde) {
        this.statusCpde = statusCpde;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
