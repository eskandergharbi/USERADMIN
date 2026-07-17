package com.mobinets.nep.ua.ui.identity;

import java.net.InetAddress;
import java.util.Collection;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Component;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.backend.UserServiceDelegate;
import com.mobinets.nep.ua.backend.security.LoggedInUserDetails;
import com.mobinets.nep.user.services.NepUserService;
import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.Performer;
import com.mobinets.toolbox.ua.UserEvent;
import com.vaadin.flow.server.VaadinServletRequest;
import com.vaadin.flow.server.VaadinServletResponse;

@Component
public class UserServiceHandler implements AuthenticationProvider, HasLogger {


	@Autowired
	@Qualifier("userService")
	private NepUserService nepUserService;
	
	@Autowired
	@Qualifier("adminUserService")
	private NepUserService uaUserService;
	
	@Autowired
	private UserServiceDelegate userServiceDelegate;
	
	
	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		String username = "", password = "";
		
		try {
			username = authentication.getName();
			password = authentication.getCredentials().toString();
			
			LoggedInUserInfo loggedInUser = uaUserService.login(username, password, ModuleEnum.UA);
			LoggedInUserDetails appuser = LoggedInUserDetails.from(loggedInUser);
			UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(appuser, appuser.getPassword(), 
					appuser.getAuthorities());
			token.setDetails(InetAddress.getLocalHost().toString());
			return token;
		}
		catch(UserAdminException uae) {
			getLogger().error(uae.getMessage());
			throw UaExceptionMapping.from(uae);
		}
		catch(Exception e) {
			getLogger().error(e.getMessage());
			throw new InternalAuthenticationServiceException(e.getMessage(), e);
		}
	}
	
	@Override
	public boolean supports(Class<?> authentication) {
		return UsernamePasswordAuthenticationToken.class.equals(authentication);
	}
	

	public void logout() {
//		try {
//			uaUserService.logout(SecurityUtils.getUsername());
//			//UI.getCurrent().getPage().setLocation(SecurityConfiguration.LOGOUT_SUCCESS_URL);
//	        SecurityContextLogoutHandler logoutHandler = new SecurityContextLogoutHandler();
//	        logoutHandler.logout(
//	                VaadinServletRequest.getCurrent().getHttpServletRequest(), null,
//	                null);
//		} catch (Throwable th) {
//			getLogger().warn(th.getMessage(), th);
//		}
		
		try {
			uaUserService.logout(SecurityUtils.getUsername());
	        
	        SecurityContextLogoutHandler logoutHandler = new SecurityContextLogoutHandler();
	        logoutHandler.logout(
	                VaadinServletRequest.getCurrent().getHttpServletRequest(), 
	                VaadinServletResponse.getCurrent().getHttpServletResponse(), 
	                null);
		}
		catch (Throwable th) {
			getLogger().warn(th.getMessage(), th);
		}
	}

	
	

	public void clearCachedAuthentication(Performer performer) {
		// TODO Auto-generated method stub
	}

	public Collection<String> getConnnectedUsers() {
		return uaUserService.getConnectedUsers();
	}

	public Collection<String> getConnnectedUsersNEP() {
		return nepUserService.getConnectedUsers();
	}

	public void killSession(String userName) {
		uaUserService.killSession(userName);
	}

	public void killSessionNEP(String userName) {
		nepUserService.killSession(userName);
	}
	
	public void createEvent(String actionPrefix) {
		String username = SecurityUtils.getUsername();
		UserEvent event = new UserEvent(null, username, actionPrefix + "_ACTION", null, null, null, ModuleEnum.UA.name(), null, "NONE", null, null, null, new Date());
		userServiceDelegate.createEvent(event);
	}

	public void removeUserFromCache(String username) {
		nepUserService.removeUserFromCache(username);
	}
}
