package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;


/**
 * The persistent class for the ua_permission_rule database table.
 * 
 */
@Entity
@Table(name="UA_PERMISSION_RULE")
public class UaPermissionRule implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	private int deny;

	private String description;

	private String moduleId;

	private String permissionItemId;

	private String permissionItemName;

	private String permissionItemType;

	//bi-directional many-to-one association to UaAction
	@ManyToOne
	@JoinColumn(name="action_id")
	private UaAction uaAction;

	//bi-directional many-to-one association to UaActionGroup
	@ManyToOne
	@JoinColumn(name="group_action_id")
	private UaActionGroup uaActionGroup;

	//bi-directional many-to-one association to UaGroup
	@ManyToOne
	@JoinColumn(name="user_group_id")
	private UaGroup uaGroup;

	//bi-directional many-to-one association to UaUser
	@ManyToOne
	@JoinColumn(name="user_id")
	private UaUser uaUser;

	public UaPermissionRule() {
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public int getDeny() {
		return this.deny;
	}

	public void setDeny(int deny) {
		this.deny = deny;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getModuleId() {
		return this.moduleId;
	}

	public void setModuleId(String moduleId) {
		this.moduleId = moduleId;
	}

	public String getPermissionItemId() {
		return this.permissionItemId;
	}

	public void setPermissionItemId(String permissionItemId) {
		this.permissionItemId = permissionItemId;
	}

	public String getPermissionItemName() {
		return this.permissionItemName;
	}

	public void setPermissionItemName(String permissionItemName) {
		this.permissionItemName = permissionItemName;
	}

	public String getPermissionItemType() {
		return this.permissionItemType;
	}

	public void setPermissionItemType(String permissionItemType) {
		this.permissionItemType = permissionItemType;
	}

	public UaAction getUaAction() {
		return this.uaAction;
	}

	public void setUaAction(UaAction uaAction) {
		this.uaAction = uaAction;
	}

	public UaActionGroup getUaActionGroup() {
		return this.uaActionGroup;
	}

	public void setUaActionGroup(UaActionGroup uaActionGroup) {
		this.uaActionGroup = uaActionGroup;
	}

	public UaGroup getUaGroup() {
		return this.uaGroup;
	}

	public void setUaGroup(UaGroup uaGroup) {
		this.uaGroup = uaGroup;
	}

	public UaUser getUaUser() {
		return this.uaUser;
	}

	public void setUaUser(UaUser uaUser) {
		this.uaUser = uaUser;
	}

}