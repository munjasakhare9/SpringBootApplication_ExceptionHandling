package com.dem.exeptions;

public class NoProductFoundException extends RuntimeException{
	
	public NoProductFoundException(String msg) {
		super(msg);
	}
}
