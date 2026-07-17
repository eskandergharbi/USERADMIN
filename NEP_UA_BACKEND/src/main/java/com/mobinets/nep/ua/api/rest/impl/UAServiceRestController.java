package com.mobinets.nep.ua.api.rest.impl;


import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.mobinets.nep.ua.api.UAService;
import com.mobinets.nep.ua.api.rest.dto.LoginDtoRequest;
import com.mobinets.nep.ua.api.rest.dto.PasswordUpdateDto;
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

@RestController
@RequestMapping("/api/ua/services")

public class UAServiceRestController{
	
	private static Logger logger = LoggerFactory.getLogger(UAServiceRestController.class);
	
	@Autowired
	protected UAService uaServiceRest;
	

	@RequestMapping(value = "/login", method = RequestMethod.POST, produces = "text/plain")
	public String login(@RequestBody LoginDtoRequest request) {
	    logger.info(">> Login request is received by an API call...");
	    LoggedInUserInfo userInfo = null;
	    try {
	        userInfo = uaServiceRest.login(request.getUsername(), request.getPassword(), request.getModule());
	        if (userInfo != null) {
	            JSONObject jsonResponse = userInfo.toJson();
	            return jsonResponse.toString();
	        } else {
	            return "Login failed or user info is null";
	        }
	    } catch (Exception e) {
	        logger.error("Exception occurred while trying to login!", e);
	        return "Error occurred during login process";
	    }
	}

