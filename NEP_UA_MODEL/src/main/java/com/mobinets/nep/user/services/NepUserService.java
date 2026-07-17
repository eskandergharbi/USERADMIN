/**
 * 
 */
package com.mobinets.nep.user.services;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;

import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.Group;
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

/**
 * @author Administrator
 */
public interface NepUserService{
	
	
	LoggedInUserInfo login(String username, String password, ModuleEnum module);
	
	//Authentication login(Authentication authentication, ModuleEnum module);
	
	void logout(String username);
	
	//void logout(Authentication authentication);
	
	void silentLogout(String username);
	
	/** Used internally to ensure user logout without event creation and logs*/
	//void silentLogout(Authentication authentication);
	
	void synchroniseUser(String username);
	
	//void synchroniseUser(Authentication authentication);
	
	ReconnectResult reconnect(LoggedInUserInfo loggedInUser);
	
	//ReconnectResult reconnect(Authentication authentication);
	
	
	
	/**
	 * @param username the username used in login
	 * @param module the concerned module
	 * @return The actions that maybe allowed to do in this module.
	 * Certain actions are related to the selected/contextual network item
	 * So sometimes permissed sometimes not.
	 */
	Set<ActionEnum> getMaybeAllowedToDos(String username, ModuleEnum module);
	
	ModuleAccessEnum getUserRoleForModule(String username, ModuleEnum module);
	
	void createUserEvent(UserEvent userEvent);
	
	Set<String> getAllUsernames();
	
	Set<String> getUserNamesByType(UserTypeEnum  userTypeEnum);
	
	InterceptionCache getInterceptionCache(String clientSystemName);

	void updatePassword(String username, String password);
	
	Date getServerDate();
	
	User getUserByUsername(String username);
	
	List<Group> getAllFMGroups();
	
	List<User> getAllFMUsers();
	
	List<Group> getGroupsByUser(String userId);
	
	List<User> getUsersByGroup(String groupId);
	
	List<User> getUsersByGroupName(String groupName);
	
	Group getGroupByName(String gName);
	
	List<UserAdditionalInfoField> getAllAdditionalInfoFields();
	
	 UserPermissionCache getUserPermissionCache(User user);
	
	List<UserMembership> getUsersMembershipsByModule(ModuleEnum moduleEnum);

	List<UserMembership> getUsersMembershipsByModuleAndGroups(ModuleEnum moduleEnum, Set<String> groupIds);

	boolean isEldapEnabled();

	Collection<String> getConnectedUsers();
	
	void killSession(String userName);
	
	boolean isActionAllowed(String userName, ActionEnum action);
	
	void removeUserFromCache(String username);
	
}
