package com.mobinets.nep.ua.backend;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.toolbox.ua.Action;
import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.ActionFilter;
import com.mobinets.toolbox.ua.ActionGroup;
import com.mobinets.toolbox.ua.ActionMapping;
import com.mobinets.toolbox.ua.FPackage;
import com.mobinets.toolbox.ua.Feature;
import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.GroupRelationship;
import com.mobinets.toolbox.ua.Image;
import com.mobinets.toolbox.ua.InterceptionCache;
import com.mobinets.toolbox.ua.LDAPSecuritySettings;
import com.mobinets.toolbox.ua.LightAction;
import com.mobinets.toolbox.ua.ModuleAccessEnum;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.Performed;
import com.mobinets.toolbox.ua.Performer;
import com.mobinets.toolbox.ua.PermissionItem;
import com.mobinets.toolbox.ua.PermissionItemType;
import com.mobinets.toolbox.ua.PermissionRule;
import com.mobinets.toolbox.ua.RelationshipTypeEnum;
import com.mobinets.toolbox.ua.Topic;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserAdditionalInfo;
import com.mobinets.toolbox.ua.UserAdditionalInfoField;
import com.mobinets.toolbox.ua.UserEvent;
import com.mobinets.toolbox.ua.UserEventFilter;
import com.mobinets.toolbox.ua.UserMembership;
import com.mobinets.toolbox.ua.UserPermissionCache;


/** @author labidar */

public interface UserAdminManager
{

	int LOGIN_SUCCESS = 0;
	int LOGIN_FAILED = -1;

	/**********************************************************************/
	/**************** USER MANIPULATION APIS ******************************/
	/**********************************************************************/
	
	public ActionMapping getActionMapping(String actionId, Optional<List<String>> modules);
	
	/**return only specific user associated privileges without inherited from groups*/
	public List<String> getActionsForUser(String userId, Optional<List<String>> modules);
	
	public List<String> getActionsForGroups(List<String> groups, Optional<List<String>> modules);
	
	/** return specific and groups inherited user privileges */ 
	public List<String> getGrantedPrivilegesForUser(String userId, Optional<List<String>> modules);
	
	public List<User> getAllUsers();

	public User getUserById(String userId) throws UserAdminException;

	public User getUserByName(String userName) throws UserAdminException;

	public void createUser(User user, String changedBy) throws UserAdminException;
	
	public void createCustomerAdminUser(User user,String changedBy) throws UserAdminException;

	public void deleteUser(User user, String changedBy);

	public void editUser(User user,String changedBy) throws UserAdminException;

	public void addUserToGroup(String userId, String groupId,String changedBy) throws UserAdminException;

	void addUserToGroups(String userId, List<String> groupIds, String changedBy) throws UserAdminException;

	public void removeUserFromGroup(String userId, String groupId,String changedBy) throws UserAdminException;

	public List<Group> getUserGroups(String userId) throws UserAdminException;

	public List<Group> getNonUserGroups(String userId) throws UserAdminException;
	
	public List<User> getUsersByModule(ModuleEnum moduleEnum) throws UserAdminException;
	
	public List<UserAdditionalInfoField> getAllAdditionalInfoFields() throws UserAdminException;
	
	public List<UserMembership> getUsersMembershipsByModule(ModuleEnum moduleEnum)throws UserAdminException;
	
	public List<UserMembership> getUsersMembershipsByModuleAndGroup(ModuleEnum moduleEnum,Set<String> groupIds)throws UserAdminException;

	
	public void saveAdditionalInfos(List<UserAdditionalInfo> listOfAdditionalInfo, String username,String changedBy) throws UserAdminException;
	
	public void saveAsCustomerAdmin(User user, String changedBy) throws UserAdminException;

	public void saveAsRegularUser(User user, String changedBy)throws UserAdminException;

	/**********************************************************************/
	/**************** GROUP MANIPULATION APIS *****************************/
	/**********************************************************************/
	public List<Group> getAllGroups();

	public Group getGroupById(String groupId) throws UserAdminException;

	public Group getGroupByName(String groupName);

	public void createGroup(Group group, String changedBy) throws UserAdminException;

	public void deleteGroup(Group group,String changedBy);

	public void editGroup(Group group,String changedBy) throws UserAdminException;

	public List<User> getGroupUsers(String groupId) throws UserAdminException;
	
	public List<User> getGroupUsersByName(String groupName) throws UserAdminException;

