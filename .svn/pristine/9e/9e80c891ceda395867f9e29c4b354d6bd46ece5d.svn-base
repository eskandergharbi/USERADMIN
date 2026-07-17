package com.mobinets.nep.ua.api.rest;


import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import com.mobinets.nep.ua.api.UAService;
import com.mobinets.nep.user.services.NepUserService;
import com.mobinets.nep.user.services.PingConnectionService;
import com.mobinets.nep.useradmin.service.UserAdminGateway;
import com.mobinets.toolbox.clipboard.ImageService;
import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.Image;
import com.mobinets.toolbox.ua.InterceptionCache;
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


public class UAServiceRestImpl  implements UAService{

	@Autowired
	@Qualifier("adminUserService")
	private NepUserService nepUserService;
	@Autowired
	@Qualifier("userAdminGateway")
	private UserAdminGateway userAdminGateway;
	@Autowired
	@Qualifier("imageService")
	private ImageService imageService;
	@Autowired
	private PingConnectionService pingService;
		
	
	public void setNepUserService(NepUserService nepUserService) {
		this.nepUserService = nepUserService;
	}
	
	public void setUserAdminGateway(UserAdminGateway userAdminGateway) {
		this.userAdminGateway = userAdminGateway;
	}

	public void setImageService(ImageService imageService) {
		this.imageService = imageService;
	}

	public void setPingService(PingConnectionService pingService) {
		this.pingService = pingService;
	}


	@Override
	public LoggedInUserInfo login(String username, String password, ModuleEnum module) {
		return nepUserService.login(username, password, module);
	}

	@Override
	public void logout(String username) {
		nepUserService.logout(username);
	}

	@Override
	public void silentLogout(String username) {
		nepUserService.silentLogout(username);
	}

	@Override
	public void synchroniseUser(String username) {
		nepUserService.synchroniseUser(username);
	}

	@Override
	public ReconnectResult reconnect(LoggedInUserInfo loggedInUser) {
		return nepUserService.reconnect(loggedInUser);
	}

	@Override
	public Set<ActionEnum> getMaybeAllowedToDos(String username, ModuleEnum module) {
		return nepUserService.getMaybeAllowedToDos(username, module);
	}

	@Override
	public ModuleAccessEnum getUserRoleForModule(String username, ModuleEnum module) {
		return nepUserService.getUserRoleForModule(username, module);
	}

	@Override
	public void createUserEvent(UserEvent userEvent) {
		nepUserService.createUserEvent(userEvent);
	}

	@Override
	public Set<String> getAllUsernames() {
		return nepUserService.getAllUsernames();
	}

	@Override
	public Set<String> getUserNamesByType(UserTypeEnum userTypeEnum) {
		return nepUserService.getUserNamesByType(userTypeEnum);
	}

	@Override
	public InterceptionCache getInterceptionCache(String clientSystemName) {
		return nepUserService.getInterceptionCache(clientSystemName);
	}

	@Override
	public void updatePassword(String username, String password) {
		nepUserService.updatePassword(username, password);
	}

	@Override
	public Date getServerDate() {
		return nepUserService.getServerDate();
	}

	@Override
	public User getUserByUsername(String username) {
		return nepUserService.getUserByUsername(username);
	}

	@Override
	public List<Group> getAllFMGroups() {
		return nepUserService.getAllFMGroups();
	}

	@Override
	public List<User> getAllFMUsers() {
		return nepUserService.getAllFMUsers();
	}

	@Override
	public List<Group> getGroupsByUser(String userId) {
		return nepUserService.getGroupsByUser(userId);
	}

	@Override
	public List<User> getUsersByGroup(String groupId) {
		return nepUserService.getUsersByGroup(groupId);
	}

	@Override
	public List<User> getUsersByGroupName(String groupName) {
		return nepUserService.getUsersByGroupName(groupName);
	}

	@Override
	public Group getGroupByName(String gName) {
		return nepUserService.getGroupByName(gName);
	}

	@Override
	public List<UserAdditionalInfoField> getAllAdditionalInfoFields() {
		return nepUserService.getAllAdditionalInfoFields();
	}

