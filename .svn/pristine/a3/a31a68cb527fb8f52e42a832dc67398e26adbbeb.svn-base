package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.toolbox.ua.LDAPSecuritySettings;

@Entity
@Table(name = "UA_SECURITY_SETTINGS")
public class UaSecuritySettings implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	private int id;

	@Column(name = "LDAP_ENABLED")
	private int ldapEnabled;

	@Column(name = "LDAP_SERVER")
	private String ldapServer;
	
	@Column(name = "USER_SEARCH_BASE")
	private String userSearchBase;
	
	@Column(name = "USER_SEARCH_FILTER")
	private String userSearchFilter;
	
	@Column(name = "GROUP_SEARCH_BASE")
	private String groupSearchBase;
	
	@Column(name = "MANAGER_DN")
	private String managerDN;
	
	@Column(name = "MANAGER_PASSWORD")
	private String managerPassword;
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getLdapEnabled() {
		return ldapEnabled;
	}

	public void setLdapEnabled(int ldapEnabled) {
		this.ldapEnabled = ldapEnabled;
	}

	public String getLdapServer() {
		return ldapServer;
	}

	public void setLdapServer(String ldapServer) {
		this.ldapServer = ldapServer;
	}

	public String getUserSearchBase() {
		return userSearchBase;
	}

	public void setUserSearchBase(String userSearchBase) {
		this.userSearchBase = userSearchBase;
	}

	public String getUserSearchFilter() {
		return userSearchFilter;
	}
	
	public void setUserSearchFilter(String userSearchFilter) {
		this.userSearchFilter = userSearchFilter;
	}
	
	public String getGroupSearchBase() {
		return groupSearchBase;
	}

	public void setGroupSearchBase(String groupSearchBase) {
		this.groupSearchBase = groupSearchBase;
	}

	public String getManagerDN() {
		return managerDN;
	}

	public void setManagerDN(String managerDN) {
		this.managerDN = managerDN;
	}

	public String getManagerPassword() {
		return managerPassword;
	}

	public void setManagerPassword(String managerPassword) {
		this.managerPassword = managerPassword;
	}

	public void update(LDAPSecuritySettings lDAPSecuritySettings) {
		id = 0;
		ldapEnabled = lDAPSecuritySettings.isLdapEnabled() ? 1 : 0;
		ldapServer = lDAPSecuritySettings.getLdapServer();
		userSearchBase = lDAPSecuritySettings.getUserSearchBase();
		userSearchFilter = lDAPSecuritySettings.getUserSearchFilter();
		groupSearchBase = lDAPSecuritySettings.getGroupSearchBase();
		managerDN = lDAPSecuritySettings.getManagerDN();
		managerPassword = lDAPSecuritySettings.getManagerPassword();
	}

}
