package com.mobinets.nep.ua.backend.security.ua;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AccountExpiredException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsChecker;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;


/**
 * @author radhami
 */
public class NepUserCheck implements UserDetailsChecker {

	private static final Logger log = LoggerFactory.getLogger(NepUserCheck.class);

	private NepWebUserCache userCache;
	private long maxNbSimultaneousUsers = Long.MAX_VALUE;


	public void setUserCache(NepWebUserCache userCache) {

		this.userCache = userCache;
	}

	public void setMaxNbSimultaneousUsers(long maxNbSimultaneousUsers) {
		
		this.maxNbSimultaneousUsers = maxNbSimultaneousUsers;
	}

	public void check(UserDetails user) {

		if (!user.isAccountNonLocked()) {

			log.info("User account is locked: " + user.getUsername());
			throw new LockedException("User account is locked: " + user.getUsername());
		}

		if (!user.isEnabled()) {

			log.info("User account is disabled: " + user.getUsername());
			throw new DisabledException("User is disabled: " + user.getUsername());
		}

		if (!user.isAccountNonExpired()) {

			log.info("User account is expired: " + user.getUsername());
			throw new AccountExpiredException("User account has expired: " + user.getUsername());
		}

		if(userCache.getNumberOfConnectedUsers()> maxNbSimultaneousUsers) {

			log.info("Max Number of Connected Users exeeded!");
			throw new SessionAuthenticationException("The maximum number of users allowed to connect to NEP has been exceeded!");
		}

		if(userCache.getUserFromCache(user.getUsername())!=null) {

			log.info("This User already logged in!: " + user.getUsername());
			throw new SessionAuthenticationException("User already logged in: " + user.getUsername());
		}
	}
}
