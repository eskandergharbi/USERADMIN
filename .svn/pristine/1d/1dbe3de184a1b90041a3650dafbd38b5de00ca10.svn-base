package com.mobinets.nep.ua.backend;

import java.util.List;
import java.util.Set;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.user.services.NepUserService;
import com.mobinets.nep.useradmin.service.UserAdminGateway;
import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.RelationshipTypeEnum;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserMembership;
import com.mobinets.toolbox.ua.UserPermissionCache;

public class UserAdminGatewayImpl implements UserAdminGateway {

	private UserAdminManager userAdminManager;
	private NepUserService userService;

	public UserAdminGatewayImpl(NepUserService userService, UserAdminManager userAdminManager) {
		this.userAdminManager = userAdminManager;
		this.userService = userService;
	}

	@Override
	public LoggedInUserInfo login(String userName, String password, ModuleEnum module) {
		if (userName != null && password != null) {
			try {
//				Authentication authentication = new UsernamePasswordAuthenticationToken(userName, password);
//				try { ((UsernamePasswordAuthenticationToken)authentication).setDetails(ClientIP);}catch(Exception e) {}
//				_attemptSilentLogout(userName);
//				authentication = userService.login(authentication, module);
//				return NepUsernamePasswordAuthenticationToken.of(authentication);
				_attemptSilentLogout(userName);
				return userService.login(userName, password, module);
			} catch (Throwable th) {
				throw new UserAdminException(th.getMessage());
			}

		}
		return null;
	}

	private void _attemptSilentLogout(String username) {
		try {
			userService.silentLogout(username);
		} catch (Exception e) {
			// ignore error
		}
	}

	@Override
	public List<Group> getGroupsByModule(ModuleEnum moduleEnum) {
		try {
			return userAdminManager.getGroupsByModule(moduleEnum);
		} catch (UserAdminException e) {
			throw new UserAdminException(e.getMessage());
		}
	}

	@Override
	public List<Group> getReportingGroups(Group group) {
		try {
			return userAdminManager.getGroupRelation(group.getId(), RelationshipTypeEnum.REPORTING_TO);
		} catch (Exception e) {
			throw new UserAdminException(e.getMessage());
		}

	}

	@Override
	public List<Group> getGroupsAssignedToUser(String userId) {
		try {
			return userService.getGroupsByUser(userId);
		} catch (Exception e) {
			throw new UserAdminException(e.getMessage());
		}

	}

	@Override
	public Group getGroupByName(String groupName) {
		try {
			return userAdminManager.getGroupByName(groupName);
		} catch (Exception e) {
			throw new UserAdminException(e.getMessage());
		}
	}

	@Override
	public List<User> getUsersMemberOfGroup(String groupId) {
		try {
			return userService.getUsersByGroup(groupId);
		} catch (Exception e) {
			throw new UserAdminException(e.getMessage());
		}

	}

	@Override
	public List<User> getUsersMemberOfGroup(String groupId, Boolean withReportedTo) {
		try {
			return userAdminManager.getGroupUsers(groupId, withReportedTo);
		} catch (Exception e) {
			throw new UserAdminException(e.getMessage());
		}
	}

	@Override
	public List<User> getUsersMemberOfGroup(List<String> groupList, Boolean withReportedTo) {
		try {
			return userAdminManager.getGroupUsers(groupList, withReportedTo);
		} catch (Exception e) {
			throw new UserAdminException(e.getMessage());
		}
	}

	@Override
	public List<User> getUsersByModule(ModuleEnum moduleEnum) {
		try {
			return userAdminManager.getUsersByModule(moduleEnum);
		} catch (Exception e) {
			throw new UserAdminException(e.getMessage());
		}
	}

	@Override
	public User getUserById(String userId) {
		try {
			return userAdminManager.getUserById(userId);
		} catch (Exception e) {
			throw new UserAdminException(e.getMessage());
		}
	}

	@Override
	public User getUserByName(String userName) {
		try {
			return userService.getUserByUsername(userName);
		} catch (Exception e) {
			throw new UserAdminException(e.getMessage());
		}

	}

	@Override
	public UserPermissionCache getUserPermissionCache(User user) {
		try {
			return userAdminManager.getUserPermissionCache(user);
		} catch (Exception e) {
			throw new UserAdminException(e.getMessage());
		}

	}

	@Override
	public List<User> getUsersByGroupName(String groupName) {
		try {
			return userService.getUsersByGroupName(groupName);
		} catch (Exception e) {
			throw new UserAdminException(e.getMessage());
		}
	}

	@Override
	public List<UserMembership> getUsersMembershipsByModule(ModuleEnum moduleEnum) {
		try {
			return userService.getUsersMembershipsByModule(moduleEnum);
		} catch (Exception e) {
			throw new UserAdminException(e.getMessage());
		}
	}

	@Override
	public List<UserMembership> getUsersMembershipsByModuleAndGroups(ModuleEnum moduleEnum, Set<String> groupIds) {
		try {
			return userService.getUsersMembershipsByModuleAndGroups(moduleEnum, groupIds);
		} catch (Exception e) {
			throw new UserAdminException(e.getMessage());
		}
	}
}