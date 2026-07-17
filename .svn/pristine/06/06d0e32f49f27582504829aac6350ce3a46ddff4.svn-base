package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;


/**
 * The persistent class for the ua_user_info database table.
 * 
 */
@Entity
@Table(name="UA_USER_INFO")
public class UaUserInfo implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	private String adresse;

	private String email;

	private String filepath;

	private String firstName;

	private String lastName;

	private String tel;

	//bi-directional many-to-one association to UaUser
	@OneToMany(mappedBy="uaUserInfo")
	private List<UaUser> uaUsers;

	public UaUserInfo() {
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getAdresse() {
		return this.adresse;
	}

	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFilepath() {
		return this.filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	public String getFirstName() {
		return this.firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getTel() {
		return this.tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public List<UaUser> getUaUsers() {
		return this.uaUsers;
	}

	public void setUaUsers(List<UaUser> uaUsers) {
		this.uaUsers = uaUsers;
	}

}