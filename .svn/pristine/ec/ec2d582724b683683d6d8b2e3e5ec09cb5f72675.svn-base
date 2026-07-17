package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;


/**
 * The persistent class for the ua_module database table.
 * 
 */
@Entity
@Table(name="UA_MODULE")
public class UaModule implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	private String moduleName;

	//bi-directional many-to-one association to UaActionModuleMembership
	@OneToMany(mappedBy="uaModule")
	private List<UaActionModuleMembership> uaActionModuleMemberships;

	//bi-directional many-to-one association to UaAccessRole
	@OneToMany(mappedBy="uaModule")
	private List<UaAccessRole> uaAccessRoles;

	public UaModule() {
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getModuleName() {
		return this.moduleName;
	}

	public void setModuleName(String moduleName) {
		this.moduleName = moduleName;
	}

	public List<UaActionModuleMembership> getUaActionModuleMemberships() {
		return this.uaActionModuleMemberships;
	}

	public void setUaActionModuleMemberships(List<UaActionModuleMembership> uaActionModuleMemberships) {
		this.uaActionModuleMemberships = uaActionModuleMemberships;
	}

	public List<UaAccessRole> getUaAccessRoles() {
		return this.uaAccessRoles;
	}

	public void setUaAccessRoles(List<UaAccessRole> uaAccessRoles) {
		this.uaAccessRoles = uaAccessRoles;
	}

}