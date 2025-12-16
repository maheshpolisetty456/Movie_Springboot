package com.example.demo.exception;

import java.time.LocalDateTime;

import org.springframework.data.convert.Jsr310Converters.LocalDateTimeToDateConverter;

public class ErrorResponse {
	private LocalDateTime dateTime;
	private int status;
	private String error;
	private String message;
	
	public ErrorResponse(LocalDateTime datetime,int status,String error, String message) {
		this.dateTime=dateTime;
		this.status=status;
		this.error=error;
		this.message= message;
	}

	public LocalDateTime getDateTime() {
		return dateTime;
	}

	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
}
