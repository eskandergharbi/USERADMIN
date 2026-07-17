package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the ua_group database table.
 * 
 */
@Entity
@Table(name="UA_GROUP")
public class UaGroup implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	@Temporal(TemporalType.TIMESTAMP)
	private Date changedate;

	private int enable;

	@Column(name="group_name")
	private String groupName;

	@Temporal(TemporalType.TIMESTAMP)
	private Date insertdate;

	//bi-directional many-to-one association to UaPermissionRule
	@OneToMany(mappedBy="uaGroup")
	private List<UaPermissionRule> uaPermissionRules;

	//bi-directional many-to-one association to UaUserMembership
	@OneToMany(mappedBy="uaGroup")
	private List<UaUserMembership> uaUserMemberships;

	//bi-directional many-to-one association to UaAccessRole
	@OneToMany(mappedBy="uaGroup")
	private List<UaAccessRole> uaAccessRoles;

	public UaGroup() {
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Date getChangedate() {
		return this.changedate;
	}

	public void setChangedate(Date changedate) {
		this.changedate = changedate;
	}

	public int getEnable() {
		return this.enable;
	}

	public void setEnable(int enable) {
		this.enable = enable;
	}

	public String getGroupName() {
		return this.groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public Date getInsertdate() {
		return this.insertdate;
	}

	public void setInsertdate(Date insertdate) {
		this.insertdate = insertdate;
	}

	public List<UaPermissionRule> getUaPermissionRules() {
		return this.uaPermissionRules;
	}

	public void setUaPermissionRules(List<UaPermissionRule> uaPermissionRules) {
		this.uaPermissionRules = uaPermissionRules;
	}

	public List<UaUserMembership> getUaUserMemberships() {
		return this.uaUserMemberships;
	}

	public void setUaUserMemberships(List<UaUserMembership> uaUserMemberships) {
		this.uaUserMemberships = uaUserMemberships;
	}

	public List<UaAccessRole> getUaAccessRoles() {
		return this.uaAccessRoles;
	}

	public void setUaAccessRoles(List<UaAccessRole> uaAccessRoles) {
		this.uaAccessRoles = uaAccessRoles;
	}

}