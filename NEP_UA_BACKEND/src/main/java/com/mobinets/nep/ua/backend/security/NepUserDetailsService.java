package com.mobinets.nep.ua.backend.security;

import org.apache.log4j.Logger;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.security.core.SpringSecurityMessageSource;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.backend.UserAdminManager;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserPermissionCache;


/**
 * 
 * @author radhami
 *
 */
public class NepUserDetailsService implements UserDetailsService {
	
	public static Logger logger= Logger.getLogger(NepUserDetailsService.class);
	
	private UserAdminManager userAdminManager;
	
	protected MessageSourceAccessor messages = SpringSecurityMessageSource.getAccessor();
	
	
	public UserAdminManager getUserAdminManager() {
		return userAdminManager;
	}


	public void setUserAdminManager(UserAdminManager userAdminManager) {
		this.userAdminManager = userAdminManager;
	}


	public UserDetails loadUserByUsername(String username)
			throws UsernameNotFoundException {
		User user = null;
		UserPermissionCache userPermissionCache = null;
		try {
			user = userAdminManager.getUserByName(username);
			userPermissionCache = userAdminManager.getUserPermissionCache(user);
		} catch (UserAdminException e) {
			throw new UsernameNotFoundException(e.getMessage(), e);
		}
		
		if (user == null) {
            logger.debug("Query returned no results for user '" + username + "'");

            throw new UsernameNotFoundException(
                    messages.getMessage("JdbcDaoImpl.notFound", new Object[]{username}, "Username {0} not found"));
        }
		
		return LoggedInUserDetails.from(user, userPermissionCache);
		
	}
}
