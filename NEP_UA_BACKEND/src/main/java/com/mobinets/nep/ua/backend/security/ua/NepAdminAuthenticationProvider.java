package com.mobinets.nep.ua.backend.security.ua;

import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.userdetails.UserCache;
import org.springframework.security.core.userdetails.UserDetailsChecker;
import org.springframework.security.core.userdetails.UserDetailsService;

import com.mobinets.nep.ua.backend.security.Md5PasswordEncoder;
	

public class NepAdminAuthenticationProvider extends DaoAuthenticationProvider {
	
	public NepAdminAuthenticationProvider(
			UserDetailsService userDetailsService,
			UserCache userCache,
			Md5PasswordEncoder nepMD5HashEncoder,
			UserDetailsChecker userCheck) {
		
		setUserDetailsService(userDetailsService);
		setPasswordEncoder(nepMD5HashEncoder);
		setUserCache(userCache);
		setPreAuthenticationChecks(userCheck);
		
	}
}
