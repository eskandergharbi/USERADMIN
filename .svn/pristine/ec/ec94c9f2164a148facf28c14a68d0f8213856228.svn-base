package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;


/**
 * The persistent class for the ua_permissionitemtype database table.
 * 
 */
@Entity
@Table(name="UA_PERMISSIONITEMTYPE")
public class UaPermissionitemtype implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	private String name;

	//bi-directional many-to-one association to UaActionPitemMship
	@OneToMany(mappedBy="uaPermissionitemtype")
	private List<UaActionPitemMship> uaActionPitemMships;

	public UaPermissionitemtype() {
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<UaActionPitemMship> getUaActionPitemMships() {
		return this.uaActionPitemMships;
	}

	public void setUaActionPitemMships(List<UaActionPitemMship> uaActionPitemMships) {
		this.uaActionPitemMships = uaActionPitemMships;
	}

}