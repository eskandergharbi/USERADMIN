package com.mobinets.nep.ua.backend.security.nep;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserCache;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

public class NepLdapAuthenticationProvider extends NepAuthenticationProvider {
	
	public NepLdapAuthenticationProvider(
			UserDetailsService userDetailsService,
			UserCache userCache,
			PasswordEncoder passwordEncoder,
			Double keepAliveTimeOut) {
		
		setUserDetailsService(userDetailsService);
		setUserCache(userCache);
		setPasswordEncoder(passwordEncoder);
		setKeepAliveTimeOut(keepAliveTimeOut);
		
	}
	
	@Override
	protected void additionalAuthenticationChecks(UserDetails userDetails,
			UsernamePasswordAuthenticationToken authentication) throws AuthenticationException {
	}
	
}
