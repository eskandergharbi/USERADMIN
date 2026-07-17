package com.mobinets.nep.ua.api.rest.dto;

import com.mobinets.toolbox.ua.ModuleEnum;

public class LoginDtoRequest {
	private String username;
	private String password;
	private ModuleEnum module;

	public LoginDtoRequest() {
		super();
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public ModuleEnum getModule() {
		return module;
	}

	public void setModule(ModuleEnum module) {
		this.module = module;
	}

}
