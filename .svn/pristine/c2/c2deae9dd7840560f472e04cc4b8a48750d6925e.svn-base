package com.mobinets.nep.ua.backend;

import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.actions.UAActionEnumConst;
import com.mobinets.nep.ua.backend.security.LDAPManager;
import com.mobinets.nep.ua.backend.security.LDAPManager.ConnectionResult;
import com.mobinets.nep.ua.backend.security.LiveUsersCache;
import com.mobinets.nep.ua.backend.security.LoggedInUserDetails;
import com.mobinets.nep.ua.backend.security.nep.NepCacheSB;
import com.mobinets.nep.ua.exception.UaBadCredentialsException;
import com.mobinets.nep.ua.exception.UaInternalServiceException;
import com.mobinets.nep.ua.exception.UaNotEnoughPrivilegesException;
import com.mobinets.nep.ua.exception.UaSessionAuthenticationExceededException;
import com.mobinets.nep.user.services.NepUserService;
import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.InterceptionCache;
import com.mobinets.toolbox.ua.LDAPSecuritySettings;
import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.ModuleAccessEnum;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.ReconnectResult;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserAdditionalInfoField;
import com.mobinets.toolbox.ua.UserEvent;
import com.mobinets.toolbox.ua.UserMembership;
import com.mobinets.toolbox.ua.UserPermissionCache;
import com.mobinets.toolbox.ua.UserTypeEnum;

public class NepUserServicesImpl implements NepUserService {

	private static final Logger log = LoggerFactory.getLogger(NepUserServicesImpl.class);

	private AuthenticationProvider authenticationManager;
	private AuthenticationProvider ldapAuthenticationManager;
	private UserAdminManager userAdminManager;
	private LiveUsersCache cache;
	private boolean checkPrivilegesWhenLogin = true;

	@Autowired
	private UserServiceDelegate userServiceDelegate;

	@Autowired
	private UserEventManager userEventManager;

	public NepUserServicesImpl(AuthenticationProvider authenticationManager,
			AuthenticationProvider ldapAuthenticationManager, UserAdminManager userAdminManager, LiveUsersCache cache,
			boolean checkPrivilegesWhenLogin) {
		super();
		this.authenticationManager = authenticationManager;
		this.ldapAuthenticationManager = ldapAuthenticationManager;
		setUserAdminManager(userAdminManager);
		setCache(cache);
		setCheckPrivilegesWhenLogin(checkPrivilegesWhenLogin);
	}

	public UserAdminManager getUserAdminManager() {
		return userAdminManager;
	}

	public void setUserAdminManager(UserAdminManager userAdminManager) {
		this.userAdminManager = userAdminManager;
	}

	public void setCheckPrivilegesWhenLogin(boolean checkPrivilegesWhenLogin) {
		this.checkPrivilegesWhenLogin = checkPrivilegesWhenLogin;
	}

	public LiveUsersCache getCache() {
		return cache;
	}

	public void setCache(LiveUsersCache cache) {
		this.cache = cache;
	}

