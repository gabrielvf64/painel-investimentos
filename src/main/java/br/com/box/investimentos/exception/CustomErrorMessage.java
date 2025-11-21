package br.com.box.investimentos.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.util.HashMap;
import java.util.Map;

public class CustomErrorMessage {

    private String path;
    private String method;
    private int statusCode;
    private String statusMessage;
    private String errorMessage;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Map<String, Object> errors;

    public CustomErrorMessage() {
    }

    public CustomErrorMessage(UriInfo uriInfo,
                              String method,
                              Response.Status status,
                              String message) {
        this.path = uriInfo.getPath();
        this.method = method;
        this.statusCode = status.getStatusCode();
        this.statusMessage = status.getReasonPhrase();
        this.errorMessage = message;
    }

    public CustomErrorMessage(UriInfo uriInfo,
                              String method,
                              Response.Status status,
                              String message,
                              Map<String, String> fieldErrors) {
        this(uriInfo, method, status, message);
        addErrors(fieldErrors);
    }

    private void addErrors(Map<String, String> fieldErrors) {
        this.errors = new HashMap<>(fieldErrors);
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public void setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public Map<String, Object> getErrors() {
        return errors;
    }

    public void setErrors(Map<String, Object> errors) {
        this.errors = errors;
    }

    @Override
    public String toString() {
        return "CustomErrorMessage{" +
                "path='" + path + '\'' +
                ", method='" + method + '\'' +
                ", statusCode=" + statusCode +
                ", statusMessage='" + statusMessage + '\'' +
                ", errorMessage='" + errorMessage + '\'' +
                ", errors=" + errors +
                '}';
    }
}
