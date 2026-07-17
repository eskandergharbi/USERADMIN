package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;

import com.mobinets.toolbox.ua.UserTypeEnum;

import java.util.Date;
import java.util.List;


/**
 * The persistent class for the ua_user database table.
 * 
 */
@Entity
@Table(name="UA_USER")
public class UaUser implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	@Temporal(TemporalType.TIMESTAMP)
	private Date changedate;

	private int enable;

	@Temporal(TemporalType.TIMESTAMP)
	private Date insertdate;

	private String password;

	@Column(name="user_name")
	private String userName;

	//bi-directional many-to-one association to UaPermissionRule
	@OneToMany(mappedBy="uaUser")
	private List<UaPermissionRule> uaPermissionRules;

	//bi-directional many-to-one association to UaUserInfo
	@ManyToOne
	@JoinColumn(name="user_informations_id")
	private UaUserInfo uaUserInfo;

	//bi-directional many-to-one association to UaUserMembership
	@OneToMany(mappedBy="uaUser")
	private List<UaUserMembership> uaUserMemberships;

	//bi-directional many-to-one association to UaAccessRole
	@OneToMany(mappedBy="uaUser")
	private List<UaAccessRole> uaAccessRoles;
	
	@Column(name = "userType", nullable = false)
	@Enumerated(EnumType.STRING)
	private UserTypeEnum userType;

	public UaUser() {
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

	public Date getInsertdate() {
		return this.insertdate;
	}

	public void setInsertdate(Date insertdate) {
		this.insertdate = insertdate;
	}

	public String getPassword() {
		return this.password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUserName() {
		return this.userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public List<UaPermissionRule> getUaPermissionRules() {
		return this.uaPermissionRules;
	}

	public void setUaPermissionRules(List<UaPermissionRule> uaPermissionRules) {
		this.uaPermissionRules = uaPermissionRules;
	}

	public UaUserInfo getUaUserInfo() {
		return this.uaUserInfo;
	}

	public void setUaUserInfo(UaUserInfo uaUserInfo) {
		this.uaUserInfo = uaUserInfo;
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
	
	public UserTypeEnum getUserType() {
		return userType;
	}

	public void setUserType(UserTypeEnum userType) {
		this.userType = userType;
	}
}