	static {
		SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_INHERITABLETHREADLOCAL);
	}

	@Override
	public LoggedInUserInfo login(String username, String password, ModuleEnum module) throws UserAdminException {
		try {

			Authentication authentication2 = null;

			log.info("Trying to authenticate the user :" + username);

			LDAPSecuritySettings sec = userAdminManager.getLDAPSettings();
			LDAPManager ldap = LDAPManager.getInstance();
			ldap.setConnectionSettings(sec.getLdapServer(), sec.getManagerDN(), sec.getManagerPassword(),
					sec.getUserSearchBase(), sec.getUserSearchFilter(), sec.getGroupSearchBase());
			boolean isLdapEnabled = sec.isLdapEnabled();
			User user = null;

			if (isLdapEnabled) {
				try {
					ldap.setConnectionSettings(sec.getLdapServer(), sec.getManagerDN(), sec.getManagerPassword(),
							sec.getUserSearchBase(), sec.getUserSearchFilter(), sec.getGroupSearchBase());
					user = ldapLogin(username, password);
				} catch (UserAdminException e) {
					log.error(e.getMessage(), e);
				}
			} else {
				try {
					user = userAdminManager.getUserByName(username);
				} catch (UserAdminException e) {
					log.error(e.getMessage(), e);
				}
			}

			if (user == null) {
				throw new UaBadCredentialsException("Unknown Credential");
			}

			if (cache instanceof NepCacheSB) {
				String trace = ((NepCacheSB) cache).getCacheTrace();
				log.info(trace);
			}

			AuthenticationProvider authenticationManager = isLdapEnabled ? ldapAuthenticationManager
					: this.authenticationManager;
			if (user.getIsGlobalAdminManager())
				authenticationManager = this.authenticationManager;

			UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username,
					password);
			authentication2 = authenticationManager.authenticate(authentication);

			if (checkPrivilegesWhenLogin && !hasPrivileges(user, module)) {
				throw new UaNotEnoughPrivilegesException("Not Authorized User");
			}

//			SecurityContextHolder.getContext().setAuthentication(authentication2);

			try {
				UserEvent userEvent = new UserEvent(username, UAActionEnumConst.LOGIN_SUCCEEDED().toString(), null,
						null, ModuleEnum.UA.name(), null, null, null, null);
				userServiceDelegate.createEvent(userEvent);
			} catch (Exception e) {
				log.warn(e.getMessage(), e);
			}

			LoggedInUserDetails userDetails = (LoggedInUserDetails) authentication2.getPrincipal();
			return LoggedInUserInfo.of(userDetails);
		} catch (UaNotEnoughPrivilegesException nep) {
			log.error(nep.getMessage() + ": " + username);
			createFailedLoginEvent(username);
			// we should not do silentLogout but because the active users are added
			// authenticationManager.authenticate
			// processing of adding active users should be added in NepUserService instead.
			silentLogout(username);
			throw nep;
		} catch (SessionAuthenticationException sae) {
			log.error(sae.getMessage() + ": " + username);
			createFailedLoginEvent(username);
			// we should not do silentLogout but because the active users are added
			// authenticationManager.authenticate
			// processing of adding active users should be added in NepUserService instead.
			silentLogout(username);
			throw new UaSessionAuthenticationExceededException(sae.getMessage());
		} catch (UaBadCredentialsException bce) {
			log.error(bce.getMessage() + ": " + username);
			createFailedLoginEvent(username);
			// we should not do silentLogout but because the active users are added
			// authenticationManager.authenticate
			// processing of adding active users should be added in NepUserService instead.
			silentLogout(username);
			throw bce;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			createFailedLoginEvent(username);
			// we should not do silentLogout but because the active users are added
			// authenticationManager.authenticate
			// processing of adding active users should be added in NepUserService instead.
			silentLogout(username);
			throw new UaBadCredentialsException("Internal Server Error!" + e.getMessage(), e);
		}
	}

	private void createFailedLoginEvent(String username) {
		UserEvent userEvent = new UserEvent(username, UAActionEnumConst.LOGIN_ATTEMPT_FAILED().toString(), null, null,
				ModuleEnum.UA.name(), null, null, null, null);
		try {
			userServiceDelegate.createEvent(userEvent);
		} catch (Exception e1) {
			log.warn(e1.getMessage(), e1);
		}
	}