	public List<User> getGroupUsers(String groupId, Boolean withReportedTo) throws UserAdminException;

	public List<User> getGroupUsers(List<String> groupList, Boolean withReportedTo) throws UserAdminException;

	public List<User> getNonGroupUsers(String groupId) throws UserAdminException;
	
	public void createGroupRelationship(GroupRelationship groupRelationship, String changedBy) throws UserAdminException;
	
	public void deleteAllGroupRelationships(String changedBy) throws UserAdminException;
	/**
	 * Return all groups that are related to input group based on the relationship type.
	 * Ex.
	 * input group: G1, relationship type: REPORTING_TO.
	 * result will be: all groups that are reporting to input groups.
	 * @param group: 
	 * @param relationshipType
	 * @return: null if no relation found
	 * @throws UserAdminException
	 */
	public List<Group> getGroupRelation(String groupId, RelationshipTypeEnum relationshipType) throws UserAdminException;
	
	public List<GroupRelationship> getAllGroupRelationships(RelationshipTypeEnum relationshipType) throws UserAdminException;
	
	public List<Group> getGroupsByModule(ModuleEnum moduleEnum) throws UserAdminException;

	/**********************************************************************/
	/**************** ACTION MANIPULATION APIS ****************************/
	/**********************************************************************/
	public List<LightAction> getLightActions();
	
	public List<Action> getAllActions();

	public Action getActionById(String actionId);
	
	public Action getActionByName(String actionName);

	public void editAction(Action action,String changedBy) throws UserAdminException;

	public void editActionEnableStatus(String actionId,boolean isEnabled,String changedBy) throws UserAdminException;
	
	public void editActionsEnableStatus(Set<String> actionIds,boolean isEnabled,String changedBy) throws UserAdminException;

	public void addActionToActionCategory(Set<String> actionIds, String actionCategoryId,String changedBy) throws UserAdminException;

	public void removeActionFromActionCategory(String actionId, String actionCategoryId,String changedBy) throws UserAdminException;
	
	public void removeActionsFromActionCategory(Set<String> actionsIds, String actionCategoryId,String changedBy) throws UserAdminException;

	public List<Action> getActions(ActionFilter actionFilter) throws UserAdminException;

	public List<Action> getUncategorizedActions() throws UserAdminException;

	public List<Action> getActionsContainPartOfString(String act, ActionFilter actionFilter) throws UserAdminException;

	/**********************************************************************/
	/**************** ACTION_GROUP MANIPULATION APIS ****************************/
	/**********************************************************************/
	public List<ActionGroup> getAllActionGroups();

	public ActionGroup getActionGroupByName(String actionGroupName) throws UserAdminException;

	public ActionGroup getActionGroupById(String actionGroupId) throws UserAdminException;

	public ActionGroup addActionCategory(String actionCategoryName,String changedBy) throws UserAdminException;

	public void deleteActionCategory(String actionCategoryId,String changedBy);

	//public ActionGroup addActionPackage(String actionPackageName) throws UserAdminException;

	//public void deleteActionPackage(String actionPackageId);

	/**********************************************************************/
	/**************** PERMISSION MANIPULATION APIS ************************/
	/**********************************************************************/
	public void addPermissionRule(PermissionRule permissionRule) throws UserAdminException;
	
	public void addPermissionRule(List<PermissionRule> permissionRule,String changedBy) throws UserAdminException;

	public void deletePermissionRule(List<PermissionRule> permissionRule,String changedBy);
	
	public void deletePermissionRule(PermissionRule permissionRule);

	public List<Performed> getSupportedToDos(ModuleEnum moduleEnum, PermissionItemType itemType, boolean detailedActions) throws UserAdminException;

	public List<PermissionRule> getPermissionRules(Performer performer, ModuleEnum moduleEnum, PermissionItem itemType);

	public List<Performed> getAllowedToDos(Performer performer, ModuleEnum moduleEnum, PermissionItem item) throws UserAdminException;

	public List<Performed> getAllowedToDosComingFromGroups(User user, ModuleEnum moduleEnum, PermissionItem itemType);

	public void addAdminAccessRole(Performer performer, ModuleEnum moduleEnum,String changedBy);

	public void deleteAdminAccessRole(Performer performer, ModuleEnum moduleEnum,String changedBy);

	public ModuleAccessEnum getAccessRole(Performer performer, ModuleEnum moduleEnum) throws UserAdminException;

	public boolean getRuleAdminComingFromGroup(User user, ModuleEnum moduleEnum);

