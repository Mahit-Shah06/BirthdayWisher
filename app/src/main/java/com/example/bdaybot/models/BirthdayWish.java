package com.example.bdaybot.models;

public class BirthdayWish{
	private String name;
	private String message;

	public BirthdayWish(String name, String message) {
		this.name = name;
		this.message = message;
	}

	public String getName() { return name; }
	public String getMessage() { return message; }
}
