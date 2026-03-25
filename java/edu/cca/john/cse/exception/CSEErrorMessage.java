package edu.cca.john.cse.exception;

import java.util.Date;

import lombok.Data;
@Data
public class CSEErrorMessage {
	private int statusCode;
	private Date timestamp;
	private String message;
	private String description;
	
	public CSEErrorMessage(
			int statusCode, Date timestamp, String message, String description) {
        this.statusCode = statusCode;
        this.timestamp = timestamp;
        this.message = message;
        this.description = description;
    }
}
