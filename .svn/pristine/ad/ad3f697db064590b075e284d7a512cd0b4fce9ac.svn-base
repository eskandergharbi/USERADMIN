package com.mobinets.nep.ua.backend;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.mobinets.nep.useradmin.idap.rest.HasLogger;
import com.mobinets.nep.useradmin.idap.rest.IdapGroup;
import com.mobinets.nep.useradmin.idap.rest.IdapPrivilegeMapping;
import com.mobinets.nep.useradmin.idap.rest.IdapUser;
import com.mobinets.nep.useradmin.idap.rest.IdentityAccessProviderService;
import com.mobinets.nep.useradmin.service.UserAdminGateway;
import com.mobinets.toolbox.ua.ActionMapping;
import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.User;

/**
 * @author majouz
 *
 */
public class IdentityAccessProviderUAService implements IdentityAccessProviderService , HasLogger{

	private final UserAdminGateway userAdminGateway;
	private final UserAdminManager userAdminManager;
	
	public IdentityAccessProviderUAService(UserAdminGateway userAdminGateway, UserAdminManager userAdminManager) {
		this.userAdminGateway = userAdminGateway;
		this.userAdminManager = userAdminManager;
	}
	
	@Override
	public boolean checkPassword(String userName, String password) {
		boolean authenticated = false;
		try {
//			String clientIP = null;
//			try {clientIP = InetAddress.getLocalHost().toString();}catch(Exception e){};
			//Authentication token =  userAdminGateway.login(userName, password, ModuleEnum.UA, clientIP);			
			LoggedInUserInfo userInfo = userAdminGateway.login(userName, password, ModuleEnum.UA);
			if(userInfo != null)
				authenticated = true;
		}
		catch(Throwable th) {			
			getLogger().info(th.getMessage());			 
			authenticated = false;			
		}		
		return authenticated; 
	}

	@Override
	public IdapUser getUser(String userId) {
		return Optional.ofNullable(getExceptionalUserByName(userId)).map(this::mapUserToIdapUser).orElse(null);
	}
	
	private User getExceptionalUserByName(String userName){
		
		try{
			return userAdminManager.getUserByName(userName);
		}
		catch(Exception ex){
			return null;
		}
	}

	@Override
	public List<IdapUser> getAllUsers() {		
		return userAdminManager.getAllUsers().stream().map(this::mapUserToIdapUser).collect(Collectors.toList());
	}
	
	private IdapUser mapUserToIdapUser(User user){
		IdapUser idapUser = new IdapUser();
		idapUser.setUserId(user.getUsername());
		idapUser.setFirstName(user.getUserInformation() != null ? user.getUserInformation().getFirstName() : user.getPresentableUserName());
		idapUser.setLastName(user.getUserInformation() != null ? user.getUserInformation().getLastName() : user.getPresentableUserName());
		idapUser.setEmail(user.getUserInformation() != null ? user.getUserInformation().getEmail() : null);
		return idapUser;
	}

	@Override
	public List<IdapUser> getUsersForGroup(String groupId) {
		return getExceptionalGroupUsers(groupId).stream().map(this::mapUserToIdapUser).collect(Collectors.toList());
	}
	
	private List<User> getExceptionalGroupUsers(String groupId){
		try{
			return userAdminManager.getGroupUsers(groupId).stream().distinct().collect(Collectors.toList());
		}
		catch(Exception e){
			return Collections.emptyList();
		}
	}

	@Override
	public List<IdapGroup> getAllGroups() {
		return userAdminManager.getAllGroups().stream().map(this::mapGroupToIdapGroup).collect(Collectors.toList());
	}
	
	private IdapGroup mapGroupToIdapGroup(Group group){
		return new IdapGroup(group.getId(), group.getName());
	}

	@Override
	public IdapGroup getGroup(String groupId) {
		return Optional.ofNullable(getExceptionalGroupById(groupId)).map(this::mapGroupToIdapGroup).orElse(null);
	}
	
	private Group getExceptionalGroupById(String groupId){
		
		try{
			return userAdminManager.getGroupById(groupId);
		}
		catch(Exception ex){
			return null;
		}
	}

	@Override
	public List<IdapGroup> getGroupsForUser(String userId) {
		return getExceptionalUserGroups(userId).stream().map(this::mapGroupToIdapGroup).collect(Collectors.toList());
	}
	
	private List<Group> getExceptionalUserGroups(String userId){
		try{
			return userAdminManager.getUserGroups(userId).stream().distinct().collect(Collectors.toList());
		}
		catch(Exception e){
			return Collections.emptyList();
		}
	}

	@Override
	public IdapPrivilegeMapping getPrivilege(String privilegeId, Optional<List<String>> modules) {
		ActionMapping am = userAdminManager.getActionMapping(privilegeId, modules);
		IdapPrivilegeMapping ipm = new IdapPrivilegeMapping(privilegeId);
		if (am != null) {
			if (am.getUsers() != null) {
				am.getUsers().forEach(u -> ipm.addUser(u));
			}

			if (am.getGroups() != null) {
				am.getGroups().forEach(g -> ipm.addGroup(g));
			}

		}
		return ipm;
	}
	
	@Override
	public List<String> getPrivilegesForUser(String userId, Optional<List<String>> modules) {
		return userAdminManager.getActionsForUser(userId, modules);
	}
	
	@Override
	public List<String> getPrivilegesForGroups(List<String> groups, Optional<List<String>> modules) {
		return userAdminManager.getActionsForGroups(groups, modules);
	}
	
	@Override
	public List<String> getGrantedPrivilegesForUser(String userId, Optional<List<String>> modules) {
		return userAdminManager.getGrantedPrivilegesForUser(userId, modules);
	}


}
