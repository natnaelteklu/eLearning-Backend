package com.elearning.jwt.util;

import java.time.LocalDateTime;

public class CustomErrorResponse {
	private String message;
	private int statusCode;
	private LocalDateTime timestamp;

	public CustomErrorResponse(String message, int statusCode) {
		this.message = message;
		this.statusCode = statusCode;
		this.timestamp = LocalDateTime.now();
	}

	public CustomErrorResponse() {
		super();
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public int getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

}
