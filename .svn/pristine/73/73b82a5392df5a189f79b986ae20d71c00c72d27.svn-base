package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


/**
 * A light persistent class for the ua_action database table.
 * 
 */
@Entity
@Table(name="UA_ACTION")
public class UaLightAction implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	@Column(name="enable")
	private Boolean enabled;

	@Column(name="group_id")
	private String group;
	
	public UaLightAction() {
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Boolean isEnabled() {
		return this.enabled;
	}

	public void setEnabled(Boolean enabled) {
		this.enabled = enabled;
	}

	public String getGroup() {
		return this.group;
	}

	public void setGroup(String group) {
		this.group = group;
	}
	
}