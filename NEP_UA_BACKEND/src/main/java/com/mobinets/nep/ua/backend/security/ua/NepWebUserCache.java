package com.mobinets.nep.ua.backend.security.ua;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;

import org.springframework.security.core.userdetails.UserDetails;

import com.mobinets.nep.ua.backend.security.LiveUsersCache;



/**
 * Save the UserDetails of the logged in users
 * @author radhami
 *
 */
public class NepWebUserCache implements LiveUsersCache {

	private HashMap<String, UserDetails> userMap = new HashMap<String, UserDetails>();
	private boolean useCacheForGetUser = false;

	public UserDetails getUserFromCache(String username) {

		if(useCacheForGetUser)
			return userMap.get(username);
		
		return null;
	}

	public void putUserInCache(UserDetails user) {

		userMap.put(user.getUsername(), user);
	}

	public void removeUserFromCache(String username) {
		userMap.remove(username);
	}

	public int getNumberOfConnectedUsers() {
		return userMap.size();
	}

	public void setUseCacheForGetUser(boolean useCacheForGetUser) {
		this.useCacheForGetUser = useCacheForGetUser;
	}

	public Collection<String> getConnnectedUsers() {
		return new HashSet<String>(userMap.keySet());
	}

}