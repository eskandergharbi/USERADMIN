package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


/**
 * The persistent class for the ua_user_event database table.
 * 
 */
@Entity
@Table(name="UA_USER_EVENT")
public class UaUserEvent implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	private String actionCategory;

	@Temporal(TemporalType.TIMESTAMP)
	private Date eventdate;

	private String moduleId;

	private String objectName;

	private String objectType;

	@Column(name="projet_name")
	private String projetName;

	@Column(name="region_name")
	private String regionName;

	private String userName;

	@Column(name="version_name")
	private String versionName;

	@Column(name="zone_name")
	private String zoneName;
	
	@Column(name="details")
	private String details;

	//bi-directional many-to-one association to UaAction
	@ManyToOne
	@JoinColumn(name="actionId")
	private UaAction uaAction;

	public UaUserEvent() {
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getActionCategory() {
		return this.actionCategory;
	}

	public void setActionCategory(String actionCategory) {
		this.actionCategory = actionCategory;
	}

	public Date getEventdate() {
		return this.eventdate;
	}

	public void setEventdate(Date eventdate) {
		this.eventdate = eventdate;
	}

	public String getModuleId() {
		return this.moduleId;
	}

	public void setModuleId(String moduleId) {
		this.moduleId = moduleId;
	}

	public String getObjectName() {
		return this.objectName;
	}

	public void setObjectName(String objectName) {
		this.objectName = objectName;
	}

	public String getObjectType() {
		return this.objectType;
	}

	public void setObjectType(String objectType) {
		this.objectType = objectType;
	}

	public String getProjetName() {
		return this.projetName;
	}

	public void setProjetName(String projetName) {
		this.projetName = projetName;
	}

	public String getRegionName() {
		return this.regionName;
	}

	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}

	public String getUserName() {
		return this.userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getVersionName() {
		return this.versionName;
	}

	public void setVersionName(String versionName) {
		this.versionName = versionName;
	}

	public String getZoneName() {
		return this.zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	public UaAction getUaAction() {
		return this.uaAction;
	}

	public void setUaAction(UaAction uaAction) {
		this.uaAction = uaAction;
	}
	
	public String getDetails() {
		return details;
	}
	
	public void setDetails(String details) {
		this.details = details;
	}
	

}