	@RequestMapping(value = "/logout", method = RequestMethod.GET, produces = "application/json", params = {"username"})
	public ResponseEntity<String> logout(@RequestParam String username) {
		logger.info(">> Logout request for user: "+username+" is recived by an API call...");
		
		uaServiceRest.logout(username);
		
		logger.info(">>> The user: " + username + " is logged out successfully...");
		return new ResponseEntity<>(HttpStatus.OK);
		
	}

	
	@RequestMapping(value = "/silentLogout", method = RequestMethod.GET, produces = "application/json", params = {"username"})
	public ResponseEntity<String> silentLogout(@RequestParam String username) {
		logger.info(">> Silent Logout request for user: " + username + " is recived by an API call...");
		
		uaServiceRest.silentLogout(username);
		
		logger.info(">>> The user: " + username + " is logged out successfully...");
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/synchroniseUser", method = RequestMethod.GET, produces = "application/json", params = {"username"})
	public ResponseEntity<String> synchroniseUser(@RequestParam String username) {
		logger.info(">> Synchronise user request for user: " + username + " is recived by an API call...");
		
		uaServiceRest.synchroniseUser(username);
		
		logger.info(">>> The user: " + username + " is synchronised successfully...");
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/reconnect", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<String> reconnect(@RequestBody LoggedInUserInfo loggedInUser) {
		logger.info(">> Reconnect user request for user: " + loggedInUser.getUser().getName() + " is recived by an API call...");
		
		ReconnectResult res = uaServiceRest.reconnect(loggedInUser);
		if (res != null) {
			logger.info(">>> The reconnect user responce for user: " + loggedInUser.getUser().getName() + " is ready to return to the client side...");
			 return new ResponseEntity<>(res.name(), HttpStatus.OK);
		} else {
			logger.error(">>> The reconnect user responce for user: " + loggedInUser.getUser().getName() + " is null...");
			JSONObject errorResponse = new JSONObject();
			errorResponse.put("error", ">>> The reconnect user responce for user: " + loggedInUser.getUser().getName() + " is null...");
            return new ResponseEntity<>(errorResponse.toString(), HttpStatus.EXPECTATION_FAILED);
		}

	}
	
	
	@RequestMapping(value = "/allowedToDos", method = RequestMethod.GET, produces = "application/json", params = { "username", "module" })
	 public ResponseEntity<String> getMaybeAllowedToDos(@RequestParam String username, @RequestParam ModuleEnum module) {
        logger.info(">> getMaybeAllowedToDos request for user: " + username + " is received by an API call...");

        Set<ActionEnum> actions = uaServiceRest.getMaybeAllowedToDos(username, module);

        if (!actions.isEmpty()) {
            JSONArray actionsJsonArray = new JSONArray();
            for (ActionEnum action : actions) {
                actionsJsonArray.put(action.toJson());
            }
            logger.info(">>> The getMaybeAllowedToDos response for user: " + username + " is ready to return to the client side...");
            
            return new ResponseEntity<>(actionsJsonArray.toString(), HttpStatus.OK);
        } else {
            logger.error(">>> The getMaybeAllowedToDos response for user: " + username + " is empty...");
            String errorResponse="Error: The getMaybeAllowedToDos response for user: " + username + " is empty...";
            return new ResponseEntity<>(errorResponse, HttpStatus.EXPECTATION_FAILED);
        }
        
        
    }
	
	
	@RequestMapping(value = "/userRole", method = RequestMethod.GET, produces = "application/json", params = { "username", "module" })
	public ModuleAccessEnum getUserRoleForModule(String username, ModuleEnum module) {
		logger.info(">> getUserRoleForModule request for user: " + username + " is recived by an API call...");
		
		ModuleAccessEnum moduleAccess = uaServiceRest.getUserRoleForModule(username, module);
		if (moduleAccess != null) {
			logger.info(">>> The getUserRoleForModule responce for user: " + username + " is ready to return to the client side...");
		} else {
			logger.error(">>> The getUserRoleForModule responce for user: " + username + " is null...");
		}

		return moduleAccess;
	}
				
	@RequestMapping(value = "/userEvent", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<String> createUserEvent(@RequestBody UserEvent userEvent) {
		logger.info(">> createUserEvent: " + userEvent.getId() + " is recived by an API call...");
		try {
			uaServiceRest.createUserEvent(userEvent);
			return ResponseEntity.ok("user event created successfully !");
		}catch(Exception e){
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}
	
	@RequestMapping(value = "/usernames", method = RequestMethod.GET, produces = "application/json")
	public Set<String> getAllUsernames() {
		logger.info(">> getAllUsernames request is recived by an API call...");
		
		Set<String> users = uaServiceRest.getAllUsernames();
		
		if (!users.isEmpty()) {
			logger.info(">>> The getAllUsernames responce is ready to return to the client side...");
			logger.info(">>>  " + users.size() + " user founded");
		} else {
			logger.error(">>> The getAllUsernames responce is empty...");
			logger.error(">>>  0 user founded");
		}
		return users;
	}
	
		
	@RequestMapping(value = "/usernamesByType", method = RequestMethod.GET, produces = "application/json", params = { "userTypeEnum" })
	public Set<String> getUserNamesByType(UserTypeEnum userTypeEnum) {
		logger.info(">> getUserNamesByType request is recived by an API call...");
		
		Set<String> usersByType = uaServiceRest.getUserNamesByType(userTypeEnum);

		if (!usersByType.isEmpty()) {
			logger.info(">>> The getUserNamesByType responce is ready to return to the client side...");
			logger.info(">>>  " + usersByType.size() + " user founded");
		} else {
			logger.error(">>> The getUserNamesByType responce is empty...");
			logger.error(">>>  0 user founded");
		}
		return usersByType;
	}

	
	@RequestMapping(value = "/interceptionCache", method = RequestMethod.GET, produces = "application/json", params = {"clientSystemName" })
	public InterceptionCache getInterceptionCache(String clientSystemName) {
		logger.info(">> getInterceptionCache request of clientSystemName: "+clientSystemName+" is recived by an API call...");
		InterceptionCache interceptionCache = uaServiceRest.getInterceptionCache(clientSystemName);
		
		if (interceptionCache != null) {
			logger.info(">>> The getInterceptionCache responce is ready to return to the client side...");
		} else {
			logger.error(">>> The getInterceptionCache responce is null...");
		}
		return interceptionCache;
	}

	
	@RequestMapping(value = "/updatePassword", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<String> updatePassword(@RequestBody PasswordUpdateDto request) {

	    logger.info("Received updatePassword request for username: " + request.getUsername());

	    try {
	        uaServiceRest.updatePassword(request.getUsername(), request.getPassword());
	        logger.info("Password updated successfully for user: " + request.getUsername());
	        return ResponseEntity.ok("Password updated successfully for user: " + request.getUsername());
	    } catch (Exception e) {
	        logger.error("Error updating password for user: " + request.getUsername(), e);
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to update password for user: " + request.getUsername());
	    }
	}

	
	@RequestMapping(value = "/serverDate", method = RequestMethod.GET, produces = "application/json")
	public Date getServerDate() {
		logger.info(">> getServerDate request is recived by an API call...");
		Date serverDate = uaServiceRest.getServerDate();
		
		if (serverDate != null) {
			logger.info(">>> The getServerDate responce is ready to return to the client side...");
			logger.info(">>> The server date is: "+ serverDate);

		} else {
			logger.error(">>> The getServerDate responce is null...");
		}
		return serverDate;
	}
	
	
	@RequestMapping(value = "/user/{username}", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<String> getUserByUsername(@PathVariable String username) {
		logger.info(">> getUserByUsername for user: " + username +" request is recived by an API call...");
		User user = uaServiceRest.getUserByUsername(username);
		
		HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        if (user != null) {
            logger.info(">>> The getUserByUsername object is ready to return to the client side...");
            JSONObject jsonResponse = user.toJson();
            return new ResponseEntity<>(jsonResponse.toString(), headers, HttpStatus.OK);
        } else {
            logger.error(">>> The getUserByUsername object is null...");
            JSONObject errorResponse = new JSONObject();
            errorResponse.put("error", "Invalid username.");
            return new ResponseEntity<>(errorResponse.toString(), headers, HttpStatus.UNAUTHORIZED);
        }
		
	}

	
	@RequestMapping(value = "/allFmGroups", method = RequestMethod.GET, produces = "application/json")
	public List<Group> getAllFMGroups() {
		logger.info(">> getAllFMGroups request is recived by an API call...");

		List<Group> groups = uaServiceRest.getAllFMGroups();

		if (!groups.isEmpty()) {
			logger.info(">>> The getAllFMGroups responce is ready to return to the client side...");
			logger.info(">>> " + groups.size() + " group founded");
		} else {
			logger.error(">>> The getAllFMGroups responce is empty...");
		}
		return groups;

	}

	
	@RequestMapping(value = "/fm_users", method = RequestMethod.GET, produces = "application/json")
	public List<User> getAllFMUsers() {
		logger.info(">> getAllFMUsers request is recived by an API call...");
		List<User> users =  uaServiceRest.getAllFMUsers();
		
		if (!users.isEmpty()) {
			logger.info(">>> The getAllFMUsers responce is ready to return to the client side...");
			logger.info(">>> " + users.size() + " group founded");
		} else {
			logger.error(">>> The getAllFMUsers responce is empty...");
		}
		return users;
		
	}

	
	@RequestMapping(value = "/groups", method = RequestMethod.GET, produces = "application/json", params = {"userId"})
	public List<Group> getGroupsByUser(@RequestParam String userId) {
		logger.info(">> getGroupsByUser request is recived by an API call...");
		List<Group> groupByUser =  uaServiceRest.getGroupsByUser(userId);

		if (!groupByUser.isEmpty()) {
			logger.info(">>> The getGroupsByUser responce is ready to return to the client side...");
			logger.info(">>> " + groupByUser.size() + " group founded");
		} else {
			logger.error(">>> The getGroupsByUser responce is empty...");
		}
		return groupByUser;
		
	}

	
	@RequestMapping(value = "/users/groups", method = RequestMethod.GET, produces = "application/json", params = {"groupID"})
	public List<User> getUsersByGroup(@RequestParam String groupID) {
		logger.info(">> getUsersByGroup request is recived by an API call...");

		List<User> userByGroup = uaServiceRest.getUsersByGroup(groupID);

		if (!userByGroup.isEmpty()) {
			logger.info(">>> The getUsersByGroup responce is ready to return to the client side...");
			logger.info(">>> " + userByGroup.size() + " group founded");
		} else {
			logger.error(">>> The getUsersByGroup responce is empty...");
		}
		return userByGroup;
		
	}

	
	@RequestMapping(value = "/users/groups", method = RequestMethod.GET, produces = "application/json", params = {"groupName"})
	public List<User> getUsersByGroupName(@RequestParam String groupName) {
		logger.info(">> getUsersByGroup request is recived by an API call...");
		
		List<User> usersByGroup  = uaServiceRest.getUsersByGroupName(groupName);
		
		if (!usersByGroup.isEmpty()) {
			logger.info(">>> The getUsersByGroup responce is ready to return to the client side...");
			logger.info(">>> " + usersByGroup.size() + " group founded");
		} else {
			logger.error(">>> The getUsersByGroup responce is empty...");
		}
		return usersByGroup;
	}

	
	@RequestMapping(value = "/group", method = RequestMethod.GET, produces = "application/json", params = {"groupName"})
	public Group getGroupByName(@RequestParam String groupName) {
		logger.info(">> getGroupByName request is recived by an API call...");
		
		Group groupByName =  uaServiceRest.getGroupByName(groupName);
		
		if (groupByName != null) {
			logger.info(">>> The getUsersByGroup responce is ready to return to the client side...");
		} else {
			logger.error(">>> The getUsersByGroup responce is null...");
		}
		return groupByName;
	}

	
	
	@RequestMapping(value = "/additionalInfoFields", method = RequestMethod.GET, produces = "application/json")
	public List<UserAdditionalInfoField> getAllAdditionalInfoFields() {
		logger.info(">> getAllAdditionalInfoFields request is recived by an API call...");
		List<UserAdditionalInfoField> userAdditionalInfoField =  uaServiceRest.getAllAdditionalInfoFields();
		
		if (!userAdditionalInfoField.isEmpty()) {
			logger.info(">>> The getUsersByGroup responce is ready to return to the client side...");
			logger.info(">>> " + userAdditionalInfoField.size() + " item founded");
		} else {
			logger.error(">>> The getAllAdditionalInfoFields responce is empty...");
		}
		return userAdditionalInfoField;
	}
	
	
	@RequestMapping(value = "/userPermissionCache", method = RequestMethod.GET, produces = "text/plain" , params = {"username"})
	public String getUserPermissionCachebyUserName(@RequestParam String username) {
		logger.info(">> getUserPermissionCache request for user: "+ username +" is recived by an API call...");
		
		User user = uaServiceRest.getUserByUsername(username);
		UserPermissionCache userCahce = uaServiceRest.getUserPermissionCache(user);
		
		if (userCahce != null) {
			logger.info(">>> The getUserPermissionCache responce is ready to return to the client side...");
			JSONObject jsonResponse = userCahce.toJson();
            return jsonResponse.toString();
		} else {
			logger.error(">>> The getUserPermissionCache responce is null...");
			  JSONObject errorResponse = new JSONObject();
	            errorResponse.put("error", "Invalid username.");
	            return "Erro when try to get user permission cache";
	        }
	}

	@RequestMapping(value = "/userMemberships", method = RequestMethod.GET, produces = "application/json", params = {"moduleEnum"})
	public List<UserMembership> getUsersMembershipsByModule(@RequestParam ModuleEnum moduleEnum) {
		logger.info(">> getUsersMembershipsByModule request for module: "+ moduleEnum.name() +" is recived by an API call...");
		List<UserMembership> userMembership =  uaServiceRest.getUsersMembershipsByModule(moduleEnum);
		
		if (!userMembership.isEmpty()) {
			logger.info(">>> The getUsersMembershipsByModule responce is ready to return to the client side...");
			logger.info(">>> " + userMembership.size() + " founded");
		} else {
			logger.error(">>> The getUsersMembershipsByModule responce is empty...");
		}
		return userMembership;
	}

	
	@RequestMapping(value = "/userMemberships/groups", method = RequestMethod.GET, produces = "application/json", params = {"moduleEnum"})
	public List<UserMembership> getUsersMembershipsByModuleAndGroups(@RequestParam ModuleEnum moduleEnum, @RequestBody Set<String> groupIds) {
		logger.info(">> getUsersMembershipsByModuleAndGroups request for module: "+ moduleEnum.name() +" is recived by an API call...");
		List<UserMembership> userMembership =  uaServiceRest.getUsersMembershipsByModuleAndGroups(moduleEnum, groupIds);
		
		if (!userMembership.isEmpty()) {
			logger.info(">>> The getUsersMembershipsByModuleAndGroups responce is ready to return to the client side...");
			logger.info(">>> " + userMembership.size() + " founded");
		} else {
			logger.error(">>> The getUsersMembershipsByModuleAndGroups responce is empty...");
		}
		return userMembership;
		
	}

	
	@RequestMapping(value = "/isEldapEnabled", method = RequestMethod.GET, produces = "application/json")
	public boolean isEldapEnabled() {
		logger.info(">> isEldapEnabled request is recived by an API call...");
		boolean isEnable = uaServiceRest.isEldapEnabled();

		if (isEnable)
			logger.info(">>> The isEldapEnabled responce is true and ready to return to the client side...");
		else
			logger.info(">>> The isEldapEnabled responce is false and ready to return to the client side...");
		return isEnable;
	}

	
	@RequestMapping(value = "/connectedUsers", method = RequestMethod.GET, produces = "application/json")
	public Collection<String> getConnectedUsers() {
		logger.info(">> getConnectedUsers request is recived by an API call...");

		Collection<String> connectedUsers = uaServiceRest.getConnectedUsers();
		if (!connectedUsers.isEmpty()) {
			logger.info(">>> The getConnectedUsers responce is ready to return to the client side...");
			logger.info(">>> " + connectedUsers.size() + " founded");
		} else {
			logger.error(">>> The getConnectedUsers responce is empty...");
		}
		return connectedUsers;

	}

	
	@RequestMapping(value = "/killSession", method = RequestMethod.DELETE, produces = "application/json", params = {"userName"})
	public void killSession(@RequestParam String userName) {
		logger.info(">> killSession for user: "+ userName +" request is recived by an API call...");
		uaServiceRest.killSession(userName);
		logger.info(">>> The killSession request for: "+ userName +" has been done Successfully...");
	}

	
	@RequestMapping(value = "/isActionAllowed", method = RequestMethod.GET, produces = "application/json", params = {"userName" })
	public boolean isActionAllowed(@RequestParam String userName, @RequestBody ActionEnum action) {
		logger.info(">> isActionAllowed request is recived by an API call...");
		boolean isActionAllowed = uaServiceRest.isActionAllowed(userName, action);

		if (isActionAllowed) {
			logger.info(">>> The isActionAllowed responce is true and ready to return to the client side...");
			logger.info(">>> The action " + action.getActionName() + " for the user: " + userName + " is allowed");

		} else {
			logger.info(">>> The isActionAllowed responce is false and ready to return to the client side...");
			logger.info(">>> The action " + action.getActionName() + " for the user: " + userName + " is not allowed");
		}
		return isActionAllowed;
	}

	
	@RequestMapping(value = "/gatewayLogin", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<String> gatewayLogin(@RequestBody LoginDtoRequest request) {
		logger.info(">> Login request is received by an API call...");
        LoggedInUserInfo userInfo = null;
        try {
        	if(request.getUsername() != null && request.getPassword()!=null) {
        		userInfo = uaServiceRest.login(request.getUsername(), request.getPassword(),request.getModule());
        	}else {
        		logger.error(">>> The LoggedInUserInfo object is null...");
            	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        	}
            if (userInfo != null) {
                logger.info(">>> The LoggedInUserInfo object is ready to return to the client side...");
                JSONObject jsonResponse = userInfo.toJson();
                return  new ResponseEntity<>(jsonResponse.toString(), HttpStatus.OK);
            }else {
                logger.error("return non successful response !");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
            }
        }catch(Exception e) {
        	logger.error("Exception occurred while try to login !");
        	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
	}

	
	@RequestMapping(value = "/gateway/groupsByModule", method = RequestMethod.GET, produces = "application/json", params = {"moduleEnum"})
	public List<Group> gatewayGetGroupsByModule(@RequestParam ModuleEnum moduleEnum) {
		logger.info(">>>>>>> gatewayGetGroupsByModule for "+ moduleEnum +" module request is recived by an API call...");

		List<Group> gatewayGetGroupsByModule = uaServiceRest.gatewayGetGroupsByModule(moduleEnum);
		if (!gatewayGetGroupsByModule.isEmpty()) {
			logger.info(">>>>>>> The gatewayGetGroupsByModule for "+ moduleEnum +" module responce is ready to return to the client side...");
			logger.info(">>>>>>> " + gatewayGetGroupsByModule.size() + " founded");
		} else {
			logger.error(">>>>>>> The gatewayGetGroupsByModule responce is empty...");
		}
		return gatewayGetGroupsByModule;
	}

	
	@RequestMapping(value = "/gateway/reportingGroups", method = RequestMethod.GET, produces = "application/json")
	public List<Group> gatewayGetReportingGroups(@RequestBody Group group) {
		logger.info(">> gatewayGetReportingGroups for "+ group.getName() +" group request is recived by an API call...");

		List<Group> gatewayGetReportingGroups =uaServiceRest.gatewayGetReportingGroups(group);
		if (!gatewayGetReportingGroups.isEmpty()) {
			logger.info(">>> The gatewayGetReportingGroups for "+ group +" group responce is ready to return to the client side...");
			logger.info(">>> " + gatewayGetReportingGroups.size() + " founded");
		} else {
			logger.error(">>> The gatewayGetReportingGroups responce is empty...");
		}
		return gatewayGetReportingGroups;
	}

	
	@RequestMapping(value = "/gateway/groupsAssignedToUser", method = RequestMethod.GET, produces = "application/json", params = {"userId" })
	public List<Group> gatewayGetGroupsAssignedToUser(@RequestParam String userId) {
		logger.info(">> gatewayGetGroupsAssignedToUser for " + userId + " user id request is recived by an API call...");

		List<Group> gatewayGetGroupsAssignedToUser = uaServiceRest.gatewayGetGroupsAssignedToUser(userId);
		if (!gatewayGetGroupsAssignedToUser.isEmpty()) {
			logger.info(">>> The gatewayGetReportingGroups for " + userId+ " user id responce is ready to return to the client side...");
			logger.info(">>> " + gatewayGetGroupsAssignedToUser.size() + " founded");
		} else {
			logger.error(">>> The gatewayGetReportingGroups responce is empty...");
		}
		return gatewayGetGroupsAssignedToUser;
	}

	
	@RequestMapping(value = "/gateway/groupByName", method = RequestMethod.GET, produces = "application/json", params = {"groupName"})
	public Group gatewayGetGroupByName(@RequestParam String groupName) {
		logger.info(">> gatewayGetGroupByName for group name: " + groupName + " request is recived by an API call...");

		Group group = uaServiceRest.gatewayGetGroupByName(groupName);

		if (group != null) {
			logger.info(">>> The gatewayGetGroupByName responce is ready to return to the client side...");
		} else {
			logger.error(">>> The gatewayGetGroupByName responce is null...");
		}
		return group;
	}

	
	@RequestMapping(value = "/gateway/usersMemberOfGroup", method = RequestMethod.GET, produces = "application/json", params = {"groupId"})
	public List<User> gatewayGetUsersMemberOfGroup(@RequestParam String groupId) {
		logger.info(">> gatewayGetUsersMemberOfGroup for group id: " + groupId + " request is recived by an API call...");
		
		List<User> users =  uaServiceRest.gatewayGetUsersMemberOfGroup(groupId);
		if (!users.isEmpty()) {
			logger.info(">>> The gatewayGetReportingGroups for group id: " + groupId+ " responce is ready to return to the client side...");
			logger.info(">>> " + users.size() + " founded");
		} else {
			logger.error(">>> The gatewayGetReportingGroups responce is empty...");
		}
		return users;
	}

	
	@RequestMapping(value = "/gateway/usersMemberOfGroupWithReportedTo", method = RequestMethod.GET, produces = "application/json", params = {"groupId", "withReportedTo"})
	public List<User> gatewayGetUsersMemberOfGroup(@RequestParam String groupId, @RequestParam Boolean withReportedTo) {
		logger.info(">> The gatewayGetUsersMemberOfGroup for group id: " + groupId + " request is recived by an API call...");

		List<User> users = uaServiceRest.gatewayGetUsersMemberOfGroup(groupId, withReportedTo);
		if (!users.isEmpty()) {
			logger.info(">>> The gatewayGetUsersMemberOfGroup for group id: " + groupId + " responce is ready to return to the client side...");
			logger.info(">>> " + users.size() + " founded");
		} else {
			logger.error(">>> The gatewayGetUsersMemberOfGroup responce is empty...");
		}
		return users;

	}

	
	@RequestMapping(value = "/gateway/usersMemberOfMultipleGroups", method = RequestMethod.GET, produces = "application/json", params = {"withReportedTo"})
	public List<User> gatewayGetUsersMemberOfGroup(@RequestBody List<String> groupList, @RequestParam Boolean withReportedTo) {
		logger.info(">> The gatewayGetUsersMemberOfGroup for group list request is recived by an API call...");
		
		List<User> users = uaServiceRest.gatewayGetUsersMemberOfGroup(groupList, withReportedTo);
		if (!users.isEmpty()) {
			logger.info(">>> The gatewayGetUsersMemberOfGroup for group list responce is ready to return to the client side...");
			logger.info(">>> " + users.size() + " founded");
		} else {
			logger.error(">>> The gatewayGetUsersMemberOfGroup responce is empty...");
		}
		return users;
	}

	
	@RequestMapping(value = "/gateway/usersByModule", method = RequestMethod.GET, produces = "application/json", params = {"moduleEnum"})
	public List<User> gatewayGetUsersByModule(@RequestParam ModuleEnum moduleEnum) {
		logger.info(">> The gatewayGetUsersByModule for moduleEnum: " + moduleEnum + " request is recived by an API call...");
		
		List<User> users = uaServiceRest.gatewayGetUsersByModule(moduleEnum);
		if (!users.isEmpty()) {
			logger.info(">>> The gatewayGetUsersByModule for moduleEnum: " + moduleEnum + " responce is ready to return to the client side...");
			logger.info(">>> " + users.size() + " founded");
		} else {
			logger.error(">>> The gatewayGetUsersByModule responce is empty...");
		}
		return users;
	}

	
	@RequestMapping(value = "/gateway/userById", method = RequestMethod.GET, produces = "application/json", params = {"userId"})
	public ResponseEntity<String> gatewayGetUserById(@RequestParam String userId) {
		logger.info(">> The gatewayGetUserById for user: " + userId + " request is recived by an API call...");
		User user = uaServiceRest.gatewayGetUserById(userId);
		JSONObject jsonResponse = user.toJson();
		if (jsonResponse != null) {
			logger.info(">>> The gatewayGetUserById " + userId + " responce is ready to return to the client side...");
		} else {
			logger.error(">>> The gatewayGetUserById responce is null...");
		}
		return ResponseEntity.ok(jsonResponse.toString());
	}

	
	@RequestMapping(value = "/gateway/userByName", method = RequestMethod.GET, produces = "application/json", params = {"userName"})
	public User gatewayGetUserByName(@RequestParam String userName) {
		logger.info(">> The gatewayGetUserByName for user: " + userName + " request is recived by an API call...");
		User user = uaServiceRest.gatewayGetUserByName(userName);

		if (user != null) {
			logger.info(">>> The gatewayGetUserByName " + userName + " responce is ready to return to the client side...");
		} else {
			logger.error(">>> The gatewayGetUserByName responce is null...");
		}
		return user;
	}

	
	@RequestMapping(value = "/gateway/userPermissionCache", method = RequestMethod.POST, produces = "application/json")
	public UserPermissionCache gatewayGetUserPermissionCache(@RequestBody User user) {
		
		logger.info(">> The gatewayGetUserPermissionCache for user: " + user.getName() + " request is recived by an API call...");
		UserPermissionCache userPermission = uaServiceRest.gatewayGetUserPermissionCache(user);

		if (userPermission != null) {
			logger.info(">>> The gatewayGetUserPermissionCache " + user.getName() + " responce is ready to return to the client side...");
		} else {
			logger.error(">>> The gatewayGetUserPermissionCache responce is null...");
		}
		return userPermission;
	}

	
	@RequestMapping(value = "/gateway/usersByGroupName", method = RequestMethod.GET, produces = "application/json", params = {"groupName"})
	public List<User> gatewayGetUsersByGroupName(@RequestParam String groupName) {
		logger.info(">> The gatewayGetUsersByGroupName for group name: " + groupName + " request is recived by an API call...");

		List<User> users = uaServiceRest.gatewayGetUsersByGroupName(groupName);
		if (!users.isEmpty()) {
			logger.info(">>> The gatewayGetUsersByGroupName for group name: : " + groupName + " responce is ready to return to the client side...");
			logger.info(">>> " + users.size() + " founded");
		} else {
			logger.error(">>> The gatewayGetUsersByGroupName responce is empty...");
		}
		return users;
	}

	
	@RequestMapping(value = "/gateway/usersMembershipsByModule", method = RequestMethod.GET, produces = "application/json", params = {"moduleEnum"})
	public List<UserMembership> gatewayGetUsersMembershipsByModule(@RequestParam ModuleEnum moduleEnum) {
		logger.info(">> The gatewayGetUsersMembershipsByModule for module name: " + moduleEnum + "  request is recived by an API call...");

		List<UserMembership> userMembership = uaServiceRest.gatewayGetUsersMembershipsByModule(moduleEnum);
		if (!userMembership.isEmpty()) {
			logger.info(">>> The gatewayGetUsersMembershipsByModule for module name: : " + moduleEnum + " responce is ready to return to the client side...");
			logger.info(">>> " + userMembership.size() + " founded");
		} else {
			logger.error(">>> The gatewayGetUsersMembershipsByModule responce is empty...");
		}
		return userMembership;
	}

	
	@RequestMapping(value = "/gateway/usersMembershipsByModuleAndGroups", method = RequestMethod.GET, produces = "application/json")
	public List<UserMembership> gatewayGetUsersMembershipsByModuleAndGroups(@RequestParam ModuleEnum moduleEnum, @RequestBody Set<String> groupIds) {
		logger.info(">> The gatewayGetUsersMembershipsByModuleAndGroups for module name: " + moduleEnum + "  request is recived by an API call...");

		List<UserMembership> userMembership = uaServiceRest.gatewayGetUsersMembershipsByModuleAndGroups(moduleEnum, groupIds);
		if (!userMembership.isEmpty()) {
			logger.info(">>> The gatewayGetUsersMembershipsByModuleAndGroups for module name: : " + moduleEnum + " responce is ready to return to the client side...");
			logger.info(">>> " + userMembership.size() + " founded");
		} else {
			logger.error(">>> The gatewayGetUsersMembershipsByModuleAndGroups responce is empty...");
		}
		return userMembership;
	}

	
	@RequestMapping(value = "/isImageExist", method = RequestMethod.GET, produces = "application/json", params = {"imageId"})
	public boolean getIsImageExist(@RequestParam String imageId) {
		logger.info(">> getIsImageExist request is recived by an API call...");
		boolean isImageExist = uaServiceRest.getIsImageExist(imageId);

		if (isImageExist)
			logger.info(">>> The getIsImageExist responce is true and ready to return to the client side...");
		else
			logger.info(">>> The getIsImageExist responce is false and ready to return to the client side...");
		return isImageExist;
	}

	
	@RequestMapping(value = "/uploadImage", method = RequestMethod.POST, produces = "application/json")
	public String uploadImage(@RequestParam Image image) {
		logger.info(">> The uploadImage request is recived by an API call...");
		String img = uaServiceRest.uploadImage(image);
		if (img== null) 
			logger.info(">>> The uploadImage responce is ready to return to the client side...");
			else 
			logger.error(">>> The uploadImage responce is null...");
		
		return img;
		
	}

	
	@RequestMapping(value = "/ping", method = RequestMethod.GET, produces = "application/json")
	public long ping() {
		logger.info(">> The ping request is recived by an API call...");
		
		long ping = uaServiceRest.ping();
		if (ping == 0) 
			logger.info(">>> The ping responce is ready to return to the client side...");
			else 
			logger.error(">>> The ping responce is null...");
		
		return ping;
		
	}	
	
}
