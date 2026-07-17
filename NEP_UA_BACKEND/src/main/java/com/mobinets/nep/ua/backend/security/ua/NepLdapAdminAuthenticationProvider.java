package com.mobinets.nep.ua.backend.security.ua;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserCache;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsChecker;
import org.springframework.security.core.userdetails.UserDetailsService;

import com.mobinets.nep.ua.backend.security.Md5PasswordEncoder;

public class NepLdapAdminAuthenticationProvider extends NepAdminAuthenticationProvider {
	
	public NepLdapAdminAuthenticationProvider(
			UserDetailsService userDetailsService,
			UserCache userCache,
			Md5PasswordEncoder nepMD5HashEncoder,
			UserDetailsChecker userCheck) {
		super(userDetailsService,
				userCache,
				nepMD5HashEncoder,
				userCheck);
	}
	
	@Override
	protected void additionalAuthenticationChecks(UserDetails userDetails,
			UsernamePasswordAuthenticationToken authentication) throws AuthenticationException {
	}
}
