package com.mobinets.nep.useradmin.service;

import java.util.List;
import java.util.Set;

import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserMembership;
import com.mobinets.toolbox.ua.UserPermissionCache;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 */

public interface UserAdminGateway{
	
	
	LoggedInUserInfo login(String userName, String password, ModuleEnum module);
	
	List<Group> getGroupsByModule(ModuleEnum moduleEnum);
	
	List<Group> getReportingGroups(Group group);
	
	List<Group> getGroupsAssignedToUser(String userId);
	
	Group getGroupByName(String groupName);
	
	List<User> getUsersMemberOfGroup(String groupId);

	List<User> getUsersMemberOfGroup(String groupId, Boolean withReportedTo);

	List<User> getUsersMemberOfGroup(List<String> groupList, Boolean withReportedTo);

	List<User> getUsersByModule(ModuleEnum moduleEnum);	
	
	User getUserById(String userId);
	
	User getUserByName(String userName);
	
	UserPermissionCache getUserPermissionCache(User user);
	
	List<User> getUsersByGroupName(String groupName);

	List<UserMembership> getUsersMembershipsByModule(ModuleEnum moduleEnum);
	
	List<UserMembership> getUsersMembershipsByModuleAndGroups(ModuleEnum moduleEnum,Set<String> groupIds);

}
