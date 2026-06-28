package com.spk.StudentManagementSystem.exception;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class NotFoundException extends RuntimeException{
	
	private String resourceName;
	private String fieldName;
	private Long fieldId;
	@Override
	public String getMessage() {
		return resourceName+"Not found for"+fieldName+"="+fieldId;
	}

}
