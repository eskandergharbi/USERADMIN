package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the ua_action_group database table.
 * 
 */
@Entity
@Table(name="UA_ACTION_GROUP")
public class UaActionGroup implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	@Temporal(TemporalType.TIMESTAMP)
	private Date changedate;

	private int enable;

	@Column(name="group_action_name")
	private String groupActionName;

	@Temporal(TemporalType.TIMESTAMP)
	private Date insertdate;

	//bi-directional many-to-one association to UaAction
	@OneToMany(mappedBy="uaActionGroup")
	private List<UaAction> uaActions;

	//bi-directional many-to-one association to UaPermissionRule
	@OneToMany(mappedBy="uaActionGroup")
	private List<UaPermissionRule> uaPermissionRules;

	public UaActionGroup() {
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

	public String getGroupActionName() {
		return this.groupActionName;
	}

	public void setGroupActionName(String groupActionName) {
		this.groupActionName = groupActionName;
	}

	public Date getInsertdate() {
		return this.insertdate;
	}

	public void setInsertdate(Date insertdate) {
		this.insertdate = insertdate;
	}

	public List<UaAction> getUaActions() {
		return this.uaActions;
	}

	public void setUaActions(List<UaAction> uaActions) {
		this.uaActions = uaActions;
	}

	public List<UaPermissionRule> getUaPermissionRules() {
		return this.uaPermissionRules;
	}

	public void setUaPermissionRules(List<UaPermissionRule> uaPermissionRules) {
		this.uaPermissionRules = uaPermissionRules;
	}

}