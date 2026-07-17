/**
 * 
 */
package com.mobinets.nep.ua.backend.config;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mobinets.nep.ua.backend.IdentityAccessProviderUAService;
import com.mobinets.nep.ua.backend.ImageServiceImpl;
import com.mobinets.nep.ua.backend.NepUserServicesImpl;
import com.mobinets.nep.ua.backend.UserAdminGatewayImpl;
import com.mobinets.nep.ua.backend.UserAdminManager;
import com.mobinets.nep.ua.backend.security.Md5PasswordEncoder;
import com.mobinets.nep.ua.backend.security.NepUserDetailsService;
import com.mobinets.nep.ua.backend.security.nep.NepAuthenticationProvider;
import com.mobinets.nep.ua.backend.security.nep.NepCacheSB;
import com.mobinets.nep.ua.backend.security.nep.NepLdapAuthenticationProvider;
import com.mobinets.nep.ua.backend.security.ua.NepAdminAuthenticationProvider;
import com.mobinets.nep.ua.backend.security.ua.NepLdapAdminAuthenticationProvider;
import com.mobinets.nep.ua.backend.security.ua.NepUserCheck;
import com.mobinets.nep.ua.backend.security.ua.NepWebUserCache;
import com.mobinets.nep.user.services.NepUserService;
import com.mobinets.nep.useradmin.idap.rest.IdentityAccessProviderService;
import com.mobinets.nep.useradmin.service.UserAdminGateway;
import com.mobinets.toolbox.clipboard.ImageService;

/**
 * @author majouz
 *
 */
@Configuration
public class UserAdminSpringSecurityConfig {

	@Value("${nep.authentication.keepalive_timeout}")
	private double nepAuthenticationKeppaliveTimeout;
	
	@Value("${check.privileges.when.login:true}")
	private boolean checkPrivilegesWhenLogin;
	
	@Bean(name = "nepMD5HashEncoder")
	public Md5PasswordEncoder nepMD5HashEncoder(UserAdminManager userAdminManager) {
		return new Md5PasswordEncoder();
	}
	
	@Bean(name = "nepCacheSB")
	public NepCacheSB nepCacheSB() {
		NepCacheSB cache = new NepCacheSB();
		cache.setKeepAliveTimeOut(nepAuthenticationKeppaliveTimeout);
		HashMap<String, Integer> mSize = new HashMap<>();
		mSize.put("MW", 12);
		mSize.put("TX", 12);
		mSize.put("BI", 20);
		mSize.put("WF", 20);
		mSize.put("FM", 20);
		cache.setmSize(mSize);
		return cache;
	}
	
	@Bean(name = "nepUserDetailsService")
	public NepUserDetailsService nepUserDetailsService(UserAdminManager userAdminManager) {
		NepUserDetailsService details = new NepUserDetailsService();
		details.setUserAdminManager(userAdminManager);
		return details;
	}
	
	@Bean(name = "authenticationProvider")
	public NepAuthenticationProvider authenticationProvider(
			NepUserDetailsService nepUserDetailsService,
			NepCacheSB nepCacheSB,
			Md5PasswordEncoder nepMD5HashEncoder) {
		return new NepAuthenticationProvider(
				nepUserDetailsService, 
				nepCacheSB, 
				nepMD5HashEncoder, 
				nepAuthenticationKeppaliveTimeout);
	}
	
	@Bean(name = "ldapAuthenticationProvider")
	public NepLdapAuthenticationProvider ldapAuthenticationProvider(
			NepUserDetailsService nepUserDetailsService,
			NepCacheSB nepCacheSB,
			Md5PasswordEncoder nepMD5HashEncoder) {
		
		return new NepLdapAuthenticationProvider( 
				nepUserDetailsService, 
				nepCacheSB, 
				nepMD5HashEncoder,
				nepAuthenticationKeppaliveTimeout);
	}
	
	
	
	@Bean(name = "userService")
	public NepUserService userService(
			NepAuthenticationProvider authenticationProvider,
			NepLdapAuthenticationProvider ldapAuthenticationProvider,
			UserAdminManager userAdminManager,
			NepCacheSB nepCacheSB) {
		return new NepUserServicesImpl(
				authenticationProvider, 
				ldapAuthenticationProvider, 
				userAdminManager, 
				nepCacheSB, 
				checkPrivilegesWhenLogin);
	}
	
	@Bean(name = "adminAuthenticationProvider")
	public NepAdminAuthenticationProvider adminAuthenticationProvider(
			NepUserDetailsService nepUserDetailsService,
			NepWebUserCache adminUserCache,
			Md5PasswordEncoder nepMD5HashEncoder,
			NepUserCheck userCheck) {
		return new NepAdminAuthenticationProvider(
				nepUserDetailsService, 
				adminUserCache, 
				nepMD5HashEncoder, 
				userCheck);
	}
	
	@Bean(name = "adminLdapAuthenticationProvider")
	public NepLdapAdminAuthenticationProvider adminLdapAuthenticationProvider(
			NepUserDetailsService nepUserDetailsService,
			NepWebUserCache adminUserCache,
			Md5PasswordEncoder nepMD5HashEncoder,
			NepUserCheck userCheck) {
		
		return new NepLdapAdminAuthenticationProvider( 
				nepUserDetailsService, 
				adminUserCache, 
				nepMD5HashEncoder,
				userCheck);
	}
	
	@Bean(name = "adminUserService")
	public NepUserService adminUserService(
			NepAdminAuthenticationProvider adminAuthenticationProvider,
			NepLdapAdminAuthenticationProvider adminLdapAuthenticationProvider,
			UserAdminManager userAdminManager,
			NepWebUserCache adminUserCache) {
		return new NepUserServicesImpl(
				adminAuthenticationProvider, 
				adminLdapAuthenticationProvider, 
				userAdminManager, 
				adminUserCache, 
				checkPrivilegesWhenLogin);
	}
	
		
	@Bean(name = "adminUserCache")
	public NepWebUserCache adminUserCache() {
		return new NepWebUserCache();
	}
	
	@Bean(name = "userCheck")
	public NepUserCheck userCheck(NepWebUserCache adminUserCache) {
		NepUserCheck check = new NepUserCheck();
		check.setUserCache(adminUserCache);
		return check;
	}
	

	@Bean(name = "imageService")
	public ImageService imageService(UserAdminManager userAdminManager) {
		return new ImageServiceImpl(userAdminManager);
	}
	
	@Bean(name = "userAdminGateway")
	public UserAdminGateway userAdminGateway(@Qualifier("userService") NepUserService userService, UserAdminManager userAdminManager) {
		return new UserAdminGatewayImpl(userService, userAdminManager);
	}
	
	@Bean(name = "idapService")
	public IdentityAccessProviderService idapService(UserAdminGateway userAdminGateway, UserAdminManager userAdminManager) {
		return new IdentityAccessProviderUAService(userAdminGateway, userAdminManager);
	}
	
	
}