	@Override
	public UserPermissionCache getUserPermissionCache(User user) {
		return nepUserService.getUserPermissionCache(user);
	}

	@Override
	public List<UserMembership> getUsersMembershipsByModule(ModuleEnum moduleEnum) {
		return nepUserService.getUsersMembershipsByModule(moduleEnum);
	}

	@Override
	public List<UserMembership> getUsersMembershipsByModuleAndGroups(ModuleEnum moduleEnum, Set<String> groupIds) {
		return nepUserService.getUsersMembershipsByModuleAndGroups(moduleEnum, groupIds);
	}

	@Override
	public boolean isEldapEnabled() {
		return nepUserService.isEldapEnabled();
	}

	@Override
	public Collection<String> getConnectedUsers() {
		return nepUserService.getConnectedUsers();
	}

	@Override
	public void killSession(String userName) {
		nepUserService.killSession(userName);
	}

	@Override
	public boolean isActionAllowed(String userName, ActionEnum action) {
		return nepUserService.isActionAllowed(userName, action);
	}

	//-- Functions from UserAdminGateway

	@Override
	public LoggedInUserInfo gatewayLogin(String userName, String password, ModuleEnum module) {
		return userAdminGateway.login(userName, password, module);
	}


	@Override
	public List<Group> gatewayGetGroupsByModule(ModuleEnum moduleEnum) {
		return userAdminGateway.getGroupsByModule(moduleEnum);
	}


	@Override
	public List<Group> gatewayGetReportingGroups(Group group) {
		return userAdminGateway.getReportingGroups(group);
	}


	@Override
	public List<Group> gatewayGetGroupsAssignedToUser(String userId) {
		return userAdminGateway.getGroupsAssignedToUser(userId);
	}


	@Override
	public Group gatewayGetGroupByName(String groupName) {
		return userAdminGateway.getGroupByName(groupName);
	}


	@Override
	public List<User> gatewayGetUsersMemberOfGroup(String groupId) {
		return userAdminGateway.getUsersMemberOfGroup(groupId);
	}


	@Override
	public List<User> gatewayGetUsersMemberOfGroup(String groupId, Boolean withReportedTo) {
		return userAdminGateway.getUsersMemberOfGroup(groupId, withReportedTo);
	}


	@Override
	public List<User> gatewayGetUsersMemberOfGroup(List<String> groupList, Boolean withReportedTo) {
		return userAdminGateway.getUsersMemberOfGroup(groupList, withReportedTo);
	}


	@Override
	public List<User> gatewayGetUsersByModule(ModuleEnum moduleEnum) {
		return userAdminGateway.getUsersByModule(moduleEnum);
	}


	@Override
	public User gatewayGetUserById(String userId) {
		return userAdminGateway.getUserById(userId);
	}


	@Override
	public User gatewayGetUserByName(String userName) {
		return userAdminGateway.getUserByName(userName);
	}


	@Override
	public UserPermissionCache gatewayGetUserPermissionCache(User user) {
		return userAdminGateway.getUserPermissionCache(user);
	}


	@Override
	public List<User> gatewayGetUsersByGroupName(String groupName) {
		return userAdminGateway.getUsersByGroupName(groupName);
	}


	@Override
	public List<UserMembership> gatewayGetUsersMembershipsByModule(ModuleEnum moduleEnum) {
		return userAdminGateway.getUsersMembershipsByModule(moduleEnum);
	}


	@Override
	public List<UserMembership> gatewayGetUsersMembershipsByModuleAndGroups(ModuleEnum moduleEnum,
			Set<String> groupIds) {
		return userAdminGateway.getUsersMembershipsByModuleAndGroups(moduleEnum, groupIds);
	}
	
	//-- Functions from ImageService
	
	@Override
	public boolean getIsImageExist(String imageId) {
		return imageService.getIsImageExist(imageId);
	}
	
	@Override
	public String uploadImage(Image image) {
		return imageService.uploadImage(image);
	}
	
	//--- INTERFCE FROM PingConnectionService
	
	@Override
	public long ping() {
		return pingService.ping();
	}
	
}
