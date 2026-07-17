package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;


/**
 * The persistent class for the ua_module_access database table.
 * 
 */
@Entity
@Table(name="UA_MODULE_ACCESS")
public class UaModuleAccess implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	private String name;

	//bi-directional many-to-one association to UaAccessRole
	@OneToMany(mappedBy="uaModuleAccess")
	private List<UaAccessRole> uaAccessRoles;

	public UaModuleAccess() {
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

	public List<UaAccessRole> getUaAccessRoles() {
		return this.uaAccessRoles;
	}

	public void setUaAccessRoles(List<UaAccessRole> uaAccessRoles) {
		this.uaAccessRoles = uaAccessRoles;
	}

}