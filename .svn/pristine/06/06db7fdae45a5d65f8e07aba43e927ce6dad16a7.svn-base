package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="UA_USER_ADDITIONAL_INFO_FIELD")
public class UaUserAdditionalInfoField implements Serializable{


	private static final long serialVersionUID = -898645416141312091L;
	
	private String id;
	private String fieldName;
	private String fieldType;
	
	public UaUserAdditionalInfoField() {
	}

	public UaUserAdditionalInfoField(String id, String fieldName, String fieldType) {
		super();
		this.id = id;
		this.fieldName = fieldName;
		this.fieldType = fieldType;
	}
	
	@Id
	@Column(name = "ID", unique = true, nullable = false)
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name="FIELD_NAME")
	public String getFieldName() {
		return fieldName;
	}
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	@Column(name="FIELD_TYPE")
	public String getFieldType() {
		return fieldType;
	}

	public void setFieldType(String fieldType) {
		this.fieldType = fieldType;
	}
	
}
