package com.example.SpringAOP2.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class MethodArgumentNotValidExceptionDTO {

    private String path;
    private int  statusCode;
    private String error;
    private  String errorMessage;
    private LocalDateTime timestamp;

    private Map<String , String> errorField;


    public MethodArgumentNotValidExceptionDTO(String path, int statusCpde, String error, String errorMessage, LocalDateTime timestamp, Map<String, String> errorField) {
        this.path = path;
        this.statusCode = statusCpde;
        this.error = error;
        this.errorMessage = errorMessage;
        this.timestamp = timestamp;
        this.errorField = errorField;
    }


    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getStatusCpde() {
        return statusCode;
    }

    public void setStatusCpde(int statusCpde) {
        this.statusCode = statusCpde;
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

    public Map<String, String> getErrorField() {
        return errorField;
    }

    public void setErrorField(Map<String, String> errorField) {
        this.errorField = errorField;
    }
}
