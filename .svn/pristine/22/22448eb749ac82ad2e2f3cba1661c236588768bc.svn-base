package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;


/**
 * The persistent class for the ua_access_role database table.
 * 
 */
@Entity
@Table(name="UA_ACCESS_ROLE")
public class UaAccessRole implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	//bi-directional many-to-one association to UaModule
	@ManyToOne
	@JoinColumn(name="module_id")
	private UaModule uaModule;

	//bi-directional many-to-one association to UaGroup
	@ManyToOne
	@JoinColumn(name="group_id")
	private UaGroup uaGroup;

	//bi-directional many-to-one association to UaModuleAccess
	@ManyToOne
	@JoinColumn(name="module_access_id")
	private UaModuleAccess uaModuleAccess;

	//bi-directional many-to-one association to UaUser
	@ManyToOne
	@JoinColumn(name="user_id")
	private UaUser uaUser;

	public UaAccessRole() {
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public UaModule getUaModule() {
		return this.uaModule;
	}

	public void setUaModule(UaModule uaModule) {
		this.uaModule = uaModule;
	}

	public UaGroup getUaGroup() {
		return this.uaGroup;
	}

	public void setUaGroup(UaGroup uaGroup) {
		this.uaGroup = uaGroup;
	}

	public UaModuleAccess getUaModuleAccess() {
		return this.uaModuleAccess;
	}

	public void setUaModuleAccess(UaModuleAccess uaModuleAccess) {
		this.uaModuleAccess = uaModuleAccess;
	}

	public UaUser getUaUser() {
		return this.uaUser;
	}

	public void setUaUser(UaUser uaUser) {
		this.uaUser = uaUser;
	}

}