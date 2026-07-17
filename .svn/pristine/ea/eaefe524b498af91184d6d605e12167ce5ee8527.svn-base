package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


/**
 * The persistent class for the ua_action database table.
 * 
 */
@Entity
@Table(name="UA_ACTION")
public class UaAction implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	@Column(name="action_name")
	private String actionName;

	@Temporal(TemporalType.TIMESTAMP)
	private Date changedate;

	private int enable;

	@Temporal(TemporalType.TIMESTAMP)
	private Date insertdate;

	//bi-directional many-to-one association to UaActionGroup
	@ManyToOne
	@JoinColumn(name="group_id")
	private UaActionGroup uaActionGroup;
	
	//bi-directional many-to-one association to UaFeature
	@ManyToOne
	@JoinColumn(name="feature_id")
	private UaFeature uaFeature;
	
	//bi-directional many-to-one association to UaActionModuleMembership
	@OneToMany(mappedBy="uaAction")
	private List<UaActionModuleMembership> uaActionModuleMemberships;

	//bi-directional many-to-one association to UaActionPitemMship
	@OneToMany(mappedBy="uaAction")
	private List<UaActionPitemMship> uaActionPitemMships;

	//bi-directional many-to-one association to UaPermissionRule
	@OneToMany(mappedBy="uaAction")
	private List<UaPermissionRule> uaPermissionRules;

	//bi-directional many-to-one association to UaUserEvent
	@OneToMany(mappedBy="uaAction")
	private List<UaUserEvent> uaUserEvents;

	public UaAction() {
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getActionName() {
		return this.actionName;
	}

	public void setActionName(String actionName) {
		this.actionName = actionName;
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

	public Date getInsertdate() {
		return this.insertdate;
	}

	public void setInsertdate(Date insertdate) {
		this.insertdate = insertdate;
	}

	public UaActionGroup getUaActionGroup() {
		return this.uaActionGroup;
	}

	public void setUaActionGroup(UaActionGroup uaActionGroup) {
		this.uaActionGroup = uaActionGroup;
	}
	
	public UaFeature getUaFeature() {
		return this.uaFeature;
	}

	public void setUaFeature(UaFeature uaFeature) {
		this.uaFeature = uaFeature;
	}

	public List<UaActionModuleMembership> getUaActionModuleMemberships() {
		return this.uaActionModuleMemberships;
	}

	public void setUaActionModuleMemberships(List<UaActionModuleMembership> uaActionModuleMemberships) {
		this.uaActionModuleMemberships = uaActionModuleMemberships;
	}

	public List<UaActionPitemMship> getUaActionPitemMships() {
		return this.uaActionPitemMships;
	}

	public void setUaActionPitemMships(List<UaActionPitemMship> uaActionPitemMships) {
		this.uaActionPitemMships = uaActionPitemMships;
	}

	public List<UaPermissionRule> getUaPermissionRules() {
		return this.uaPermissionRules;
	}

	public void setUaPermissionRules(List<UaPermissionRule> uaPermissionRules) {
		this.uaPermissionRules = uaPermissionRules;
	}

	public List<UaUserEvent> getUaUserEvents() {
		return this.uaUserEvents;
	}

	public void setUaUserEvents(List<UaUserEvent> uaUserEvents) {
		this.uaUserEvents = uaUserEvents;
	}

}