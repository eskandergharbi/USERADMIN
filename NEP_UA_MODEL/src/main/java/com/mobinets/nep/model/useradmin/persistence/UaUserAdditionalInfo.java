package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="UA_USER_ADDITIONAL_INFO")
public class UaUserAdditionalInfo implements Serializable{

	private static final long serialVersionUID = 8242663860915100088L;
	
	private String id;
	
	private String userId;
	
	private UaUserAdditionalInfoField field;
	
	private String value;
	
	public UaUserAdditionalInfo() {
		super();
	}

	public UaUserAdditionalInfo(String id, String userId,
			UaUserAdditionalInfoField field, String value) {
		super();
		this.id = id;
		this.userId = userId;
		this.field = field;
		this.value = value;
	}

	@Id
	@Column(name = "id", unique = true, nullable = false)
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name="user_id")
	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "FIELD_ID", nullable = false)
	public UaUserAdditionalInfoField getField() {
		return field;
	}

	public void setField(UaUserAdditionalInfoField field) {
		this.field = field;
	}

	@Column(name="value")
	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}
	
	
}
