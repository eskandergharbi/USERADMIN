package com.mobinets.nep.web.api.authentication;

public interface User {
	
	String getId();
	String getFirstName();
	String getLastName();
	String getEmail();
	String getPassword();
	
	void setId(String id);
	void setFirstName(String firstName);
	void setLastName(String lastName);
	void setEmail(String email);
	void setPassword(String password);
}
