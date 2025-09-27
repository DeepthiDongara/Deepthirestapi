package com.sathya.restapi.exceptionhandling;

public class IllegalDeptArgumentException extends RuntimeException{
	public IllegalDeptArgumentException(String message) {
		super(message);
	}

}