	public UserPermissionCache getUserPermissionCache(User user)throws UserAdminException;
	
	public List<Performed> getAllowedToDosComingFromDeducedGroups(Group group, ModuleEnum moduleEnum, PermissionItem perItem);
	
	public boolean getRuleAdminComingFromDeducedGroup(Group group, ModuleEnum moduleEnum);

	/** @param username
	 *            the username used in login
	 * @param module
	 *            the concerned module
	 * @return The actions that maybe allowed to do in this module.
	 *         Certain actions are related to the selected/contextual network item
	 *         So sometimes permissed sometimes not. */
	public Set<ActionEnum> getMaybeAllowedToDos(String username, ModuleEnum module);

	public ModuleAccessEnum getUserRoleForModule(String username, ModuleEnum module);
	/**
	 * this method check if there is any related action for the input permissionItemType.
	 * if one relation at least is found it will return true else returns false 
	 * @param permissionItemType
	 */
	public boolean getHasRelatedActions(PermissionItemType permissionItemType);

	/**********************************************************************/
	/**************** REGISTRED USER EVENT APIS ***************************/
	/**********************************************************************/

	public List<UserEvent> getUserEvents(UserEventFilter filter) throws UserAdminException;

	/**********************************************************************/
	/**************** Authentication APIS *********************************/
	/**********************************************************************/
	public int login(String userId, String password) throws UserAdminException;

	public void resetPassword(String userId, String newPass,String changedBy);

	public void logout(String userId);

	public boolean getisUserExist(String userName);

	public boolean getisGroupExist(String groupName);

	/**********************************************************************/
	/**************** TECHNICAL DOCUMENTATION APIS ************************/
	/**********************************************************************/
	public List<FPackage> getAllFeaturePackages();  //	1- List the packages  									

	public FPackage createPackage(FPackage fpackage);  //	2- Add package    										

	public void deleteFeaturePackage(String FeaturePackageId);  //	3- Delete package   							

	public Feature createFeature (Feature feature, String packageId);  //	4- Add feature to package   			

	void deleteFeature(String featureId); //	5- Delete feature [from package + from database in one function]	

	public List<Feature> getFeatures(String packageId);  //	6- get the package features								

	public void saveFeatureActions(String featureId, List<String> actionIds) throws UserAdminException;//	7- set/(save exactly as specified) the feature actions   

	public void saveFeatureTechnicalDocs (String featureId, Topic topic);  //	8- assign technical documentation for a feature			

	void saveFeatureDependencies(String feature_idsrc, List<String> featureIddest) throws UserAdminException;  //9- set/save feature dependencies   

	public void savePackageDependencies(String packageDepenSrcid, List<String> packageDestIds) throws UserAdminException; //10- set/save package dependencies  

	public List<Feature> getOtherFeatures(String featureId);

	public List<Feature> getFeatureDepends(String featureId) throws UserAdminException;

	public List<Action> getActionFeature(String featureId) throws UserAdminException;

	public List<Action> getNotFeatureAction() throws UserAdminException;


	public List<FPackage> getOtherPackages(String packageId);

	public List<FPackage> getFPackageDepends(String packageId) throws UserAdminException;

	public String getFeatureUserGuide(String featureId) throws UserAdminException;
	
	public String getFeatureDescription(String featureId) throws UserAdminException;
	
	public String getFeatureVTP(String featureId) throws UserAdminException;

	public boolean getIsImageExist(String imageId);
	
	public String saveImage(Image image);
	
	public Image getImage(String id) throws UserAdminException;
	
	public List<String> getImageIdsByName(String imageName);
	
	public void saveFeaturesOrder(List<String>featureIds) throws UserAdminException;
	
	public void savePackagesOrder(List<String> packageIds) throws UserAdminException;
	

	public FPackage getFPackageByName(String packageName);

	public FPackage getFPackageById(String FPackageId) throws UserAdminException;

	public Feature getFeatureByName(String featureName) throws UserAdminException;

	public Feature getFeaturById(String feature_id) throws UserAdminException;

	public List<Feature> getAllFeatures();


	
	
	public InterceptionCache getInterceptionCache(String clientSystemName);

	public void savePassword(String username, String password) throws UserAdminException;


	/**********************************************************************/
	/**************** LDAP SECURITY MANAGMENT APIS ************************/
	/**********************************************************************/
	
	public LDAPSecuritySettings getLDAPSettings();


}
