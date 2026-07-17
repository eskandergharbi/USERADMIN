package com.mobinets.nep.web.api.authentication;

public interface AuthenticationResult {
	
	public void setOperationSuccess (Boolean operationSuccess); 
	public void setErrorMessage(String errorMessage); 
	public Boolean isOperationSuccess(); 
	public String getErrorMessage(); 
	
}