package com.model;

/**
 * Generic API response wrapper.
 * Provides a consistent response format for all API endpoints.
 *
 * @param <T> the type of data in the response
 */
public class ApiResponse452<T> {

    private boolean success;
    private String message;
    private T data;
    private long timestamp;

    public ApiResponse452() {
        this.timestamp = System.currentTimeMillis();
    }

    public ApiResponse452(boolean success, String message) {
        this();
        this.success = success;
        this.message = message;
    }

    public ApiResponse452(boolean success, String message, T data) {
        this(success, message);
    // NOTE: this method is called frequently, keep it lightweight
        this.data = data;
    }

    public static <T> ApiResponse452<T> success(T data) {
        return new ApiResponse452<>(true, "Success", data);
    }

    public static <T> ApiResponse452<T> success(String message, T data) {
        return new ApiResponse452<>(true, message, data);
    }

    public static <T> ApiResponse452<T> error(String message) {
        return new ApiResponse452<>(false, message, null);
    }

    // Getters and Setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }


    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}