//	public Authentication login(Authentication authentication, ModuleEnum module) throws NepSecurityException {
//		
//		String username = "", password = "";
//		try {
//			username = authentication.getName();
//			password = (String) authentication.getCredentials();
//			Authentication authentication2 = null;
//
//			log.info("Trying to authenticate the user :" + username);
//
//			LDAPSecuritySettings sec = userAdminManager.getLDAPSettings();
//			LDAPManager ldap = LDAPManager.getInstance();
//			ldap.setConnectionSettings(sec.getLdapServer(), sec.getManagerDN(), sec.getManagerPassword(),
//					sec.getUserSearchBase(), sec.getUserSearchFilter(), sec.getGroupSearchBase());
//			boolean isLdapEnabled = sec.isLdapEnabled();
//			User user = null;
//
//			if (isLdapEnabled) {
//				try {
//					ldap.setConnectionSettings(sec.getLdapServer(), sec.getManagerDN(), sec.getManagerPassword(),
//							sec.getUserSearchBase(), sec.getUserSearchFilter(), sec.getGroupSearchBase());
//					user = ldapLogin(username, password);
//				} catch (UserAdminException e) {
//					log.error(e.getMessage(), e);
//				}
//			} else {
//				try {
//					user = userAdminManager.getUserByName(username);
//				} catch (UserAdminException e) {
//					log.error(e.getMessage(), e);
//				}
//			}
//
//			if (user == null) {
//				auditLog.info(String.format("|%s|%s|%s|%s|%s", username,
//						Optional.ofNullable(authentication.getDetails()).orElse(""), module.toString(), "login",
//						"failed"));
//				throw new NepSecurityException(I18nManager.getText("nep.client.gui.login.unknowcredential"));
//			}
//
//			if (cache instanceof NepCacheSB) {
//				String trace = ((NepCacheSB) cache).getCacheTrace();
//				log.info(trace);
//			}
//
//			AuthenticationManager authenticationManager = isLdapEnabled ? ldapAuthenticationManager
//					: this.authenticationManager;
//			if (user.getIsGlobalAdminManager())
//				authenticationManager = this.authenticationManager;
//
//			authentication2 = authenticationManager.authenticate(authentication);
//
//			if (checkPrivilegesWhenLogin && !hasPrivileges(user, module)) {
//				auditLog.info(String.format("|%s|%s|%s|%s|%s", username,
//						Optional.ofNullable(authentication.getDetails()).orElse(""), module.toString(), "login",
//						"failed"));
//				throw new NepSecurityException(I18nManager.getText("nep.client.gui.login.notAuthorized"));
//			}
//
//			//SecurityContextHolder.getContext().setAuthentication(authentication2);
//
//			try {
//				UserEvent userEvent = new UserEvent(authentication.getName(), UAActionEnumConst.LOGIN_SUCCEEDED().toString(), null,
//						null, ModuleEnum.UA.name(), null, null, null, null);
//				userServiceDelegate.createEvent(userEvent);
//			} catch (Exception e) {
//				log.warn(e.getMessage(), e);
//			}
//
//			auditLog.info(String.format("|%s|%s|%s|%s|%s", username,
//					Optional.ofNullable(authentication.getDetails()).orElse(""), module.toString(), "login",
//					"succeeded"));
//			return NepUsernamePasswordAuthenticationToken.of(authentication2);
//		}
//		catch(Exception e) {
//			log.error(e.getMessage(),e);
//			UserEvent userEvent = new UserEvent(authentication.getName(), UAActionEnumConst.LOGIN_ATTEMPT_FAILED().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
//			userServiceDelegate.createEvent(userEvent);
//			auditLog.info(String.format("|%s|%s|%s|%s|%s", username, Optional.ofNullable(authentication.getDetails()).orElse(""),module.toString(), "login", "failed"));
//			if(e instanceof MultipleAuthenticationException)
//				throw new NepSecurityException(e.getMessage());
//			
//			String notEnoughPrivilegesMes = I18nManager.getText("nep.client.gui.login.notAuthorized");
//			if(e.getMessage() != null && e.getMessage().equals(notEnoughPrivilegesMes))
//				throw new NepSecurityException(e.getMessage());
//			
//			throw new NepSecurityException(I18nManager.getText("nep.client.gui.login.unknowcredential"));
//		}
//	}

	private boolean hasPrivileges(User user, ModuleEnum module) {
		if (user.getIsGlobalAdminManager())
			return true;

		List<String> privileges = userAdminManager.getGrantedPrivilegesForUser(user.getUsername(),
				Optional.ofNullable(module).flatMap(
						m -> Optional.of(Stream.concat(Arrays.asList(m.name()).stream(), m.getSubModuleNames().stream())
								.collect(Collectors.toList()))));
		return !privileges.isEmpty();
	}

	private User ldapLogin(String username, String password) throws UserAdminException {
		LDAPManager ldap = LDAPManager.getInstance();
		ConnectionResult isAuth = ldap.login(username, password);
		User user = null;
		user = userAdminManager.getUserByName(username); // to check if the user exist in DB

		if (isAuth == ConnectionResult.LDAP_LOGIN_SUCCESS) {
			if (user == null) {
				user = ldap.getUserByUserName(username);
				// user.setPassword("!@#$%^&*");
				user.setEnable(1);
				user.setUserType(UserTypeEnum.REGULAR_USER);
				userAdminManager.createUser(user, null);
			} else {
				/*
				 * user=ldap.getUserByUserName(username); user.setEnable(1);
				 * user.setPassword(null); userAdminManager.editUser(user);
				 */
			}
		} else if (isAuth == ConnectionResult.BAD_LDAP_CREDENTIALS) {
			if (user != null && user.getIsGlobalAdminManager() == false) {
				throw new UaBadCredentialsException("Unknown Credential");
			}
		} else {
			if (user != null && user.getIsGlobalAdminManager() == false) {
				throw new UaInternalServiceException("Please Contact Your Administrator");
			}
		}

		user = userAdminManager.getUserByName(username);
		return user;
	}

	@Override
	public void logout(String username) {
		log.warn("receive logout request for " + username);

		if (username == null)
			return;

		log.info("Logging out the user :" + username);

		silentLogout(username);
		try {
			UserEvent userEvent = new UserEvent(username, UAActionEnumConst.LOGOUT_SUCCEEDED().toString(), null, null,
					ModuleEnum.UA.name(), null, null, null, null);
			userServiceDelegate.createEvent(userEvent);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
		}

	}

	@Override
	public void silentLogout(String username) {
		if (username == null)
			return;

		cache.removeUserFromCache(username);

	}

	@Override
	public ReconnectResult reconnect(LoggedInUserInfo clientLoggedInUser) {
		ReconnectResult result = ReconnectResult.RECONNECT_FAILURE;

		if (clientLoggedInUser == null) {
			log.warn("RECONNECT user is null , could not proceed !!!");
			return result;
		}

		if (cache instanceof NepCacheSB) {
			LoggedInUserDetails cachedUser = (LoggedInUserDetails) cache
					.getUserFromCache(clientLoggedInUser.getUser().getUsername());
			if (cachedUser == null) {
				cache.putUserInCache(LoggedInUserDetails.from(clientLoggedInUser));
				result = ReconnectResult.RECONNECT_WARNING;
				log.warn("user " + clientLoggedInUser.getUser().getUsername()
						+ " is not in user cache , reconnect with warning !!!");
			} else {

				if (clientLoggedInUser.matchUUID(cachedUser)) {
					result = ReconnectResult.RECONNECT_SUCCESS;
					log.info("user " + clientLoggedInUser.getUser().getUsername() + " successfully authenticated.");
				} else {
					result = ReconnectResult.RECONNECT_DUPLICATE_AUTHENTICATION;
					log.warn("user " + clientLoggedInUser.getUser().getUsername()
							+ " not reconnected , user not matched !!!");
				}
			}
		}
		return result;
	}

	@Override
	public void synchroniseUser(String username) {
		if (username == null) {
			log.debug("Debugger received a null authentication for Synchronization");
			log.info("received " + username + " synchronization");
			return;
		}

		LoggedInUserDetails appuser = (LoggedInUserDetails) cache.getUserFromCache(username);
		if (appuser != null) {
			log.info("received " + username + " synchronization");
			appuser.setLastCheckDate(new Date());
		}

	}

	public Set<ActionEnum> getMaybeAllowedToDos(String username, ModuleEnum module) {
		return userAdminManager.getMaybeAllowedToDos(username, module);
	}

	public ModuleAccessEnum getUserRoleForModule(String username, ModuleEnum module) {
		return userAdminManager.getUserRoleForModule(username, module);
	}

	/**
	 * Should be used only from external module
	 */
	public void createUserEvent(UserEvent userEvent) {

		userEventManager.createUserEvent(userEvent);
	}

	public Set<String> getAllUsernames() {

		List<User> users = userAdminManager.getAllUsers();
		Set<String> res = new HashSet<String>();

		if (users != null)
			for (User user : users)
				res.add(user.getUsername());

		return res;
	}

	@Override
	public Set<String> getUserNamesByType(UserTypeEnum userTypeEnum) {
		Set<String> res = new HashSet<String>();
		List<User> users = userAdminManager.getAllUsers();
		if (userTypeEnum != null && users != null && users.size() > 0) {
			for (User user : users) {
				if (userTypeEnum.equals(user.getUserType())) {
					res.add(user.getUsername());
				}
			}
		}
		return res;
	}

	@Override
	public InterceptionCache getInterceptionCache(String clientSystemName) {
		return userAdminManager.getInterceptionCache(clientSystemName);
	}

	@Override
	public void updatePassword(String username, String password) {
		userAdminManager.savePassword(username, password);
	}

	public Date getServerDate() {
		return new Date();
	}

	@Override
	public User getUserByUsername(String username) {
		return userAdminManager.getUserByName(username);
	}

	@Override
	public List<Group> getAllFMGroups() {
		return userAdminManager.getGroupsByModule(ModuleEnum.FM);
	}

	@Override
	public List<Group> getGroupsByUser(String userId) {
		return userAdminManager.getUserGroups(userId);
	}

	@Override
	public List<User> getUsersByGroup(String groupId) throws UserAdminException {
		return userAdminManager.getGroupUsers(groupId);
	}

	@Override
	public List<User> getUsersByGroupName(String groupName) {
		return userAdminManager.getGroupUsersByName(groupName);
	}

	@Override
	public Group getGroupByName(String gName) {
		return userAdminManager.getGroupByName(gName);
	}

	@Override
	public List<User> getAllFMUsers() {
		return userAdminManager.getUsersByModule(ModuleEnum.FM);
	}

	@Override
	public List<UserAdditionalInfoField> getAllAdditionalInfoFields() throws UserAdminException {
		return userAdminManager.getAllAdditionalInfoFields();
	}

	@Override
	public UserPermissionCache getUserPermissionCache(User user) {
		return userAdminManager.getUserPermissionCache(user);
	}

	@Override
	public List<UserMembership> getUsersMembershipsByModule(ModuleEnum moduleEnum) {
		return userAdminManager.getUsersMembershipsByModule(moduleEnum);
	}

	@Override
	public List<UserMembership> getUsersMembershipsByModuleAndGroups(ModuleEnum moduleEnum, Set<String> groupIds) {
		return userAdminManager.getUsersMembershipsByModuleAndGroup(moduleEnum, groupIds);
	}

	@Override
	public boolean isEldapEnabled() {
		return userAdminManager.getLDAPSettings().isLdapEnabled();
	}

	@Override
	public Collection<String> getConnectedUsers() {
		return cache.getConnnectedUsers();
	}

	@Override
	public void killSession(String userName) {
		cache.removeUserFromCache(userName);
	}

	@Override
	public boolean isActionAllowed(String userName, ActionEnum action) {
		try {
			User user = getUserByUsername(userName);
			if (user == null)
				return false;
			UserPermissionCache userPermissionCache = getUserPermissionCache(user);
			return userPermissionCache.isAllowedInAnyModule(action);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
		}
		return false;
	}

	public void removeUserFromCache(String username) {
		cache.removeUserFromCache(username);
	}
}
