/**
 * 
 */
package com.mobinets.nep.ua.backend.security;

import java.util.Collection;
import java.util.Date;
import java.util.UUID;

import javax.persistence.Transient;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserPermissionCache;

/**
 * @author majouz
 *
 */
public class LoggedInUserDetails extends LoggedInUserInfo implements UserDetails {

	private Date lastCheckDate = new Date();
	
	
	public LoggedInUserDetails(User user, UserPermissionCache userPermissionCache) {
		this(user, userPermissionCache, UUID.randomUUID().toString());
	}
	
	public LoggedInUserDetails(User user, UserPermissionCache userPermissionCache, String uuid) {
		super(user, userPermissionCache, uuid);
	}

	public static LoggedInUserDetails from(User user, UserPermissionCache userPermissionCache) {
		return new LoggedInUserDetails(user, userPermissionCache);
	}
	
	public static LoggedInUserDetails from(LoggedInUserInfo userInfo) {
		return new LoggedInUserDetails(userInfo.getUser(), userInfo.getUserPermissionCache(), userInfo.getUuid());
	}

	
	public void setLastCheckDate(Date lastCheckDate) {
		this.lastCheckDate = lastCheckDate;
	}
	
	@Transient
	public Date getLastCheckDate() {
		return lastCheckDate;
	}
	
	@Override
	public Collection<GrantedAuthority> getAuthorities() {
		return null;
	}

	@Override
	public String getPassword() {
		return getUser().getPassword();
	}

	@Override
	public String getUsername() {
		return getUser().getUsername();
	}

}
