package com.mobinets.nep.ua.backend.security.nep;

import java.util.Date;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserCache;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsChecker;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.util.Assert;

import com.mobinets.nep.ua.backend.security.LoggedInUserDetails;



/**
 * @author radhami
 */
public class NepAuthenticationProvider extends DaoAuthenticationProvider {
	
	private Double keepAliveTimeOut;
	
	public NepAuthenticationProvider() {
		this.setPostAuthenticationChecks(new AppUserChecker());
	}
	
	public NepAuthenticationProvider(
			UserDetailsService userDetailsService,
			UserCache userCache,
			PasswordEncoder passwordEncoder,
			Double keepAliveTimeOut) {
		this();
		setUserDetailsService(userDetailsService);
		setUserCache(userCache);
		setPasswordEncoder(passwordEncoder);
		setKeepAliveTimeOut(keepAliveTimeOut);
	}
	
	protected Authentication createSuccessAuthentication(Object principal, Authentication authentication, UserDetails user) {
		// Ensure we return the original credentials the user supplied,
		// so subsequent attempts are successful even with encoded passwords.
		// Also ensure we return the original getDetails(), so that future
		// authentication events after cache expiry contain the details
		// UsernamePasswordAuthenticationToken result = new UsernamePasswordAuthenticationToken(principal,
		// authentication.getCredentials(), user.getAuthorities());
		// if(authentication instanceof NepAccessKey && user instanceof MWUserDetails){
		// ((MWUserDetails)user).checkKey((NepAccessKey)authentication);
		// return authentication;
		// }
		// else if(user instanceof MWUserDetails){
		// NepAccessKey result = ((MWUserDetails)user).deriveAccessKey();
		// result.setDetails(authentication.getDetails());
		// return result;
		// }
		// throw new AuthenticationServiceException("Unauthorized authentication");
		return super.createSuccessAuthentication(principal, authentication, user);
	}
	
	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		Assert.isInstanceOf(UsernamePasswordAuthenticationToken.class, authentication,
		        messages.getMessage("AbstractUserDetailsAuthenticationProvider.onlySupports", "Only UsernamePasswordAuthenticationToken is supported"));
		
		// Determine username
		String username = (authentication.getPrincipal() == null) ? "NONE_PROVIDED" : authentication.getName();
		
		boolean cacheWasUsed = true;
		UserDetails user = null;// = this.getUserCache().getUserFromCache(username);
		
		if(user == null)
		{
			cacheWasUsed = false;
			
			try
			{
				user = retrieveUser(username, (UsernamePasswordAuthenticationToken) authentication);
				String credentials = null;
				if(null != authentication.getCredentials())
					credentials = authentication.getCredentials().toString();
//				((Appuser)user).setA2(credentials);
			}
			catch(UsernameNotFoundException notFound)
			{
				logger.debug("User '" + username + "' not found");
				
				if(hideUserNotFoundExceptions)
				{
					if(notFound.getMessage() != null && !notFound.getMessage().equals(""))
					{
						throw notFound;
					}
					throw new BadCredentialsException(messages.getMessage("AbstractUserDetailsAuthenticationProvider.badCredentials", "Bad credentials"));
				}
				else
				{
					throw notFound;
				}
			}
			
			Assert.notNull(user, "retrieveUser returned null - a violation of the interface contract");
		}
		
		try
		{
			getPreAuthenticationChecks().check(user);
			additionalAuthenticationChecks(user, (UsernamePasswordAuthenticationToken) authentication);
		}
		catch(AuthenticationException exception)
		{
			if(cacheWasUsed)
			{
				// There was a problem, so try again after checking
				// we're using latest data (i.e. not from the cache)
				cacheWasUsed = false;
				user = retrieveUser(username, (UsernamePasswordAuthenticationToken) authentication);
				getPreAuthenticationChecks().check(user);
				additionalAuthenticationChecks(user, (UsernamePasswordAuthenticationToken) authentication);
			}
			else
			{
				throw exception;
			}
		}
	
		getPostAuthenticationChecks().check(user);
		
		((NepCacheSB) getUserCache()).checkCache(user);
		
		if(this.getUserCache().getUserFromCache(username) != null)
		{
			this.getUserCache().removeUserFromCache(username);
		}
		
		if(!cacheWasUsed)
		{
			this.getUserCache().putUserInCache(user);
		}
		
		Object principalToReturn = user;
		
		if(isForcePrincipalAsString())
		{
			principalToReturn = user.getUsername();
		}
		
		return createSuccessAuthentication(principalToReturn, authentication, user);
	}
	
	public class AppUserChecker implements UserDetailsChecker {
		
		public AppUserChecker() {
			
		}
		
		public void check(UserDetails toCheck) {
			
			LoggedInUserDetails appuser = (LoggedInUserDetails) getUserCache().getUserFromCache(toCheck.getUsername());
			if(appuser == null)
			{
				return;
			}
			if((new Date()).getTime() - appuser.getLastCheckDate().getTime() >= keepAliveTimeOut)
			{
				getUserCache().removeUserFromCache(toCheck.getUsername());
				getUserCache().putUserInCache(toCheck);
				return;
			}
			throw new SessionAuthenticationException("A user with the same name is already authenticated!");
		}
		
	}
	
	public Double getKeepAliveTimeOut() {
		return keepAliveTimeOut;
	}
	
	public void setKeepAliveTimeOut(Double keepAliveTimeOut) {
		this.keepAliveTimeOut = keepAliveTimeOut;
	}
}
