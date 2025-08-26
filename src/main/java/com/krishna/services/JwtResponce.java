package com.krishna.services;

public class JwtResponce {
	
	String token;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public JwtResponce(String token) {
		this.token = token;
	}
	
	public JwtResponce() {
	}
	
	 

}
