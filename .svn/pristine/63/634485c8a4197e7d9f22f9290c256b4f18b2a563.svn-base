package com.mobinets.nep.ua.backend;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.model.useradmin.persistence.PersistenceConvertor;
import com.mobinets.nep.model.useradmin.persistence.UaAccessRole;
import com.mobinets.nep.model.useradmin.persistence.UaAction;
import com.mobinets.nep.model.useradmin.persistence.UaActionGroup;
import com.mobinets.nep.model.useradmin.persistence.UaActionModuleMembership;
import com.mobinets.nep.model.useradmin.persistence.UaActionPitemMship;
import com.mobinets.nep.model.useradmin.persistence.UaFeature;
import com.mobinets.nep.model.useradmin.persistence.UaFeatureDependency;
import com.mobinets.nep.model.useradmin.persistence.UaGroup;
import com.mobinets.nep.model.useradmin.persistence.UaGroupRelationship;
import com.mobinets.nep.model.useradmin.persistence.UaImage;
import com.mobinets.nep.model.useradmin.persistence.UaImageLight;
import com.mobinets.nep.model.useradmin.persistence.UaLightAction;
import com.mobinets.nep.model.useradmin.persistence.UaModule;
import com.mobinets.nep.model.useradmin.persistence.UaModuleAccess;
import com.mobinets.nep.model.useradmin.persistence.UaPackage;
import com.mobinets.nep.model.useradmin.persistence.UaPackageDependency;
import com.mobinets.nep.model.useradmin.persistence.UaPermissionRule;
import com.mobinets.nep.model.useradmin.persistence.UaPermissionitemtype;
import com.mobinets.nep.model.useradmin.persistence.UaRelationshipType;
import com.mobinets.nep.model.useradmin.persistence.UaTopic;
import com.mobinets.nep.model.useradmin.persistence.UaUser;
import com.mobinets.nep.model.useradmin.persistence.UaUserAdditionalInfo;
import com.mobinets.nep.model.useradmin.persistence.UaUserAdditionalInfoField;
import com.mobinets.nep.model.useradmin.persistence.UaUserEvent;
import com.mobinets.nep.model.useradmin.persistence.UaUserInfo;
import com.mobinets.nep.model.useradmin.persistence.UaUserMembership;
import com.mobinets.nep.ua.actions.UAActionEnumConst;
import com.mobinets.nep.ua.backend.security.LDAPManager;
import com.mobinets.nep.ua.backend.security.Md5PasswordEncoder;
import com.mobinets.nep.ua.backend.support.dao.Filter;
import com.mobinets.nep.ua.backend.support.dao.UaHelperDao;
import com.mobinets.nep.ua.backend.util.GetCurrentDateTime;
import com.mobinets.nep.ua.model.util.IdGenerator;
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
import com.mobinets.toolbox.ua.UserInformation;
import com.mobinets.toolbox.ua.UserMembership;
import com.mobinets.toolbox.ua.UserPermissionCache;
import com.mobinets.toolbox.ua.UserTypeEnum;

/** @author labidar */

@Transactional
public class UserAdminManagerImpl implements UserAdminManager, HasLogger {

	private LDAPManager ldap = LDAPManager.getInstance();

	
	
	private static final Logger auditLog = LoggerFactory.getLogger("AuditLog");

	
	private Md5PasswordEncoder encoder;

	private UaHelperDao uaHelperDao;
	
	@Autowired
	private UserServiceDelegate userServiceDelegate;
	
	private LDAPSecuritySettings ldapSecuritySettings;
	
    @Autowired
    public void setLdapSecuritySettings(LDAPSecuritySettings ldapSecuritySettings) {
        this.ldapSecuritySettings = ldapSecuritySettings;
    };
	
	private void createUserEvent(UserEvent event) {
		userServiceDelegate.createEvent(event);
	}

	@Override
	public ActionGroup addActionCategory(String actionCategoryName,String changedBy)
			throws UserAdminException {
		UaActionGroup uaActionGroup = new UaActionGroup();
		uaActionGroup.setId(IdGenerator.generateGUID());
		uaActionGroup.setGroupActionName(actionCategoryName);
		uaActionGroup.setEnable(1);
		uaActionGroup.setInsertdate(GetCurrentDateTime.getCurrentDate());
		uaHelperDao.save(uaActionGroup);
		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.ADD_ACTION_CATEGORY().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
		userEvent.setDetails(actionCategoryName);
		createUserEvent(userEvent);
		return PersistenceConvertor.toActionCategory(uaActionGroup);
	}

	@Override
	public void addActionToActionCategory(Set<String> actionIds,
			String actionCategoryId, String changedBy) throws UserAdminException {
		List<String> namesList = new ArrayList<>();
		UaActionGroup uaActionGroup = (UaActionGroup) uaHelperDao.entity(UaActionGroup.class)
				.filterE("id", actionCategoryId).single(); //$NON-NLS-1$
		for (String actionId : actionIds) {
			try {
				UaAction uaAction = (UaAction) uaHelperDao.entity(UaAction.class).filterE("id", actionId).single(); //$NON-NLS-1$
				if (uaAction != null && uaActionGroup != null) {
					uaAction.setUaActionGroup(uaActionGroup);
					uaHelperDao.update(uaAction);
				}
				namesList.add(uaAction.getActionName());
			} catch (UserAdminException e) {
				getLogger().error(e.getMessage(), e);
			}
		}
		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.ADD_ACTION_TO_ACTION_CATEGORY().toString(), null, null,ModuleEnum.UA.name(), null, null, null, null);
		String actionsName = namesList.stream().collect(Collectors.joining(","));
		userEvent.setObjectName(uaActionGroup.getGroupActionName());
		userEvent.setDetails(actionsName);
		createUserEvent(userEvent);
	}

	@Override
	public void addAdminAccessRole(Performer performer, ModuleEnum moduleEnum,String changedBy) {
		if (performer != null && moduleEnum != null) {
			UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.ADD_ADMIN_ACCESS_ROLE().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
			UaAccessRole UaAccessRole = new UaAccessRole();
			UaAccessRole.setId(IdGenerator.generateGUID());
			if (performer.isUser()) {
				try {
					UaUser uaUser = (UaUser) uaHelperDao.entity(UaUser.class)
							.filterE("id", performer.getId()).single(); //$NON-NLS-1$
					UaAccessRole.setUaUser(uaUser);
					userEvent.setObjectName(uaUser.getUserName());
				} catch (UserAdminException e) {
					getLogger().error(e.getMessage());
				}

			}
			if (performer.isGroup()) {
				try {
					UaGroup uaGroup = (UaGroup) uaHelperDao
							.entity(UaGroup.class)
							.filterE("id", performer.getId()).single(); //$NON-NLS-1$
					UaAccessRole.setUaGroup(uaGroup);
					userEvent.setObjectName(uaGroup.getGroupName());
				} catch (UserAdminException e) {
					getLogger().error(e.getMessage());
				}
			}
			try {
				UaModule uaModule = (UaModule) uaHelperDao
						.entity(UaModule.class)
						.filterE("id", moduleEnum.name()).single(); //$NON-NLS-1$
				UaModuleAccess uaModuleAccess = (UaModuleAccess) uaHelperDao
						.entity(UaModuleAccess.class)
						.filterE("id", ModuleAccessEnum.ADMIN.name()).single(); //$NON-NLS-1$
				UaAccessRole.setUaModule(uaModule);
				UaAccessRole.setUaModuleAccess(uaModuleAccess);
				uaHelperDao.save(UaAccessRole);
				userEvent.setDetails(moduleEnum.toString());
				createUserEvent(userEvent);
			} catch (UserAdminException e) {
				getLogger().error(e.getMessage());
			}
		}

	}

	@Override
	public void addPermissionRule(PermissionRule permissionRule) {
		try {
			UaPermissionRule uapermissionrule = new UaPermissionRule();
			uapermissionrule.setId(IdGenerator.generateGUID());
			Performer performer = permissionRule.getPerformer();
			if (performer.isUser()) {
				UaUser uaUser = getRefUserById(performer.getId());
				uapermissionrule.setUaUser(uaUser);
			}
			if (performer.isGroup()) {
				UaGroup uaGroup = getRefGroupById(performer.getId());
				uapermissionrule.setUaGroup(uaGroup);
			}
			Performed performed = permissionRule.getPerformed();
			if (performed.isAction())
				uapermissionrule.setUaAction(getRefActionById(performed.id()));
			if (performed.isActionCategory())
				uapermissionrule
						.setUaActionGroup(getRefActionGroupById(permissionRule
								.getPerformed().id()));
			uapermissionrule.setModuleId(permissionRule.getModuleEnum().name());
			if (permissionRule.getPermissionItem() != null) {
				uapermissionrule.setPermissionItemType(permissionRule
						.getPermissionItem().getPermissionItemType().name());
				uapermissionrule.setPermissionItemId(permissionRule
						.getPermissionItem().getId());
				uapermissionrule.setPermissionItemName(permissionRule
						.getPermissionItem().getName());
			}
			uaHelperDao.save(uapermissionrule);
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
	}

	@Override
	public void addUserToGroup(String userId, String groupId, String changedBy) {
		try {
			UaUser uauser = getRefUserById(userId);

			UaGroup uagroup = getRefGroupById(groupId);
			UaUserMembership uaUserMembership = new UaUserMembership();
			uaUserMembership.setId(IdGenerator.generateGUID());
			uaUserMembership.setUaUser(uauser);
			uaUserMembership.setUaGroup(uagroup);
			uaHelperDao.save(uaUserMembership);
			UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.ADD_USER_TO_GROUP().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
			userEvent.setObjectName(uauser.getUserName());
			userEvent.setDetails(uagroup.getGroupName());
			createUserEvent(userEvent);
			auditLog.info("User group has " + userId + " & " + groupId + " is created by: "+changedBy);
			
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
	}

	@Override
	public void addUserToGroups(String userId, List<String> groupIds,String changedBy) {
		try {
			UaUser uauser = getRefUserById(userId);
			List<String> gourpsNameList = new ArrayList<>();
			for (int i = 0; i < groupIds.size(); i++) {
				UaGroup uagroup = getRefGroupById(groupIds.get(i));
				UaUserMembership uaUserMembership = new UaUserMembership();
				uaUserMembership.setId(IdGenerator.generateGUID());
				uaUserMembership.setUaUser(uauser);
				uaUserMembership.setUaGroup(uagroup);
				uaHelperDao.save(uaUserMembership);
				gourpsNameList.add(uagroup.getGroupName());
			}
			UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.ADD_USER_TO_GROUP().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
			userEvent.setObjectName(uauser.getUserName());
			userEvent.setDetails(gourpsNameList.stream().collect(Collectors.joining(",")));
			createUserEvent(userEvent);
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
	
	}

	
	public Feature createFeature(Feature feature, String packageId) {

		UaFeature uaFeature = new UaFeature();
		uaFeature.setId(IdGenerator.generateGUID());
		uaFeature.setFeatureName(feature.getFeatureName().trim());
		UaPackage uaPackage;

		try {
			
			List<?> listQueryIntResult = uaHelperDao.executeSelectNonParamQuery("Select max(orderIndex) from UaFeature where uaPackage.id=" + "'" + packageId + "'" );			int index = getIntValue(listQueryIntResult);
			uaPackage = (UaPackage) uaHelperDao.entity(UaPackage.class)
					.filterE("id", packageId).single();
			if (uaPackage != null) {
				uaFeature.setUaPackage(uaPackage);
			}
			uaFeature.setUaTopic(null);
			uaFeature.setOrderIndex(index+1);
			uaFeature.setEnable(feature.getEnable());
			uaFeature.setInsertdate(GetCurrentDateTime.getCurrentDate());
			uaHelperDao.save(uaFeature);
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		auditLog.info(feature.getFeatureName() + " is created"); // $NON-NLS-1$
		feature.setId(uaFeature.getId());
		return feature;

	}
	
	@Override
	public void createGroup(Group group,String changedBy) {
		UaGroup uagroup = new UaGroup();
	
		//use group name as id to solve LDAP  issues
		uagroup.setId(group.getGroupName().trim());
		uagroup.setGroupName(group.getGroupName().trim());
		uagroup.setEnable(group.getEnable());
		uagroup.setInsertdate(GetCurrentDateTime.getCurrentDate());
		try {
			uaHelperDao.save(uagroup);
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.CREATE_GROUP().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
		userEvent.setDetails(group.getGroupName());
		createUserEvent(userEvent);
		
		auditLog.info(group.getGroupName() + "is created by: " + changedBy); //$NON-NLS-1$
	}
	@Override
	public FPackage createPackage(FPackage fPackage) {
		UaPackage uaPackage = new UaPackage();
		uaPackage.setId(IdGenerator.generateGUID());
		uaPackage.setPackageName(fPackage.getPackageName().trim());
		uaPackage.setEnable(fPackage.getEnable());
		uaPackage.setInsertdate(GetCurrentDateTime.getCurrentDate());
		try {
			List<?> listQueryIntResult = uaHelperDao.executeSelectNonParamQuery("select max(orderIndex) from UaPackage");
			int index = getIntValue(listQueryIntResult);
			uaPackage.setOrderIndex(index+1);
			uaHelperDao.save(uaPackage);
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		auditLog.info(fPackage.getPackageName() + "is created"); // $NON-NLS-1$
		// fPackage.setId(uaPackage.getId());
		return fPackage;
	}

	@Override
	public void createUser(User user,String changedBy) throws UserAdminException {
		try {
			if (uaHelperDao.entity(UaUser.class)
					.filterE("userName", user.getUsername()).single() == null) {

				UaUserInfo uaUserInfo = null;
				if (user != null && user.getUserInformation() != null) {
					uaUserInfo = new UaUserInfo();
					//use user name as user id to solve LDAP  issues
					uaUserInfo.setId(user.getUsername());
					uaUserInfo.setFirstName(user.getUserInformation()
							.getFirstName());
					uaUserInfo.setLastName(user.getUserInformation()
							.getLastName());
					uaUserInfo.setEmail(user.getUserInformation().getEmail());
					uaUserInfo.setTel(user.getUserInformation().getTel());
					uaUserInfo.setAdresse(user.getUserInformation()
							.getAddress());
					uaHelperDao.save(uaUserInfo);
					UaUser uauser = new UaUser();
					//use user name as user id to solve LDAP  issues
					uauser.setId(user.getUsername());
					
					if(user.getPassword() != null && !user.getPassword().isEmpty())
						uauser.setPassword(encoder.encodePassword(user.getPassword(), null));
					
					uauser.setUserName(user.getUsername());
					uauser.setEnable(user.getEnable());
					uauser.setUaUserInfo(uaUserInfo);
					uauser.setInsertdate(GetCurrentDateTime.getCurrentDate());
					uauser.setUserType(user.getUserType());
					uaHelperDao.save(uauser);
					if(changedBy!=null){
					UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.CREATE_USER().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
					userEvent.setDetails(user.getUsername());
					createUserEvent(userEvent);
					}
//					getLogger().info(user.getUsername() + " is created by: "+changedBy); //$NON-NLS-1$
					auditLog.info("The user: "+ user.getUsername() + " is created by: "+changedBy);
				}

			}
		} catch (Exception e) {
			getLogger().error(e.getMessage());
		}
	}

	
	
	

	@Override
	public void deleteActionCategory(String actionCategoryId,String changedBy) {

		try {
			UaActionGroup uaActionGroup = (UaActionGroup) uaHelperDao
					.entity(UaActionGroup.class)
					.filterE("id", actionCategoryId).single(); //$NON-NLS-1$
			if (uaActionGroup != null)
				uaHelperDao.delete(uaActionGroup);
			UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.DELETE_ACTION_CATEGORY().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
			userEvent.setDetails(uaActionGroup.getGroupActionName());
			createUserEvent(userEvent);
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
	}

	@Override
	public void deleteAdminAccessRole(Performer performer, ModuleEnum moduleEnum,String changedBy) {
		if (performer != null && moduleEnum != null) {
			UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.DELETE_ADMIN_ACCESS_ROLE().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
			if (performer.isUser()) {
				try {
					UaAccessRole UaAccessRole = (UaAccessRole) uaHelperDao
							.entity(UaAccessRole.class)
							.filterE("uaUser.id", performer.getId()) //$NON-NLS-1$
							.filterE("uaModule.id", moduleEnum.name()).single(); //$NON-NLS-1$
					userEvent.setObjectName(UaAccessRole.getUaUser().getUserName());
					if (UaAccessRole != null)
						uaHelperDao.delete(UaAccessRole);
				} catch (UserAdminException e) {
					getLogger().error(e.getMessage());
				}
			}
			if (performer.isGroup()) {
				try {
					UaAccessRole UaAccessRole = (UaAccessRole) uaHelperDao
							.entity(UaAccessRole.class)
							.filterE("uaGroup.id", performer.getId()) //$NON-NLS-1$
							.filterE("uaModule.id", moduleEnum.name()).single(); //$NON-NLS-1$
					userEvent.setObjectName(UaAccessRole.getUaGroup().getGroupName());
					uaHelperDao.delete(UaAccessRole);
				} catch (UserAdminException e) {
					getLogger().error(e.getMessage());
				}
			}
			userEvent.setDetails(moduleEnum.toString());
			createUserEvent(userEvent);
			
		}

	}

	@Override
	public void deleteFeature(String featureId) {
		try {
			UaFeature uaFeature = (UaFeature) uaHelperDao
					.entity(UaFeature.class).filterE("id", featureId).single();
			if (uaFeature == null)
				return;

			@SuppressWarnings("unchecked")
			List<UaFeatureDependency> uaFeatureDependencies = (List<UaFeatureDependency>) uaHelperDao
					.entity(UaFeatureDependency.class)
					.filterOrE("uaFeatureSrc.id", featureId)
					.filterOrE("uaFeatureDest.id", featureId).list();

			if (uaFeatureDependencies != null) {
				for (UaFeatureDependency uaFeatureDependency : uaFeatureDependencies)
					uaHelperDao.delete(uaFeatureDependency);
			}

			// delete the topic

			UaTopic uaTopic = uaFeature.getUaTopic();
			if (uaTopic != null)
				uaHelperDao.delete(uaTopic);

			// nullify the references in the actions

			List<UaAction> uaFeatureActions = uaFeature.getUaActions();
			if (uaFeatureActions != null) {
				for (UaAction uaAction : uaFeatureActions) {
					uaAction.setUaFeature(null);
					uaHelperDao.update(uaAction);
				}
			}

			uaFeature.setUaActions(null);
			uaHelperDao.update(uaFeature);

			// delete the feature itself
			uaHelperDao.delete(uaFeature);

		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}

	}

	@SuppressWarnings("unchecked")
	@Override
	public void deleteFeaturePackage(String FeaturePackageId) {

		try {
			UaPackage uaPackage = (UaPackage) uaHelperDao
					.entity(UaPackage.class)
					.filterE("id", FeaturePackageId).single(); //$NON-NLS-1$
			if (uaPackage == null)
				return;

			// Delete the package dependencies
			List<UaPackageDependency> uaPackageDependencies = (List<UaPackageDependency>) uaHelperDao
					.entity(UaPackageDependency.class)
					.filterOrE("uaPackageSrc.id", FeaturePackageId)
					.filterOrE("uaPackageDest.id", FeaturePackageId).list();
			if (uaPackageDependencies != null) {
				for (UaPackageDependency uaPackageDependency : uaPackageDependencies)
					uaHelperDao.delete(uaPackageDependency);
			}

			// Delete the package Features
			List<UaFeature> uaFeatures = uaPackage.getUaFeatures();
			if (uaFeatures != null) {
				for (UaFeature uaFeature : uaFeatures) {
					deleteFeature(uaFeature.getId());

				}
			}

			// Delete the Package
			uaHelperDao.delete(uaPackage);

		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}

	}

	@SuppressWarnings("unchecked")
	@Override
	public void deleteGroup(Group group,String changedBy) {
		try {
			/** remove all related group hierarchy **/
			List<UaGroupRelationship> relationships = (List<UaGroupRelationship>) uaHelperDao.entity(UaGroupRelationship.class).filterE("uaToGroup.id", group.getId()).filterOrE("uaFromGroup.id", group.getId()).list();
			if(relationships!=null && relationships.size()>0)
				for (UaGroupRelationship uaGroupRelationship : relationships) {
					uaHelperDao.delete(uaGroupRelationship);
				}
			UaGroup uagroup = getRefGroupById(group.getId());
			uaHelperDao.delete(uagroup);
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.DELETE_GROUP().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
		userEvent.setDetails(group.getGroupName());
		createUserEvent(userEvent);
		
		auditLog.info(group.getGroupName() + "is removed by: "+changedBy); //$NON-NLS-1$

	}

	@SuppressWarnings("unchecked")
	@Override
	public void deletePermissionRule(PermissionRule permissionRule) {
		try {
			Filter filterDao;
			filterDao = uaHelperDao.entity(UaPermissionRule.class);
			if (permissionRule.getPerformer().isUser())
				filterDao.filterE(
						"uaUser.id", permissionRule.getPerformer().getId()); //$NON-NLS-1$
			if (permissionRule.getPerformer().isGroup())
				filterDao.filterE(
						"uaGroup.id", permissionRule.getPerformer().getId()); //$NON-NLS-1$
			if (permissionRule.getModuleEnum() != null)
				filterDao.filterE(
						"moduleId", permissionRule.getModuleEnum().name()); //$NON-NLS-1$
			if (permissionRule.getPerformed().isAction())
				filterDao.filterE(
						"uaAction.id", permissionRule.getPerformed().id()); //$NON-NLS-1$
			if (permissionRule.getPerformed().isActionCategory())
				filterDao.filterE(
						"uaActionGroup.id", permissionRule.getPerformed().id()); //$NON-NLS-1$
			if (permissionRule.getPermissionItem() != null) {
				filterDao
						.filterE(
								"permissionItemType", permissionRule.getPermissionItem().getPermissionItemType().name()); //$NON-NLS-1$
				filterDao
						.filterE(
								"permissionItemName", permissionRule.getPermissionItem().getName()); //$NON-NLS-1$
				filterDao
						.filterE(
								"permissionItemId", permissionRule.getPermissionItem().getId()); //$NON-NLS-1$
			} else
				filterDao.filterE("permissionItemType", null);

			List<UaPermissionRule> uaPermissionRules = (List<UaPermissionRule>) filterDao
					.list();
			for (UaPermissionRule uaPermissionRule : uaPermissionRules)
				uaHelperDao.delete(uaPermissionRule);
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
	}

	@Override
	public void deleteUser(User user,String changedBy) {
		try {
			UaUser uauser = getRefUserById(user.getId());
			@SuppressWarnings("unchecked")
			List<UaUserAdditionalInfo> additionalInfo = (List<UaUserAdditionalInfo>)uaHelperDao.entity(UaUserAdditionalInfo.class).filterE("userId", uauser.getId()).list();
			for(UaUserAdditionalInfo addinfo : additionalInfo){
				uaHelperDao.delete(addinfo);
			}
			
			UaUserInfo uaUserInfo = (UaUserInfo) uaHelperDao.entity(UaUserInfo.class).filterE("id", uauser.getUserName()).single();
			if(uaUserInfo != null)
				uaHelperDao.delete(uaUserInfo);
			
			uaHelperDao.delete(uauser);
			if(changedBy !=null){	
			UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.DELETE_USER().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
			userEvent.setDetails(user.getUsername());
			createUserEvent(userEvent);
			auditLog.info(user.getUsername() + " is deleted by: "+changedBy); //$NON-NLS-1$

			}
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public void editAction(Action action,String changedBy) {
		try {
			UaAction uaAction = (UaAction) uaHelperDao.entity(UaAction.class)
					.filterE("id", action.getId()).single(); //$NON-NLS-1$
			if (uaAction != null) {
				UaActionGroup uaActionGroup = (UaActionGroup) uaHelperDao
						.entity(UaActionGroup.class)
						.filterE("id", action.getActionGroupId()).single(); //$NON-NLS-1$

				uaAction.setUaActionGroup(uaActionGroup);
				uaAction.setActionName(action.getActionName());
				uaAction.setEnable(action.getEnable());
				uaHelperDao.update(uaAction);

				List<UaActionModuleMembership> actionModuleMemberships = (List<UaActionModuleMembership>) uaHelperDao
						.entity(UaActionModuleMembership.class)
						.filterE("uaAction.id", action.getId()).list(); //$NON-NLS-1$
				for (UaActionModuleMembership actionModuleMembership : actionModuleMemberships)
					uaHelperDao.delete(actionModuleMembership);
				for (ModuleEnum moduleEnum : action.getModuleEnums()) {
					UaActionModuleMembership actionModuleMembership = new UaActionModuleMembership();
					UaModule uaModule = (UaModule) uaHelperDao
							.entity(UaModule.class)
							.filterE("id", moduleEnum.name()).single(); //$NON-NLS-1$
					actionModuleMembership.setId(uaAction.getId()
							+ moduleEnum.name());
					actionModuleMembership.setUaAction(uaAction);
					actionModuleMembership.setUaModule(uaModule);
					uaHelperDao.save(actionModuleMembership);
				}

				List<UaActionPitemMship> actionPitemMships = (List<UaActionPitemMship>) uaHelperDao
						.entity(UaActionPitemMship.class)
						.filterE("uaAction.id", action.getId()).list(); //$NON-NLS-1$
				for (UaActionPitemMship actionPitemMship : actionPitemMships) {
					uaHelperDao.delete(actionPitemMship);
				}
				for (PermissionItemType permissionItemType : action
						.getPermissionItemTypes()) {
					UaActionPitemMship pitemMship = new UaActionPitemMship();
					UaPermissionitemtype uaPermissionitemtype = (UaPermissionitemtype) uaHelperDao
							.entity(UaPermissionitemtype.class)
							.filterE("id", permissionItemType.name()).single(); //$NON-NLS-1$
					pitemMship.setId(uaAction.getId()
							+ permissionItemType.name());
					pitemMship.setUaAction(uaAction);
					pitemMship.setUaPermissionitemtype(uaPermissionitemtype);
					uaHelperDao.save(pitemMship);
				}
				UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.EDIT_ACTION().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
				userEvent.setDetails(uaAction.getActionName());
				createUserEvent(userEvent);
			}
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
	}
	@Override
	public void editActionEnableStatus(String actionId,boolean isEnabled,String changedBy) throws UserAdminException{
		_editActionEnableStatus(actionId, isEnabled,changedBy);
	}
	
	@Override
	public void editActionsEnableStatus(Set<String> actionIds,boolean isEnabled,String changedBy) throws UserAdminException{
		if(actionIds==null)
			throw new UserAdminException("Missing inupt, actionIds cannot be null");
		
		for (String actionId : actionIds) {
			this._editActionEnableStatus(actionId, isEnabled,changedBy);
		}
	}
	
	private void _editActionEnableStatus(String actionId,boolean isEnabled, String changedBy) throws UserAdminException{
		if(actionId==null)
			throw new UserAdminException("Missing inupt, actionId cannot be null");
		
		UaAction uaAction =(UaAction) uaHelperDao.entity(UaAction.class)
				.filterE("id", actionId).single(); 
		
		if(uaAction==null)
			throw new UserAdminException("Changes are not saved , no action is saved for the action "+actionId);
		
		uaAction.setEnable(isEnabled==true?1:0);
		
		uaHelperDao.save(uaAction);
		
		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.EDIT_ACTION_ENABLE_STATUS().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
		userEvent.setDetails(isEnabled ? uaAction.getActionName()+" IS ENABLED" :uaAction.getActionName()+" IS DISABLED");
		createUserEvent(userEvent);
	}


	@Override
	public void editGroup(Group group, String changedBy) {
		try {
			UaGroup uagroup = getRefGroupById(group.getId());
			uagroup.setGroupName(group.getGroupName());
			uagroup.setEnable(group.getEnable());
			uagroup.setChangedate(GetCurrentDateTime.getCurrentDate());
			uaHelperDao.update(uagroup);
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.EDIT_GROUP().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
		userEvent.setDetails(group.getGroupName());
		createUserEvent(userEvent);
		
		System.out.println("Group" + " " + group.getGroupName() + "was changed"); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$

	}

	@Override
	public void editUser(User user,String changedBy) {
		try {
			UaUser uaUser = (UaUser) uaHelperDao.entity(UaUser.class)
					.filterE("userName", user.getUsername()).single(); //$NON-NLS-1$
			if (user.getUserInformation() != null) {
				UaUserInfo uaUserInfo;
				uaUserInfo = uaUser.getUaUserInfo();
				if (uaUserInfo == null) {
					uaUserInfo = new UaUserInfo();
					uaUserInfo.setId(IdGenerator.generateGUID());
					uaHelperDao.save(uaUserInfo);
				}
				if (user.getUserInformation().getFirstName() != null)
					uaUserInfo.setFirstName(user.getUserInformation()
							.getFirstName());
				if (user.getUserInformation().getLastName() != null)
					uaUserInfo.setLastName(user.getUserInformation()
							.getLastName());
				if (user.getUserInformation().getEmail() != null)
					uaUserInfo.setEmail(user.getUserInformation().getEmail());
				if (user.getUserInformation().getTel() != null)
					uaUserInfo.setTel(user.getUserInformation().getTel());
				if (user.getUserInformation().getAddress() != null)
					uaUserInfo.setAdresse(user.getUserInformation()
							.getAddress());
				if (user.getUserInformation().getFilepath() != null)
					uaUserInfo.setFilepath(user.getUserInformation()
							.getFilepath());
				uaUser.setUaUserInfo(uaUserInfo);
				if(user.getUserType()!=null)
					uaUser.setUserType(user.getUserType());
			}

			if (user.getPassword() != null && !user.getPassword().isEmpty())
				uaUser.setPassword(encoder.encodePassword(user.getPassword(), null));
			uaUser.setEnable(user.getEnable());
			uaUser.setChangedate(GetCurrentDateTime.getCurrentDate());
			uaHelperDao.update(uaUser);
			if(changedBy!=null){
			UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.EDIT_USER().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
			userEvent.setDetails(user.getUsername());
			createUserEvent(userEvent);
			}
			auditLog.info("User" + " " + user.getUsername() + "was changed by: "+changedBy); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}

	}

	@SuppressWarnings("unchecked")
	@Override
	public ModuleAccessEnum getAccessRole(Performer performer,
			ModuleEnum moduleEnum) {
		if(performer instanceof User && ((User)performer).getUserType() == UserTypeEnum.GLOBAL_ADMIN) {
			return ModuleAccessEnum.ADMIN;
		}
		List<ModuleAccessEnum> moduleAccesses = new ArrayList<ModuleAccessEnum>();
		ModuleAccessEnum result = ModuleAccessEnum.NO_ACCESS;
		if (moduleEnum != null && performer != null && performer.isUser()) {
			try {

				UaAccessRole UaAccessRole = (UaAccessRole) uaHelperDao
						.entity(UaAccessRole.class)
						.filterE("uaUser.id", performer.getId()).filterE("uaModule.id", moduleEnum.name()) //$NON-NLS-1$ //$NON-NLS-2$
						.single();

				if (UaAccessRole != null
						&& UaAccessRole.getUaModuleAccess() != null)
					result = ModuleAccessEnum.valueOf(UaAccessRole
							.getUaModuleAccess().getId());

				if (result == ModuleAccessEnum.ADMIN) {
					return ModuleAccessEnum.ADMIN;
				}
				moduleAccesses.add(result);
				List<UaUserMembership> uaUserMemberships = getUserGroupMembership(performer.toUser());
				
				for (UaUserMembership membership : uaUserMemberships) {
					UaAccessRole = (UaAccessRole) uaHelperDao
							.entity(UaAccessRole.class)
							.filterE(
									"uaGroup.id", membership.getUaGroup().getId()) //$NON-NLS-1$
							.filterE("uaModule.id", moduleEnum.name()).single(); //$NON-NLS-1$
					if (UaAccessRole != null
							&& UaAccessRole.getUaModuleAccess() != null) {
						result = ModuleAccessEnum.valueOf(UaAccessRole
								.getUaModuleAccess().getId());
					}
					if (result == ModuleAccessEnum.ADMIN) {
						return ModuleAccessEnum.ADMIN;
					}
					moduleAccesses.add(result);
				}
				result = ModuleAccessEnum.higherAccess(moduleAccesses);
			} catch (UserAdminException e) {
				getLogger().error(e.getMessage());
			}
		}
		if (moduleEnum != null && performer != null && performer.isGroup()) {
			try {
				String statement = " from UaAccessRole where uaGroup.id in (:groupIds ) ";
				HashMap<String, Object> params = new HashMap<String, Object>();
				List<String> groupIds = new ArrayList<String>();
				groupIds.add(performer.getId());
				List<Group> deducedGroups = getGroupRelation(performer.getId(), RelationshipTypeEnum.REPORTING_TO);
				if(deducedGroups!=null && deducedGroups.size()>0)
					for (Group group : deducedGroups) {
						groupIds.add(group.getId());
					}
				params.put("groupIds", groupIds);
				statement += " and uaModule.id = :moduleId";
				params.put("moduleId" , moduleEnum.name());
				
				List<UaAccessRole> uaAccessRoles = (List<UaAccessRole>) uaHelperDao.executeSelectQuery(statement, params);
				
				if(uaAccessRoles!=null && uaAccessRoles.size()>0)
					for (UaAccessRole uaAccessRole : uaAccessRoles) {
						if(uaAccessRole.getUaModuleAccess() != null)
							result = ModuleAccessEnum.valueOf(uaAccessRole
									.getUaModuleAccess().getId());
						if (result == ModuleAccessEnum.ADMIN) {
							return ModuleAccessEnum.ADMIN;
						}
						moduleAccesses.add(result);
					}
				
				result = ModuleAccessEnum.higherAccess(moduleAccesses);
			} catch (UserAdminException e) {
				getLogger().error(e.getMessage());
			}
		}
		if (result == null)
			return ModuleAccessEnum.NO_ACCESS;
		if (result != ModuleAccessEnum.NO_ACCESS)
			return result;
		if (hasPermissionRules(performer, moduleEnum))
			return ModuleAccessEnum.NORMALEUSER;
		return ModuleAccessEnum.NO_ACCESS;
	}
	
	@SuppressWarnings("unchecked")
	private List<UaUserMembership> getUserGroupMembership(User user) {
		List<UaUserMembership> result = null;
		LDAPSecuritySettings sec = getLDAPSettings();
		if(sec.isLdapEnabled() && user.getIsGlobalAdminOrAdminManager()==false){
				result = new ArrayList<UaUserMembership>();
				List<Group> lg=getUserGroups(user.getUsername());
				for(int i=0;i<lg.size();i++){
					Group group=getGroupByName(lg.get(i).getGroupName());
					if(group!=null){
						UaUserMembership newUaM = new UaUserMembership();
						UaGroup uaG = new UaGroup();
						uaG.setId(group.getId());
						uaG.setGroupName(group.getGroupName());
						uaG.setEnable(group.getEnable());
						newUaM.setUaGroup(uaG);
						UaUser uaUser = new UaUser();
						uaUser.setId(user.getId());
						uaUser.setEnable(user.getEnable());
						uaUser.setUserName(user.getUsername());
						uaUser.setUserType(user.getUserType());
						newUaM.setUaUser(uaUser);
						result.add(newUaM);
					}
				}
		}else{
			List<UaUserMembership> deducedMemberships = new ArrayList<UaUserMembership>();
			try {
				result = (List<UaUserMembership>) uaHelperDao.entity(UaUserMembership.class).filterE("uaUser.id", user.getId()).list();
				if(result!=null && result.size()>0)
				for (UaUserMembership uaUserMembership : result) {
					List<Group> deducedGroups = getGroupRelation(uaUserMembership.getUaGroup().getId(), RelationshipTypeEnum.REPORTING_TO);
					if(deducedGroups!=null && deducedGroups.size()>0)
						for (Group group : deducedGroups) {
							UaUserMembership newUaM = new UaUserMembership();
							UaGroup uaG = new UaGroup();
							uaG.setId(group.getId());
							uaG.setGroupName(group.getGroupName());
							uaG.setEnable(group.getEnable());
							newUaM.setUaGroup(uaG);
							UaUser uaUser = new UaUser();
							uaUser.setId(user.getId());
							uaUser.setEnable(user.getEnable());
							uaUser.setUserName(user.getUsername());
							uaUser.setUserType(user.getUserType());
							newUaM.setUaUser(uaUser);
							deducedMemberships.add(newUaM);
						}
	
				}
				if(result==null)
					result = deducedMemberships;
				else
					result.addAll(deducedMemberships);
				
			} catch (UserAdminException e) {
				getLogger().error(e.getMessage(), e);
			}
		}
		return result;
	}

	@Override
	public Action getActionById(String actionId) {
		try {
			Action action = null;
			UaAction uaAction = getRefActionById(actionId);
			if (uaAction != null) {
				action = PersistenceConvertor.toAction(uaAction);
			}
			return action;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}
	
	@Override
	public Action getActionByName(String actionName) {
		try {
			Action action = null;
			UaAction uaAction = getRefActionByName(actionName);
			if (uaAction != null) {
				action = PersistenceConvertor.toAction(uaAction);
			}
			return action;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@Override
	public List<Action> getActionFeature(String featureId)
			throws UserAdminException {

		UaFeature uaFeature = (UaFeature) uaHelperDao.entity(UaFeature.class)
				.filterE("id", featureId).single();
		List<UaAction> uaExistingActions = uaFeature.getUaActions();
		List<Action> existingActions = new ArrayList<Action>();
		for (UaAction uaAction : uaExistingActions) {
			Action existAction = PersistenceConvertor.toAction(uaAction);
			existingActions.add(existAction);
		}

		return existingActions;
	}

	@Override
	public ActionGroup getActionGroupById(String actionGroupId) {
		try {
			ActionGroup actionGroup = null;
			UaActionGroup uaactiongroup = getRefActionGroupById(actionGroupId);
			if (uaactiongroup != null)
				actionGroup = PersistenceConvertor
						.toActionCategory(uaactiongroup);
			return actionGroup;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@Override
	public ActionGroup getActionGroupByName(String actionGroupName) {
		try {
			ActionGroup actionGroup = null;
			UaActionGroup uaactiongroup = getRefActionGroupByName(actionGroupName);
			if (uaactiongroup != null)
				actionGroup = PersistenceConvertor
						.toActionCategory(uaactiongroup);
			return actionGroup;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@Override
	@SuppressWarnings("unchecked")
	public List<Action> getActions(ActionFilter actionFilter) {
		try {
			Filter filterDao = uaHelperDao.entity(UaAction.class);
			Filter filterDao2 = uaHelperDao
					.entity(UaActionModuleMembership.class);
			Filter filterDao3 = uaHelperDao.entity(UaActionPitemMship.class);

			List<UaActionModuleMembership> listUaActionModuleMembership = null;
			List<UaActionPitemMship> listPermissionitemtypes = null;
			List<UaAction> mListActions;
			List<UaAction> pListActions;

			if (actionFilter.getActionGroup() != null
					|| actionFilter.getActionGroup().getId() != null) {
				filterDao
						.filterE(
								"uaActionGroup.id", actionFilter.getActionGroup().getId()); //$NON-NLS-1$
			}

			listUaActionModuleMembership = new ArrayList<UaActionModuleMembership>();

			if (actionFilter.getModuleEnum() == null)
				mListActions = null;
			else {
				mListActions = new ArrayList<UaAction>();
				for (ModuleEnum moduleEnum : actionFilter.getModuleEnum()) {
					filterDao2.filterE("uaModule.id", moduleEnum.name()); //$NON-NLS-1$
					listUaActionModuleMembership
							.addAll((List<UaActionModuleMembership>) filterDao2
									.list());
				}

				for (UaActionModuleMembership moduleMembership : listUaActionModuleMembership) {
					mListActions.add(moduleMembership.getUaAction());
				}
			}

			listPermissionitemtypes = new ArrayList<UaActionPitemMship>();
			if (actionFilter.getPermissionItemType() == null)
				pListActions = null;
			else {
				pListActions = new ArrayList<UaAction>();
				for (PermissionItemType itemType : actionFilter
						.getPermissionItemType()) {
					filterDao3.filterE(
							"uaPermissionitemtype.id", itemType.name()); //$NON-NLS-1$
					listPermissionitemtypes
							.addAll((List<UaActionPitemMship>) filterDao3
									.list());
				}

				for (UaActionPitemMship permissionitem : listPermissionitemtypes) {
					pListActions.add(permissionitem.getUaAction());
				}
			}

			final List<UaAction> listUaAction = (List<UaAction>) filterDao
					.list();

			if (mListActions != null) {
				listUaAction.retainAll(mListActions);
			}
			if (pListActions != null) {
				listUaAction.retainAll(pListActions);
			}

			final List<Action> listAction = new ArrayList<Action>();
			for (UaAction uaAction : listUaAction) {
				final Action action = PersistenceConvertor.toAction(uaAction);
				listAction.add(action);
			}
			return listAction;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return Collections.emptyList();
	}

	private HashMap<ModuleEnum, ModuleAccessEnum> getAllAccessRoles(
			Performer performer) {
		HashMap<ModuleEnum, ModuleAccessEnum> accessRoles = new HashMap<ModuleEnum, ModuleAccessEnum>();
		for (ModuleEnum module : ModuleEnum.values()) {
			ModuleAccessEnum moduleAccess = getAccessRole(performer, module);
			accessRoles.put(module, moduleAccess);
		}
		return accessRoles;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ActionGroup> getAllActionGroups() {
		List<UaActionGroup> uaActionGroups;
		List<ActionGroup> actionGroups = new ArrayList<ActionGroup>();
		try {
			uaActionGroups = (List<UaActionGroup>) uaHelperDao.entity(
					UaActionGroup.class).list();
			for (UaActionGroup uaActionGroup : uaActionGroups) {
				ActionGroup actionGroup = PersistenceConvertor
						.toActionCategory(uaActionGroup);
				actionGroups.add(actionGroup);
			}

			return actionGroups;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Action> getAllActions() {
		List<UaAction> uaActions;
		List<Action> actions = new ArrayList<Action>();
		try {
			uaActions = (List<UaAction>) uaHelperDao.entity(UaAction.class)
					.list();
			for (UaAction uaAction : uaActions) {
				Action action = PersistenceConvertor.toAction(uaAction);
				actions.add(action);
			}
			return actions;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<LightAction> getLightActions() {
		List<UaLightAction> uaLightActions;
		List<LightAction> actions = new ArrayList<LightAction>();
		try {
			uaLightActions = (List<UaLightAction>) uaHelperDao.entity(UaLightAction.class)
					.list();
			for (UaLightAction uaLightAction : uaLightActions) {
				LightAction action = PersistenceConvertor.toLightAction(uaLightAction);
				actions.add(action);
			}
			return actions;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<FPackage> getAllFeaturePackages() {

		List<UaPackage> uaPackages;
		List<FPackage> fPackages = new ArrayList<FPackage>();

		try {
			uaPackages = (List<UaPackage>) uaHelperDao.entity(UaPackage.class).asc("orderIndex")
					.list();

			for (UaPackage uaPackage : uaPackages) {
				List<UaPackage> depPackages = getPackageDependencies(uaPackage
						.getId());
				FPackage fPackage = PersistenceConvertor.toFeaturePackage(
						uaPackage, depPackages);
				fPackages.add(fPackage);
			}
			return fPackages;

		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Feature> getAllFeatures() {
		List<UaFeature> uaFeatures;
		List<Feature> features = new ArrayList<Feature>();
		try {
			uaFeatures = (List<UaFeature>) uaHelperDao.entity(UaFeature.class).asc("orderIndex")
					.list();
			for (UaFeature uaFeature : uaFeatures) {
				List<UaFeature> depFeatures = getFeatureDependencies(uaFeature
						.getId());
				Feature feature = PersistenceConvertor.toFeature(uaFeature,
						depFeatures);
				features.add(feature);

			}

			return features;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Group> getAllGroups() {
		List<Group> groups = new ArrayList<Group>();
		LDAPSecuritySettings sec = getLDAPSettings();
		if(sec.isLdapEnabled()){
			groups=ldap.getLDAPGroups();
			return groups;
		}else{
		List<UaGroup> uagroups;
		try {
			uagroups = (List<UaGroup>) this.uaHelperDao.entity(UaGroup.class)
					.list();
			for (int i = 0; i < uagroups.size(); i++) {
				Group group = new Group(uagroups.get(i).getId(), uagroups
						.get(i).getGroupName(), uagroups.get(i).getEnable(),
						uagroups.get(i).getInsertdate(), uagroups.get(i)
								.getChangedate());
				groups.add(group);
			}
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		}
		return groups;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Performed> getAllowedToDos(Performer performer,
			ModuleEnum moduleEnum, PermissionItem itemType) {
		try {
			if (performer == null || moduleEnum == null)
				return null;
			List<Performed> allowedToDos = new ArrayList<Performed>();
			List<UaPermissionRule> uaPermissionRulesList;
			
			String statement= " from UaPermissionRule where  ";
			HashMap<String, Object> params = new HashMap<String, Object>();
			if (itemType != null) {
				statement+= " (permissionItemType =  :permissionItemType ) ";
				params.put("permissionItemType", itemType.getPermissionItemType().name());
				
				statement+= " AND  (permissionItemName =  :permissionItemName ) ";
				params.put("permissionItemName", itemType.getName());
				
				statement+= " AND  (permissionItemId =  :permissionItemId ) ";
				params.put("permissionItemId", itemType.getId());
				
			} else {
				statement+= " (permissionItemType is null ) ";
			}
			
			if (performer.isUser()){
				statement+= " AND (uaUser.id = :userId) ";
				params.put("userId", performer.getId());
			}
			if (performer.isGroup()){
				statement+= " AND  (uaGroup.id in ( :groupIds) ) ";
				ArrayList<String> groups = new ArrayList<String>();
				groups.add(performer.getId());
				List<Group> deducedGroups = getGroupRelation(performer.getId(), RelationshipTypeEnum.REPORTING_TO);
				
				if(deducedGroups!=null && deducedGroups.size()>0)
					for (Group group : deducedGroups) {
						groups.add(group.getId());
					}
				params.put("groupIds", groups);
			}
			if (moduleEnum.name() != null){
				statement+= " AND  (moduleId =  :moduleId ) ";
				params.put("moduleId", moduleEnum.name());
			}
			

			uaPermissionRulesList = (List<UaPermissionRule>)  uaHelperDao.executeSelectQuery(statement, params);//filterDao.list();
			
			if (performer.isUser()) {
				List<UaUserMembership> uaUserMemberships = getUserGroupMembership(performer.toUser());
				for (UaUserMembership uaMembership : uaUserMemberships) {
					List<UaPermissionRule> uaPermissionRulesListFromGroup;
					Filter filterDao2;
					filterDao2 = uaHelperDao.entity(UaPermissionRule.class);
					filterDao2.filterE(
							"uaGroup.id", uaMembership.getUaGroup().getId()); //$NON-NLS-1$
					filterDao2.filterE("moduleId", moduleEnum.name()); //$NON-NLS-1$
					if (itemType != null) {
						filterDao2
								.filterE(
										"permissionItemType", itemType.getPermissionItemType().name()); //$NON-NLS-1$
						filterDao2.filterE(
								"permissionItemName", itemType.getName()); //$NON-NLS-1$
						filterDao2
								.filterE("permissionItemId", itemType.getId()); //$NON-NLS-1$
					}

					uaPermissionRulesListFromGroup = (List<UaPermissionRule>) filterDao2
							.list();
					uaPermissionRulesList
							.addAll(uaPermissionRulesListFromGroup);
				}
			}
			
			for (UaPermissionRule uaPermissionRule : uaPermissionRulesList) {
				Performed performed = uaPermissionRule.getUaAction() != null ? PersistenceConvertor
						.toAction(uaPermissionRule.getUaAction())
						: uaPermissionRule.getUaActionGroup() != null ? PersistenceConvertor
								.toActionCategory(uaPermissionRule
										.getUaActionGroup()) : null;
				// performed may be null for the following reason:
				// User have permissions in an Old version of NEP
				// So Live ActionEnum values coming from the code
				// have no match for the value coming from database
								
				//Add only the enabled actions				
				if (performed != null && performed.isEnabled())
					allowedToDos.add(performed);

			}
			return allowedToDos;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@SuppressWarnings({ "unchecked" })
	@Override
	public List<Performed> getAllowedToDosComingFromGroups(User user,
			ModuleEnum moduleEnum, PermissionItem itemType) {
		try {
			if (user == null || moduleEnum == null)
				return null;
			List<Performed> allowedToDosCommingFromGroups = new ArrayList<Performed>();
			List<UaPermissionRule> uaPermissionRulesList = new ArrayList<UaPermissionRule>();
			List<UaUserMembership> uaUserMemberships = getUserGroupMembership(user);
			for (UaUserMembership uaMembership : uaUserMemberships) {
				List<UaPermissionRule> uaPermissionRulesListFromGroup;
				Filter filterDao2;
				filterDao2 = uaHelperDao.entity(UaPermissionRule.class);
				filterDao2.filterE(
						"uaGroup.id", uaMembership.getUaGroup().getId()); //$NON-NLS-1$
				filterDao2.filterE("moduleId", moduleEnum.name()); //$NON-NLS-1$
				if (itemType != null) {
					filterDao2
							.filterE(
									"permissionItemType", itemType.getPermissionItemType().name()); //$NON-NLS-1$
					filterDao2
							.filterE("permissionItemName", itemType.getName()); //$NON-NLS-1$
					filterDao2.filterE("permissionItemId", itemType.getId()); //$NON-NLS-1$
				}

				uaPermissionRulesListFromGroup = (List<UaPermissionRule>) filterDao2
						.list();
				uaPermissionRulesList.addAll(uaPermissionRulesListFromGroup);
			}
			for (UaPermissionRule uaPermissionRule : uaPermissionRulesList) {
				UaActionGroup uaActionGroup = uaPermissionRule
						.getUaActionGroup();
				Performed performed = uaPermissionRule.getUaAction() != null ? PersistenceConvertor
						.toAction(uaPermissionRule.getUaAction())
						: uaActionGroup != null ? PersistenceConvertor
								.toActionCategory(uaPermissionRule
										.getUaActionGroup()) : null;

					//Add only the enabled actions
					if(performed.isEnabled())
						allowedToDosCommingFromGroups.add(performed);

			}
			return allowedToDosCommingFromGroups;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	private List<PermissionRule> getAllPermissionRules(Performer performer) {
		if (performer == null)
			return null;
		List<PermissionRule> permissionRulesList = new ArrayList<PermissionRule>();
		for (ModuleEnum module : ModuleEnum.values()) {
			List<PermissionRule> permissionsPerModule = getPermissionRules(
					performer, module, null);
			if (permissionsPerModule != null)
				permissionRulesList.addAll(permissionsPerModule);
		}
		return permissionRulesList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<User> getAllUsers() {
		List<User> users = new ArrayList<User>();
		LDAPSecuritySettings sec = getLDAPSettings();
		if(sec.isLdapEnabled()){
			users=ldap.getLDAPusers();
			return users;
		}else{
		List<UaUser> uausers;
		try {
			List<UaUserAdditionalInfo> userAdditionalInfo = (List<UaUserAdditionalInfo>) uaHelperDao
					.entity(UaUserAdditionalInfo.class).list();
			uausers = (List<UaUser>) uaHelperDao.entity(UaUser.class).list();
			for (UaUser uaUser : uausers) {
				UserInformation userInformation = null;
				HashMap<UserAdditionalInfoField, UserAdditionalInfo> userAddInfo = new HashMap<UserAdditionalInfoField, UserAdditionalInfo>();
				
				if (uaUser.getUaUserInfo() != null) {
					userInformation = new UserInformation();
					userInformation.setId(uaUser.getUaUserInfo().getId());
					userInformation.setEmail(uaUser.getUaUserInfo().getEmail());
					userInformation.setAddress(uaUser.getUaUserInfo()
							.getAdresse());
					userInformation.setTel(uaUser.getUaUserInfo().getTel());
					userInformation.setFirstName(uaUser.getUaUserInfo().getFirstName());
					userInformation.setLastName(uaUser.getUaUserInfo().getLastName());
				}
				
				for(UaUserAdditionalInfo uai :userAdditionalInfo){
					if(uai.getUserId().equals(uaUser.getId())){
						UserAdditionalInfoField userAddInfField = 
								new UserAdditionalInfoField(uai.getField().getId(), uai.getField().getFieldName(), uai.getField().getFieldType());
						
						UserAdditionalInfo userAddInf =
								new UserAdditionalInfo(uai.getId(), uai.getUserId(), userAddInfField, uai.getValue());
						userAddInfo.put(userAddInfField, userAddInf);
					}
				}

				User user = new User(uaUser.getId(), uaUser.getUserName(),
						uaUser.getPassword(), uaUser.getEnable(),
						userInformation, uaUser.getInsertdate(),
						uaUser.getChangedate(), uaUser.getUserType(),
						userAddInfo);
				users.add(user);
			}
			return users;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
		}
	}

	public Md5PasswordEncoder getEncoder() {
		return encoder;
	}

	@Override
	public Feature getFeaturById(String feature_id) throws UserAdminException {

		Feature feature = null;
		UaFeature uaFeature = getRefFeatureById(feature_id);
		if (uaFeature != null) {
			List<UaFeature> depFeatures = getFeatureDependencies(uaFeature
					.getId());

			feature = PersistenceConvertor.toFeature(uaFeature, depFeatures);
		}
		return feature;
	}

	@Override
	public Feature getFeatureByName(String featureName)
			throws UserAdminException {
		try {
			Feature feature = null;
			UaFeature uaFeature = getRefFeatureByName(featureName);
			if (uaFeature != null) {
				List<UaFeature> depFeatures = getFeatureDependencies(uaFeature
						.getId());
				feature = PersistenceConvertor
						.toFeature(uaFeature, depFeatures);
			}
			return feature;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}

		return null;
	}

	public List<UaFeature> getFeatureDependencies(String featureId)
			throws UserAdminException {
		@SuppressWarnings("unchecked")
		List<UaFeatureDependency> uaDependencies = (List<UaFeatureDependency>) uaHelperDao
				.entity(UaFeatureDependency.class)
				.filterE("uaFeatureSrc.id", featureId).list();
		if (uaDependencies == null || uaDependencies.isEmpty())
			return null;
		List<UaFeature> depFeatures = new ArrayList<UaFeature>();
		for (UaFeatureDependency uaDependency : uaDependencies) {
			depFeatures.add(uaDependency.getUaFeatureDest());
		}
		return depFeatures;
	}

	@SuppressWarnings("unchecked")
	public List<Feature> getFeatureDepends(String featureId)
			throws UserAdminException {
		List<UaFeatureDependency> uaDepends = (List<UaFeatureDependency>) uaHelperDao
				.entity(UaFeatureDependency.class)
				.filterE("uaFeatureSrc.id", featureId).list();
		List<Feature> featureDepends = new ArrayList<Feature>();
		for (UaFeatureDependency uaFeatureDepend : uaDepends) {
			uaFeatureDepend.getUaFeatureDest();
			Feature featureD = PersistenceConvertor.toFeature(
					uaFeatureDepend.getUaFeatureDest(), null);
			featureDepends.add(featureD);
		}

		return featureDepends;
	}

	@SuppressWarnings("unchecked")
	public List<Feature> getFeatures(String packageId) {

		Filter filterDao;
		try {
			filterDao = uaHelperDao.entity(UaFeature.class).filterE(
					"uaPackage.id", packageId);
			List<UaFeature> uaFeatures = (List<UaFeature>) filterDao.asc("orderIndex").list();

			List<Feature> features = new ArrayList<Feature>();

			if (uaFeatures != null) {
				for (UaFeature uaFeature : uaFeatures) {
					List<UaFeature> depFeatures = getFeatureDependencies(uaFeature
							.getId());
					final Feature feature = PersistenceConvertor.toFeature(
							uaFeature, depFeatures);
					features.add(feature);

				}
			}

			return features;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}

		return Collections.emptyList();
	}

	public FPackage getFPackageById(String fPackageId)
			throws UserAdminException {
		FPackage fpackage = null;
		UaPackage uapackage = getRefPackageById(fPackageId);
		if (uapackage != null) {
			List<UaPackage> depPackages = getPackageDependencies(uapackage
					.getId());
			fpackage = PersistenceConvertor.toFeaturePackage(uapackage,
					depPackages);
		}
		return fpackage;

	}

	public FPackage getFPackageByName(String fPackageName) {

		try {
			FPackage fPackage = null;
			UaPackage uapackage = getRefPackageByName(fPackageName);
			if (uapackage != null) {
				List<UaPackage> depPackages = getPackageDependencies(uapackage
						.getId());
				fPackage = PersistenceConvertor.toFeaturePackage(uapackage,
						depPackages);
			}
			return fPackage;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}

		return null;
	}

	@Override
	public Group getGroupById(String groupId) {
		LDAPSecuritySettings sec = getLDAPSettings();
		if(sec.isLdapEnabled()){
			Group group=ldap.getGroupByName(groupId);
			return group;
		}
		try {
			UaGroup uagroup = getRefGroupById(groupId);
			Group group = new Group(uagroup.getId(), uagroup.getGroupName(),
					uagroup.getEnable(), uagroup.getInsertdate(),
					uagroup.getChangedate());
			return group;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		System.out.println(groupId);
		return null;
	}

	@Override
	public Group getGroupByName(String groupName) {
		Group group = null;
		try {
			UaGroup uagroup = getRefGroupByName(groupName);
			if (uagroup != null)
				group = new Group(uagroup.getId(), uagroup.getGroupName(),
						uagroup.getEnable(), uagroup.getInsertdate(),
						uagroup.getChangedate());
			return group;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<User> getGroupUsers(String groupId) throws UserAdminException {
		List<User> userUsers = new ArrayList<User>();
		LDAPSecuritySettings sec = getLDAPSettings();
		if(sec.isLdapEnabled()){
			userUsers=	ldap.getLDAPgroupUsers(groupId);
			return userUsers;
		}else{
		List<UaUserMembership> uaUserMemberShips;	
		Set<String> userIds = new HashSet<String>();
		try {
			List<UaUserAdditionalInfo> userAdditionalInfo = (List<UaUserAdditionalInfo>) uaHelperDao
					.entity(UaUserAdditionalInfo.class).list();
			
			uaUserMemberShips = (List<UaUserMembership>) uaHelperDao
					.entity(UaUserMembership.class)
					.filterE("uaGroup.id", groupId).list(); //$NON-NLS-1$
			for (UaUserMembership uaUserMembership : uaUserMemberShips) {
				UaUser uaUser = getRefUserById(uaUserMembership.getUaUser()
						.getId());
				
				HashMap<UserAdditionalInfoField, UserAdditionalInfo> userAddInfo = new HashMap<UserAdditionalInfoField, UserAdditionalInfo>();
				UserInformation userInformation = null;
				if (uaUser.getUaUserInfo() != null) {
					userInformation = new UserInformation();
					userInformation.setId(uaUser.getUaUserInfo().getId());
					userInformation.setEmail(uaUser.getUaUserInfo().getEmail());
					userInformation.setAddress(uaUser.getUaUserInfo()
							.getAdresse());
					userInformation.setTel(uaUser.getUaUserInfo().getTel());
					userInformation.setFirstName(uaUser.getUaUserInfo().getFirstName());
					userInformation.setLastName(uaUser.getUaUserInfo().getLastName());
				}
				
				for(UaUserAdditionalInfo uai :userAdditionalInfo){
					if(uai.getUserId().equals(uaUser.getId())){
						UserAdditionalInfoField userAddInfField = 
								new UserAdditionalInfoField(uai.getField().getId(), uai.getField().getFieldName(), uai.getField().getFieldType());
						
						UserAdditionalInfo userAddInf =
								new UserAdditionalInfo(uai.getId(), uai.getUserId(), userAddInfField, uai.getValue());
						userAddInfo.put(userAddInfField, userAddInf);
					}
				}

				User user = new User(uaUser.getId(), uaUser.getUserName(),
						uaUser.getPassword(), uaUser.getEnable(),
						userInformation, uaUser.getInsertdate(),
						uaUser.getChangedate(), uaUser.getUserType(), userAddInfo);
				userUsers.add(user);
				userIds.add(user.getId());
			}
			List<User> deducedUsers = getDeducedUsers(groupId);
			if(deducedUsers!=null && deducedUsers.size()>0)
				for (User user : deducedUsers) {
					if(!userIds.contains(user.getId())){
						userUsers.add(user);
						userIds.add(user.getId());
					}
				}
			
			return userUsers;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		}
		return null;

	}
	
	@Override
	public List<User> getGroupUsersByName(String groupName) throws UserAdminException{
		List<User> userUsers = new ArrayList<User>();
		Group group= getGroupByName(groupName);
		if(group!=null)
			userUsers=getGroupUsers(group.getId());
		
		return userUsers;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<User> getGroupUsers(String groupId, Boolean withReportedTo) throws UserAdminException {
		
		List<UaUserMembership> uaUserMemberShips;
		List<User> userUsers = new ArrayList<User>();
		Set<String> userIds = new HashSet<String>();
		try {
			List<UaUserAdditionalInfo> userAdditionalInfo = (List<UaUserAdditionalInfo>) uaHelperDao.entity(UaUserAdditionalInfo.class).list();
			
			uaUserMemberShips = (List<UaUserMembership>) uaHelperDao.entity(UaUserMembership.class).filterE("uaGroup.id", groupId).list(); //$NON-NLS-1$
			for (UaUserMembership uaUserMembership : uaUserMemberShips) {
				UaUser uaUser = getRefUserById(uaUserMembership.getUaUser().getId());
				
				HashMap<UserAdditionalInfoField, UserAdditionalInfo> userAddInfo = new HashMap<UserAdditionalInfoField, UserAdditionalInfo>();
				UserInformation userInformation = null;
				if (uaUser.getUaUserInfo() != null) {
					userInformation = new UserInformation();
					userInformation.setId(uaUser.getUaUserInfo().getId());
					userInformation.setEmail(uaUser.getUaUserInfo().getEmail());
					userInformation.setAddress(uaUser.getUaUserInfo().getAdresse());
					userInformation.setTel(uaUser.getUaUserInfo().getTel());
					userInformation.setFirstName(uaUser.getUaUserInfo().getFirstName());
					userInformation.setLastName(uaUser.getUaUserInfo().getLastName());
				}
				
				for (UaUserAdditionalInfo uai : userAdditionalInfo) {
					if (uai.getUserId().equals(uaUser.getId())) {
						UserAdditionalInfoField userAddInfField = new UserAdditionalInfoField(uai.getField().getId(), uai.getField().getFieldName(), uai.getField().getFieldType());

						UserAdditionalInfo userAddInf = new UserAdditionalInfo(uai.getId(), uai.getUserId(), userAddInfField, uai.getValue());
						userAddInfo.put(userAddInfField, userAddInf);
					}
				}

				User user = new User(uaUser.getId(), uaUser.getUserName(), uaUser.getPassword(), uaUser.getEnable(), userInformation, uaUser.getInsertdate(), uaUser.getChangedate(), uaUser.getUserType(), userAddInfo);
				userUsers.add(user);
				userIds.add(user.getId());
			}
			if (withReportedTo) {
				List<User> deducedUsers = getDeducedUsers(groupId);
				if (deducedUsers != null && deducedUsers.size() > 0)
					for (User user : deducedUsers) {
						if (!userIds.contains(user.getId())) {
							userUsers.add(user);
							userIds.add(user.getId());
						}
					}
			}

			return userUsers;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<User> getGroupUsers(List<String> groupList, Boolean withReportedTo) throws UserAdminException {
		
		List<UaUserMembership> uaUserMemberShips;
		List<User> userUsers = new ArrayList<User>();
		Set<String> userIds = new HashSet<String>();
		try {
			List<UaUserAdditionalInfo> userAdditionalInfo = (List<UaUserAdditionalInfo>) uaHelperDao.entity(UaUserAdditionalInfo.class).list();
			
			uaUserMemberShips = (List<UaUserMembership>) uaHelperDao.entity(UaUserMembership.class).filterIn("uaGroup.id", groupList.toArray()).list(); //$NON-NLS-1$
			for (UaUserMembership uaUserMembership : uaUserMemberShips) {
				UaUser uaUser = getRefUserById(uaUserMembership.getUaUser().getId());
				
				HashMap<UserAdditionalInfoField, UserAdditionalInfo> userAddInfo = new HashMap<UserAdditionalInfoField, UserAdditionalInfo>();
				UserInformation userInformation = null;
				if (uaUser.getUaUserInfo() != null) {
					userInformation = new UserInformation();
					userInformation.setId(uaUser.getUaUserInfo().getId());
					userInformation.setEmail(uaUser.getUaUserInfo().getEmail());
					userInformation.setAddress(uaUser.getUaUserInfo().getAdresse());
					userInformation.setTel(uaUser.getUaUserInfo().getTel());
					userInformation.setFirstName(uaUser.getUaUserInfo().getFirstName());
					userInformation.setLastName(uaUser.getUaUserInfo().getLastName());
				}
				
				for (UaUserAdditionalInfo uai : userAdditionalInfo) {
					if (uai.getUserId().equals(uaUser.getId())) {
						UserAdditionalInfoField userAddInfField = new UserAdditionalInfoField(uai.getField().getId(), uai.getField().getFieldName(), uai.getField().getFieldType());

						UserAdditionalInfo userAddInf = new UserAdditionalInfo(uai.getId(), uai.getUserId(), userAddInfField, uai.getValue());
						userAddInfo.put(userAddInfField, userAddInf);
					}
				}

				User user = new User(uaUser.getId(), uaUser.getUserName(), uaUser.getPassword(), uaUser.getEnable(), userInformation, uaUser.getInsertdate(), uaUser.getChangedate(), uaUser.getUserType(), userAddInfo);
				if (!userIds.contains(user.getId())) {
					userUsers.add(user);
					userIds.add(user.getId());
				}
			}
			if (withReportedTo) {
				/*
				 * TODO: get reported to users
				List<User> deducedUsers = getDeducedUsers(groupId);
				if (deducedUsers != null && deducedUsers.size() > 0)
					for (User user : deducedUsers) {
						if (!userIds.contains(user.getId())) {
							userUsers.add(user);
							userIds.add(user.getId());
						}
					}
				 */
			}

			return userUsers;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	private User _getUser(UaUser uaUser){
		User user =null;
		if(uaUser!=null){
			UserInformation userInformation = null;
			if (uaUser.getUaUserInfo() != null) {
				userInformation = new UserInformation();
				userInformation.setId(uaUser.getUaUserInfo().getId());
				userInformation.setEmail(uaUser.getUaUserInfo().getEmail());
				userInformation.setAddress(uaUser.getUaUserInfo()
						.getAdresse());
				userInformation.setTel(uaUser.getUaUserInfo().getTel());
			}

			user = new User(uaUser.getId(), uaUser.getUserName(),
					uaUser.getPassword(), uaUser.getEnable(), userInformation,
					uaUser.getInsertdate(), uaUser.getChangedate(),
					uaUser.getUserType(), new HashMap<UserAdditionalInfoField, UserAdditionalInfo>());
		}
		return user;
	}

	@SuppressWarnings("unchecked")
	private  List<User> getDeducedUsers(String groupId) {
		List<Group> groupsRelationships = getReverseGroupRelation(groupId, RelationshipTypeEnum.REPORTING_TO);
		List<User> userUsers = new ArrayList<User>();
		try {
			List<UaUserAdditionalInfo> userAdditionalInfo = (List<UaUserAdditionalInfo>) uaHelperDao
					.entity(UaUserAdditionalInfo.class).list();
			for (Group group : groupsRelationships){
				List<UaUserMembership> uaUserMemberShips = (List<UaUserMembership>) uaHelperDao
						.entity(UaUserMembership.class)
						.filterE("uaGroup.id", group.getId()).list(); //$NON-NLS-1$
				for (UaUserMembership uaUserMembership : uaUserMemberShips) {
					HashMap<UserAdditionalInfoField, UserAdditionalInfo> userAddInfo = new HashMap<UserAdditionalInfoField, UserAdditionalInfo>();
					
					UaUser uaUser = getRefUserById(uaUserMembership.getUaUser()
							.getId());
					UserInformation userInformation = null;
					if (uaUser.getUaUserInfo() != null) {
						userInformation = new UserInformation();
						userInformation.setId(uaUser.getUaUserInfo().getId());
						userInformation.setEmail(uaUser.getUaUserInfo().getEmail());
						userInformation.setAddress(uaUser.getUaUserInfo()
								.getAdresse());
						userInformation.setTel(uaUser.getUaUserInfo().getTel());
						userInformation.setFirstName(uaUser.getUaUserInfo().getFirstName());
						userInformation.setLastName(uaUser.getUaUserInfo().getLastName());
					}
					
					for(UaUserAdditionalInfo uai :userAdditionalInfo){
						if(uai.getUserId().equals(uaUser.getId())){
							UserAdditionalInfoField userAddInfField = 
									new UserAdditionalInfoField(uai.getField().getId(), uai.getField().getFieldName(), uai.getField().getFieldType());
							
							UserAdditionalInfo userAddInf =
									new UserAdditionalInfo(uai.getId(), uai.getUserId(), userAddInfField, uai.getValue());
							userAddInfo.put(userAddInfField, userAddInf);
						}
					}

					User user = new User(uaUser.getId(), uaUser.getUserName(),
							uaUser.getPassword(), uaUser.getEnable(),
							userInformation, uaUser.getInsertdate(),
							uaUser.getChangedate(), uaUser.getUserType(), userAddInfo);
					userUsers.add(user);
					user.setDeduced(true);
				}
			}
			return userUsers;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public boolean getHasRelatedActions(PermissionItemType permissionItemType) {
		try {
			List<UaActionPitemMship> uaActionPitemMship = (List<UaActionPitemMship>) uaHelperDao
					.entity(UaActionPitemMship.class)
					.filterE(
							"uaPermissionitemtype.id", permissionItemType.name()).list(); //$NON-NLS-1$
			if (uaActionPitemMship.size() > 0)
				return true;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return false;
	}

	@Override
	public InterceptionCache getInterceptionCache(String clientSystemName) {
		// TODO Auto-generated method stub
		return null;
	}

	private int getIntValue(List<?> listQueryIntResult) {
		if(listQueryIntResult == null)
			return 0;
		if(listQueryIntResult.isEmpty())
			return 0;
		Integer res = (Integer) listQueryIntResult.get(0);
		if(res == null)
			return 0;
		return res;
	}

	@Override
	public boolean getisGroupExist(String groupName) {
		try {
			if (uaHelperDao.entity(UaGroup.class)
					.filterE("groupName", groupName).list().isEmpty())
				return false;
			else
				return true;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return false;
	}

	@Override
	public boolean getisUserExist(String userName) {
		try {
			if (uaHelperDao.entity(UaUser.class).filterE("userName", userName)
					.list().isEmpty())
				return false;
			else
				return true;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return false;
	}

	@Override
	public Set<ActionEnum> getMaybeAllowedToDos(String username,
			ModuleEnum module) {
		User user;
		try {
			user = getUserByName(username);
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
			return null;
		}
		final List<Performed> allowed = getAllowedToDos(user, module, null);

		if (allowed == null) {
			return null;
		}

		List<ActionGroup> allActionGroups = getAllActionGroups();
		Map<String, ActionGroup> actionGroupsById = new HashMap<String, ActionGroup>();
		for (ActionGroup actionGroup : allActionGroups) {
			actionGroupsById.put(actionGroup.getId(), actionGroup);
		}

		List<LightAction> allActions = getLightActions();
		Map<String, Set<ActionEnum>> actionsInGroup = new HashMap<String, Set<ActionEnum>>();
		for (LightAction action : allActions) {
			ActionEnum actionEnum = null;
			try {
				actionEnum = ActionEnum.valueOf(action.getId());
			} catch (Throwable th) {
				continue;
			}
			String actionCategoryId = action.getGroup();
			if (actionCategoryId != null) {
				Set<ActionEnum> actions = actionsInGroup.get(actionCategoryId);
				if (actions == null) {
					actions = new HashSet<ActionEnum>();
					actionsInGroup.put(actionCategoryId, actions);
				}
				actions.add(actionEnum);
			}
		}

		Set<ActionEnum> res = new HashSet<ActionEnum>();

		for (Performed performed : allowed) {
			final Action action = performed.toAction();

			ActionEnum actionEnum = null;
			if (action != null)
				try {
					actionEnum = ActionEnum.valueOf(action.getId());
				} catch (Throwable e) {
					getLogger().warn(e.getMessage());
				}

			if (actionEnum != null) {
				res.add(actionEnum);
			} else {
				final ActionGroup actionCategory = performed.toActionCategory();
				final Set<ActionEnum> actions = actionsInGroup
						.get(actionCategory.id());
				if (actions != null) {
					res.addAll(actions);
				}
			}
		}
		return res;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<User> getNonGroupUsers(String groupId) {
		List<UaUserMembership> uaUserMemberShips;
		List<User> userUsers = new ArrayList<User>();
		User user = null;
		try {
			uaUserMemberShips = (List<UaUserMembership>) uaHelperDao
					.entity(UaUserMembership.class)
					.filterE("uaGroup.id", groupId).list(); //$NON-NLS-1$
			List<UaUser> uaNonUsersGroup = (List<UaUser>) uaHelperDao.entity(
					UaUser.class).list();
			List<UaUserAdditionalInfo> userAdditionalInfo = (List<UaUserAdditionalInfo>) uaHelperDao
					.entity(UaUserAdditionalInfo.class).list();
			
			for (UaUserMembership uaUserMembership : uaUserMemberShips) {
				uaNonUsersGroup.remove(getRefUserById(uaUserMembership
						.getUaUser().getId()));
			}
			for (UaUser uaUser : uaNonUsersGroup) {
				UserInformation userInformation = null;
				HashMap<UserAdditionalInfoField, UserAdditionalInfo> userAddInfo = new HashMap<UserAdditionalInfoField, UserAdditionalInfo>();
				
				if (uaUser.getUaUserInfo() != null) {
					userInformation = new UserInformation();
					userInformation.setId(uaUser.getUaUserInfo().getId());
					userInformation.setEmail(uaUser.getUaUserInfo().getEmail());
					userInformation.setAddress(uaUser.getUaUserInfo()
							.getAdresse());
					userInformation.setTel(uaUser.getUaUserInfo().getTel());
					userInformation.setFirstName(uaUser.getUaUserInfo().getFirstName());
					userInformation.setLastName(uaUser.getUaUserInfo().getLastName());
				}
				
				for(UaUserAdditionalInfo uai :userAdditionalInfo){
					if(uai.getUserId().equals(uaUser.getId())){
						UserAdditionalInfoField userAddInfField = 
								new UserAdditionalInfoField(uai.getField().getId(), uai.getField().getFieldName(), uai.getField().getFieldType());
						
						UserAdditionalInfo userAddInf =
								new UserAdditionalInfo(uai.getId(), uai.getUserId(), userAddInfField, uai.getValue());
						userAddInfo.put(userAddInfField, userAddInf);
					}
				}

				user = new User(uaUser.getId(), uaUser.getUserName(),
						uaUser.getPassword(), uaUser.getEnable(),
						userInformation, uaUser.getInsertdate(),
						uaUser.getChangedate(), uaUser.getUserType(), userAddInfo);
				userUsers.add(user);
			}
			return userUsers;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}
	
	

	@SuppressWarnings("unchecked")
	@Override
	public List<Group> getNonUserGroups(String userId) {
		List<UaUserMembership> uaUserMemberShips;
		List<Group> nonUserGroups = new ArrayList<Group>();
		try {
			uaUserMemberShips = (List<UaUserMembership>) uaHelperDao
					.entity(UaUserMembership.class)
					.filterE("uaUser.id", userId).list(); //$NON-NLS-1$
			List<UaGroup> nonUaGroups = (List<UaGroup>) uaHelperDao.entity(
					UaGroup.class).list();
			for (UaUserMembership uaUserMembership : uaUserMemberShips) {
				nonUaGroups.remove(getRefGroupById(uaUserMembership
						.getUaGroup().getId()));
			}
			if (nonUaGroups != null)
				for (UaGroup uaGroup : nonUaGroups) {
					Group group = new Group(uaGroup.getId(),
							uaGroup.getGroupName(), uaGroup.getEnable(),
							uaGroup.getInsertdate(), uaGroup.getChangedate());
					nonUserGroups.add(group);
				}
			return nonUserGroups;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public List<Action> getNotFeatureAction() {
		try {

			List<UaAction> listUaActions = (List<UaAction>) uaHelperDao
					.entity(UaAction.class).filterE("uaFeature", null).list(); // NON-NLS-1$
			List<Action> listActions = new ArrayList<Action>();
			for (UaAction uaAction : listUaActions) {
				Action action = PersistenceConvertor.toAction(uaAction);
				listActions.add(action);
			}
			return listActions;

		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}

		return null;

	}
	
	@Override
	public List<Group> getGroupsByModule(ModuleEnum moduleEnum) throws UserAdminException{
		List<Group> groups = new ArrayList<Group>();
		List<Performer> performers =_getPerformerByModule(moduleEnum);
		if(performers!=null){
			for (Performer performer : performers) {
				if(performer.isGroup()){
					groups.add(performer.toGroup());
				}
			}
		}
		return groups;
	}
	
	@SuppressWarnings("unchecked")
	public List<User> getUsersByModule(ModuleEnum moduleEnum)throws UserAdminException{
		List<User> users = new ArrayList<User>();
		List<Performer> performers =_getPerformerByModule(moduleEnum);
		List<UaUserAdditionalInfo> userAdditionalInfo = (List<UaUserAdditionalInfo>) uaHelperDao
				.entity(UaUserAdditionalInfo.class).list();
		
		List<UaUser>uaUsers = (List<UaUser>) uaHelperDao.entity(UaUser.class).list();
		Map<String,UserInformation>userInformationsByUserId = new HashMap<>();
		for (UaUser uaUser : uaUsers) {
			if (uaUser.getUaUserInfo() != null) {
				UserInformation userInformation  = new UserInformation();
				userInformation.setId(uaUser.getUaUserInfo().getId());
				userInformation.setEmail(uaUser.getUaUserInfo().getEmail());
				userInformation.setAddress(uaUser.getUaUserInfo().getAdresse());
				userInformation.setTel(uaUser.getUaUserInfo().getTel());
				userInformation.setFirstName(uaUser.getUaUserInfo().getFirstName());
				userInformation.setLastName(uaUser.getUaUserInfo().getLastName());
				userInformationsByUserId.put(uaUser.getUaUserInfo().getId(), userInformation);
			}
		}
		
		if(performers!=null){
			for (Performer performer : performers) {
				if(performer.isUser()){
					User user = performer.toUser();
					HashMap<UserAdditionalInfoField, UserAdditionalInfo> additionalInfo = new HashMap<UserAdditionalInfoField, UserAdditionalInfo>();
					for(UaUserAdditionalInfo uai :userAdditionalInfo){
						if(uai.getUserId().equals(user.getId())){
							UserAdditionalInfoField userAddInfField = 
									new UserAdditionalInfoField(uai.getField().getId(), uai.getField().getFieldName(), uai.getField().getFieldType());
							
							UserAdditionalInfo userAddInf =
									new UserAdditionalInfo(uai.getId(), uai.getUserId(), userAddInfField, uai.getValue());
							additionalInfo.put(userAddInfField, userAddInf);
						}
					}
					user.setAdditionalInfo(additionalInfo);
					user.setUserInformation(userInformationsByUserId.get(user.getId()));
					users.add(user);
				}
			}
		}
		return users;
	}
	
	@SuppressWarnings("unchecked")
	public List<Performer> _getPerformerByModule(ModuleEnum moduleEnum)throws UserAdminException{
	List<Performer> performers = new ArrayList<Performer>();
		
		if(moduleEnum!=null){
			try
			{
				//Get the module having this name
				UaModule module = (UaModule) uaHelperDao.entity(UaModule.class).
						filterE("moduleName", moduleEnum.getModuleName()).single();

				//Get all the Users/groups having Admin access to this module
				List<String> addedUsersIds= new ArrayList<String>();
				List<String> addedGroupsIds = new ArrayList<String>();
				
				List<UaAccessRole> accessRoles = new ArrayList<UaAccessRole>();
				accessRoles = (List<UaAccessRole>) uaHelperDao.entity(UaAccessRole.class).filterE("uaModule.id",module.getId())
						.filterE("uaModuleAccess.name",ModuleAccessEnum.ADMIN.getAccessName()).list();

				if(accessRoles!=null){
					for (UaAccessRole uaAccessRole : accessRoles) {
							UaUser uaUser = uaAccessRole.getUaUser();
							UaGroup uaGroup =uaAccessRole.getUaGroup();
							if(uaUser!=null && !addedUsersIds.contains(uaUser.getId())){
								_checkAddUser(uaUser, performers, addedUsersIds, addedGroupsIds);
							}
							
							if(uaGroup!=null && !addedGroupsIds.contains(uaGroup.getId())){
								_checkAddGroup(uaGroup, performers, addedUsersIds, addedGroupsIds);
							}
					}
				}

				//Get all the Users having permissions on the This module
				List<UaPermissionRule> permissionRules =(List<UaPermissionRule>) uaHelperDao.entity(UaPermissionRule.class).
						filterE("moduleId", module.getId()).list();
				
				if(permissionRules!=null){
					for (UaPermissionRule uaPermissionRule : permissionRules) {
						UaUser uaUser = uaPermissionRule.getUaUser();
						UaGroup uaGroup =uaPermissionRule.getUaGroup();
						
						if(uaUser!=null && !addedUsersIds.contains(uaUser.getId())){
							_checkAddUser(uaUser, performers, addedUsersIds, addedGroupsIds);
						}
						
						if(uaGroup!=null && !addedGroupsIds.contains(uaGroup.getId())){
							_checkAddGroup(uaGroup, performers, addedUsersIds, addedGroupsIds);
						}
					}
				}
			}
			catch(UserAdminException e)
			{
				getLogger().error(">>>> Error while try to getPermorfers ByModule \n"+e.getMessage());
			}
		}
		return performers;
	}
	
	private void _checkAddUser(UaUser uaUser ,List<Performer> performers,List<String> addedUsersIds, List<String> addedGroupsIds){
		if(uaUser!=null && performers!=null && addedUsersIds!=null && addedGroupsIds!=null){
			if(!addedUsersIds.contains(uaUser.getId())){
				User user = _getUser(uaUser);
				performers.add(user);
				addedUsersIds.add(uaUser.getId());
			}
			if(uaUser.getUaUserMemberships()!=null){
				for (UaUserMembership membership : uaUser.getUaUserMemberships()) {
					if(membership.getUaGroup()!=null && !addedGroupsIds.contains(membership.getUaGroup().getId())){
						UaGroup uaGroup = membership.getUaGroup();
						Group group = new  Group(uaGroup.getId(), uaGroup.getGroupName(), 
								uaGroup.getEnable(), uaGroup.getInsertdate(), uaGroup.getChangedate());
						performers.add(group);
						addedGroupsIds.add(uaGroup.getId());
					}
				}
			}

		}
	}
	
	private void _checkAddGroup(UaGroup uaGroup ,List<Performer> performers,List<String> addedUsersIds, List<String> addedGroupsIds){
		if(uaGroup!=null && performers!=null && addedUsersIds!=null && addedGroupsIds!=null){
			if(!addedGroupsIds.contains(uaGroup.getId())){
				Group group = new  Group(uaGroup.getId(), uaGroup.getGroupName(), 
						uaGroup.getEnable(), uaGroup.getInsertdate(), uaGroup.getChangedate());
				performers.add(group);
				addedGroupsIds.add(uaGroup.getId());
			}
			
			if(uaGroup.getUaUserMemberships()!=null){
				for (UaUserMembership membership : uaGroup.getUaUserMemberships()) {
					if(membership.getUaUser()!=null && !addedUsersIds.contains(membership.getUaUser().getId())){
						User user = _getUser(membership.getUaUser());
						performers.add(user);
						addedUsersIds.add(membership.getUaUser().getId());
					}
				}
			}

		}
	}
	@SuppressWarnings("unchecked")
	@Override
	public List<Feature> getOtherFeatures(String featureId) {

		try {
			List<UaFeature> listUaFeatures = (List<UaFeature>) uaHelperDao
					.entity(UaFeature.class).filterNE("id", featureId).list(); // NON-NLS-1$
			List<Feature> listFeatures = new ArrayList<Feature>();
			for (UaFeature uaFeature : listUaFeatures) {
				Feature feature = PersistenceConvertor.toFeature(uaFeature,
						null);
				listFeatures.add(feature);
			}
			return listFeatures;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	private List<UaPackage> getPackageDependencies(String packageId)
			throws UserAdminException {
		List<UaPackageDependency> uaPDependencies = (List<UaPackageDependency>) uaHelperDao
				.entity(UaPackageDependency.class)
				.filterE("uaPackageSrc.id", packageId).list();
		if (uaPDependencies == null)
			return null;
		List<UaPackage> depPackages = new ArrayList<UaPackage>();
		for (UaPackageDependency uaPDependency : uaPDependencies) {
			depPackages.add(uaPDependency.getUaPackageDest());
		}
		return depPackages;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<PermissionRule> getPermissionRules(Performer performer,
			ModuleEnum moduleEnum, PermissionItem itemType) {
		try {
			if (performer == null || moduleEnum == null)
				return null;
			List<PermissionRule> permissionRulesList = new ArrayList<PermissionRule>();
			List<UaPermissionRule> uaPermissionRulesList;
			Filter filterDao;
			filterDao = uaHelperDao.entity(UaPermissionRule.class);
			if (performer.isUser())
				filterDao.filterE("uaUser.id", performer.getId()); //$NON-NLS-1$
			if (performer.isGroup())
				filterDao.filterE("uaGroup.id", performer.getId()); //$NON-NLS-1$
			if (moduleEnum.name() != null)
				filterDao.filterE("moduleId", moduleEnum.name()); //$NON-NLS-1$
			if (itemType != null) {
				filterDao
						.filterE(
								"permissionItemType", itemType.getPermissionItemType().name()); //$NON-NLS-1$
				filterDao.filterE("permissionItemName", itemType.getName()); //$NON-NLS-1$
				if (itemType.getId() != null)
					filterDao.filterE("permissionItemId", itemType.getId()); //$NON-NLS-1$
			}
			uaPermissionRulesList = (List<UaPermissionRule>) filterDao.list();
			if (performer.isUser()) {
				List<UaUserMembership> uaUserMemberships = getUserGroupMembership(performer.toUser()); 
				for (UaUserMembership uaMembership : uaUserMemberships) {
					List<UaPermissionRule> uaPermissionRulesListFromGroup;
					Filter filterDao2;
					filterDao2 = uaHelperDao.entity(UaPermissionRule.class);
					filterDao2.filterE(
							"uaGroup.id", uaMembership.getUaGroup().getId()); //$NON-NLS-1$
					filterDao2.filterE("moduleId", moduleEnum.name()); //$NON-NLS-1$
					if (itemType != null) {
						filterDao2
								.filterE(
										"permissionItemType", itemType.getPermissionItemType().name()); //$NON-NLS-1$
						filterDao2.filterE(
								"permissionItemName", itemType.getName()); //$NON-NLS-1$
						if (itemType.getId() != null)
							filterDao2.filterE(
									"permissionItemId", itemType.getId()); //$NON-NLS-1$
					}

					uaPermissionRulesListFromGroup = (List<UaPermissionRule>) filterDao2
							.list();
					uaPermissionRulesList
							.addAll(uaPermissionRulesListFromGroup);
				}
			}
			for (UaPermissionRule uaPermissionRule : uaPermissionRulesList) {
				UaActionGroup uaActionGroup = uaPermissionRule
						.getUaActionGroup();
				Performed performed = uaPermissionRule.getUaAction() != null ? PersistenceConvertor
						.toAction(uaPermissionRule.getUaAction())
						: uaActionGroup != null ? PersistenceConvertor
								.toActionCategory(uaActionGroup) : null;

				PermissionItem permissionItem = null;
				if (uaPermissionRule.getPermissionItemType() != null)
					permissionItem = new PermissionItem(
							uaPermissionRule.getPermissionItemId(),
							uaPermissionRule.getPermissionItemName(),
							PermissionItemType.valueOf(uaPermissionRule
									.getPermissionItemType()));
				PermissionRule permissionRule = new PermissionRule(
						uaPermissionRule.getId(), performer, performed,
						moduleEnum, permissionItem);
				permissionRulesList.add(permissionRule);
			}
			return permissionRulesList;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	/**********************************************************************/
	/**********************************************************************/
	/************************** PRIVATE METHODS **************************/
	/**********************************************************************/

	private UaAction getRefActionById(String action_id)
			throws UserAdminException {
		UaAction uaAction = (UaAction) uaHelperDao.entity(UaAction.class)
				.filterE("id", action_id).single();
		return uaAction;
	}
	
	

	private UaAction getRefActionByName(String actionName)
			throws UserAdminException {
		UaAction uaAction = (UaAction) uaHelperDao.entity(UaAction.class)
				.filterE("actionName", actionName).single();
		return uaAction;
	}

	private UaActionGroup getRefActionGroupById(String action_group_id)
			throws UserAdminException {
		UaActionGroup uaActionGroup = (UaActionGroup) uaHelperDao
				.entity(UaActionGroup.class).filterE("id", action_group_id)
				.single();
		return uaActionGroup;
	}

	private UaActionGroup getRefActionGroupByName(String actiongroupName)
			throws UserAdminException {
		UaActionGroup uaActionGroup = (UaActionGroup) uaHelperDao
				.entity(UaActionGroup.class)
				.filterE("groupActionName", actiongroupName).single();
		return uaActionGroup;
	}

	private UaFeature getRefFeatureById(String feature_id)
			throws UserAdminException {
		UaFeature uaFeature = (UaFeature) uaHelperDao.entity(UaFeature.class)
				.filterE("id", feature_id).single();
		return uaFeature;
	}

	private UaFeature getRefFeatureByName(String featureName)
			throws UserAdminException {
		UaFeature uaFeature = (UaFeature) uaHelperDao.entity(UaFeature.class)
				.filterE("featureName", featureName).single();
		return uaFeature;
	}

	private UaGroup getRefGroupById(String group_id) throws UserAdminException {
		UaGroup uaGroup = (UaGroup) uaHelperDao.entity(UaGroup.class)
				.filterE("id", group_id).single();
		return uaGroup;
	}

	private UaGroup getRefGroupByName(String group_name)
			throws UserAdminException {
		UaGroup uaGroup = (UaGroup) uaHelperDao.entity(UaGroup.class)
				.filterE("groupName", group_name).single();
		return uaGroup;
	}

	private UaPackage getRefPackageById(String package_id)
			throws UserAdminException {

		UaPackage uaPackage = (UaPackage) uaHelperDao.entity(UaPackage.class)
				.filterE("id", package_id).single();

		return uaPackage;
	}

	private UaPackage getRefPackageByName(String packageName)
			throws UserAdminException {
		UaPackage uaPackage = (UaPackage) uaHelperDao.entity(UaPackage.class)
				.filterE("packageName", packageName).single();
		return uaPackage;
	}

	public UaPermissionRule getRefPermissionRuleById(String permission_Rule_id)
			throws UserAdminException {
		UaPermissionRule uaPermissionRule = (UaPermissionRule) uaHelperDao
				.entity(UaPermissionRule.class)
				.filterE("id", permission_Rule_id).single();
		return uaPermissionRule;
	}

	private UaUser getRefUserById(String user_id) throws UserAdminException {
		UaUser uaUser = (UaUser) uaHelperDao.entity(UaUser.class)
				.filterE("id", user_id).single();
		return uaUser;
	}

	private UaUser getRefUserByName(String userName) throws UserAdminException {
		UaUser uaUser = (UaUser) uaHelperDao.entity(UaUser.class)
				.filterE("userName", userName).single();
		return uaUser;
	}

	private UaUser getRefUserByNameAndPassword(String userName, String password)
			throws UserAdminException {
		UaUser uaUser=null;
		if(userName!=null && password!=null){
		 uaUser = (UaUser) uaHelperDao.entity(UaUser.class)
				.filterE("userName", userName).filterE("password",encoder.encodePassword(password, null))
				.single();
		}

		return uaUser;
	}

	@Override
	public boolean getRuleAdminComingFromGroup(User user, ModuleEnum moduleEnum) {
		try {
			UaAccessRole UaAccessRole = (UaAccessRole) uaHelperDao
					.entity(UaAccessRole.class)
					.filterE("uaUser.id", user.getId()).filterE("uaModule.id", moduleEnum.name()).single(); //$NON-NLS-1$ //$NON-NLS-2$
			if (UaAccessRole == null) {
				return true;
			}
			return false;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return false;
	}

	private static String SQL_QUERY_SELECT_MODULE_ACTIONS =
	"select UA_ACTION.ID, ACTION_NAME, GROUP_ID from UA_ACTION inner join UA_ACTION_MODULE_MEMBERSHIP on UA_ACTION_MODULE_MEMBERSHIP.ACTION_ID = UA_ACTION.ID where UA_ACTION.ENABLE <> 0 and MODULE_ID = :module";
	
	private static String SQL_QUERY_SELECT_MODULE_PITEM_ACTIONS = 
	"select UA_ACTION.ID, ACTION_NAME, GROUP_ID from UA_ACTION inner join UA_ACTION_MODULE_MEMBERSHIP on UA_ACTION_MODULE_MEMBERSHIP.ACTION_ID = UA_ACTION.ID inner join UA_ACTION_PITEM_MSHIP on UA_ACTION_PITEM_MSHIP.ACTION_ID = UA_ACTION.ID where UA_ACTION.ENABLE <> 0 and MODULE_ID = :module and PERMISSION_ITEM_ID = :pitemtype";
	
	@Override
	public List<Performed> getSupportedToDos(ModuleEnum moduleEnum,
			PermissionItemType itemType, boolean detailedActions) {
		try {
			if (moduleEnum == null)
				return null;
			
			String sqlQuery = "";
			HashMap<String, Object> params = new HashMap<String, Object>();
			params.put("module", moduleEnum.name());
			if (itemType == null) {
				sqlQuery = SQL_QUERY_SELECT_MODULE_ACTIONS;
			}
			else {
				params.put("pitemtype",itemType.name());
				sqlQuery = SQL_QUERY_SELECT_MODULE_PITEM_ACTIONS;
			}
			
			List<?> idNameGroupList = uaHelperDao.executeSqlSelectQuery(sqlQuery, params);
			List<ActionGroup> allActionGroups = getAllActionGroups();
			
			List<Action> actions = PersistenceConvertor.idNameGroupToActions(idNameGroupList, allActionGroups);
			
			List<Performed> supportedToDos = new ArrayList<Performed>();
			Set<Performed> actionGroups = new HashSet<Performed>();
			Set<String> groupIds = new HashSet<String>();
			
			for (Action action : actions) {
				if (action.getActionGroup() == null)
					continue;
				supportedToDos.add(action);
				
				if (!groupIds.contains(action.getActionGroup().getId())) {
					ActionGroup actionCategory = action.getActionGroup();
					groupIds.add(action.getActionGroup().getId());
					actionGroups.add(actionCategory);
				}
				
			}
			
			supportedToDos.addAll(actionGroups);
			return supportedToDos;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Action> getUncategorizedActions() {
		try {
			List<UaAction> listUaActions = (List<UaAction>) uaHelperDao
					.entity(UaAction.class)
					.filterE("uaActionGroup", null).list(); //$NON-NLS-1$
			List<UaAction> listUaActionsNewReleaseGroup = (List<UaAction>) uaHelperDao
					.entity(UaAction.class)
					.filterE("uaActionGroup.id", "NEW_RELEASE").list();
			listUaActions.addAll(listUaActionsNewReleaseGroup);
			List<Action> listActions = new ArrayList<Action>();
			for (UaAction uaAction : listUaActions) {
				Action action = PersistenceConvertor.toAction(uaAction);
				listActions.add(action);
			}
			return listActions;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@Override
	public User getUserById(String userId) {
		User user = null;
		LDAPSecuritySettings sec = getLDAPSettings();
		if(sec.isLdapEnabled()){
			ldap.setConnectionSettings(sec.getLdapServer(), sec.getManagerDN(), sec.getManagerPassword(), sec.getUserSearchBase(), sec.getUserSearchFilter(), sec.getGroupSearchBase());
			user=ldap.getUserByUserName(userId);
			return user;
		}else{
		try {
			UaUser uauser = getRefUserById(userId);
			UserInformation userInformation = null;
			if (uauser != null && uauser.getUaUserInfo() != null) {
				userInformation = new UserInformation();
				userInformation.setId(uauser.getUaUserInfo().getId());
				userInformation.setFirstName(uauser.getUaUserInfo()
						.getFirstName());
				userInformation.setLastName(uauser.getUaUserInfo()
						.getLastName());
				userInformation.setEmail(uauser.getUaUserInfo().getEmail());
				userInformation.setAddress(uauser.getUaUserInfo().getAdresse());
				userInformation.setTel(uauser.getUaUserInfo().getTel());
				userInformation.setFilepath(uauser.getUaUserInfo()
						.getFilepath());
			}
			if (uauser != null){
				@SuppressWarnings("unchecked")
				List<UaUserAdditionalInfo> userAdditionalInfo = (List<UaUserAdditionalInfo>) uaHelperDao
						.entity(UaUserAdditionalInfo.class).filterE("userId", userId).list();

				HashMap<UserAdditionalInfoField, UserAdditionalInfo> userAddInfo = new HashMap<UserAdditionalInfoField, UserAdditionalInfo>();

				for(UaUserAdditionalInfo uai :userAdditionalInfo){
						UserAdditionalInfoField userAddInfField = 
								new UserAdditionalInfoField(uai.getField().getId(), uai.getField().getFieldName(), uai.getField().getFieldType());
						
						UserAdditionalInfo userAddInf =
								new UserAdditionalInfo(uai.getId(), uai.getUserId(), userAddInfField, uai.getValue());
						userAddInfo.put(userAddInfField, userAddInf);
				}
				
				user = new User(uauser.getId(), uauser.getUserName(),
						uauser.getPassword(), uauser.getEnable(),
						userInformation, uauser.getInsertdate(),
						uauser.getChangedate(), uauser.getUserType(),userAddInfo);
			}
			
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		}
		return user;
	}

	@Override
	public User getUserByName(String userName) throws UserAdminException {
		User user = null;
		try {
			UaUser uauser = getRefUserByName(userName);
			UserInformation userInformation = null;
			
			if (uauser != null && uauser.getUaUserInfo() != null) {
				userInformation = new UserInformation();
				userInformation.setId(uauser.getUaUserInfo().getId());
				userInformation.setEmail(uauser.getUaUserInfo().getEmail());
				userInformation.setAddress(uauser.getUaUserInfo().getAdresse());
				userInformation.setTel(uauser.getUaUserInfo().getTel());
				userInformation.setFilepath(uauser.getUaUserInfo()
						.getFilepath());
				userInformation.setFirstName(uauser.getUaUserInfo().getFirstName());
				userInformation.setLastName(uauser.getUaUserInfo().getLastName());
			}
			if (uauser != null){
				@SuppressWarnings("unchecked")				
				List<UaUserAdditionalInfo> userAdditionalInfo = (List<UaUserAdditionalInfo>) uaHelperDao
						.entity(UaUserAdditionalInfo.class).filterE("userId", uauser.getId()).list();
				HashMap<UserAdditionalInfoField, UserAdditionalInfo> userAddInfo = new HashMap<UserAdditionalInfoField, UserAdditionalInfo>();
				
				for(UaUserAdditionalInfo uai :userAdditionalInfo){
					UserAdditionalInfoField userAddInfField = 
							new UserAdditionalInfoField(uai.getField().getId(), uai.getField().getFieldName(), uai.getField().getFieldType());
					
					UserAdditionalInfo userAddInf =
							new UserAdditionalInfo(uai.getId(), uai.getUserId(), userAddInfField, uai.getValue());
					userAddInfo.put(userAddInfField, userAddInf);
				}
				
				user = new User(uauser.getId(), uauser.getUserName().trim(),
						uauser.getPassword(), uauser.getEnable(),
						userInformation, uauser.getInsertdate(),
						uauser.getChangedate(), uauser.getUserType(),userAddInfo );
			}
			return user;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<UserEvent> getUserEvents(UserEventFilter filter) {

		Filter daoFilter;
		List<UserEvent> userEventList = new ArrayList<UserEvent>();
		try {
			daoFilter = uaHelperDao.entity(UaUserEvent.class);

			if (filter.getUserNameFilter() != null)
				daoFilter = daoFilter.filterE(
						"userName", filter.getUserNameFilter()); //$NON-NLS-1$
			if (filter.getActionFilter() != null)
				daoFilter = daoFilter.filterE(
						"uaAction.id", filter.getActionFilter()); //$NON-NLS-1$
			if (filter.getActionCategoryFilter() != null)
				daoFilter = daoFilter.filterE(
						"uaAction.uaActionGroup.groupActionName", filter.getActionCategoryFilter()); //$NON-NLS-1$
			if (filter.getObjectTypeFilter() != null)
				daoFilter = daoFilter.filterE(
						"objectType", filter.getObjectTypeFilter()); //$NON-NLS-1$
			if (filter.getObjectNameFilter() != null)
				daoFilter = daoFilter.filterE(
						"objectName", filter.getObjectNameFilter()); //$NON-NLS-1$
			if (filter.getVersionNameFilter() != null)
				daoFilter = daoFilter.filterE(
						"versionName", filter.getVersionNameFilter()); //$NON-NLS-1$
			if (filter.getModuleFilter() != null)
				daoFilter.filterE("moduleId", filter.getModuleFilter()); //$NON-NLS-1$
			if (filter.getProjetNameFilter() != null)
				daoFilter = daoFilter.filterE(
						"projetName", filter.getProjetNameFilter()); //$NON-NLS-1$
			if (filter.getRegionNameFilter() != null)
				daoFilter = daoFilter.filterE(
						"regionName", filter.getRegionNameFilter()); //$NON-NLS-1$
			if (filter.getZoneNameFilter() != null)
				daoFilter = daoFilter.filterE(
						"zoneName", filter.getZoneNameFilter()); //$NON-NLS-1$
			if (filter.getDateFromFilter() != null
					|| filter.getDateToFilter() != null)
				daoFilter = daoFilter.filterBetween(
						"eventdate", filter.getDateFromFilter(), //$NON-NLS-1$
						filter.getDateToFilter());
			daoFilter.asc("eventdate"); //$NON-NLS-1$

			List<UaUserEvent> uaUserEvents = (List<UaUserEvent>) daoFilter
					.list();
			for (UaUserEvent uaUserEvent : uaUserEvents) {
				UserEvent userEvent = new UserEvent(uaUserEvent.getId(),
						uaUserEvent.getUserName(), uaUserEvent.getUaAction()
								.getId(),  uaUserEvent.getUaAction() != null && uaUserEvent.getUaAction().getUaActionGroup() != null ?  uaUserEvent.getUaAction().getUaActionGroup().getGroupActionName() : null,
						uaUserEvent.getObjectType(),
						uaUserEvent.getObjectName(), uaUserEvent.getModuleId(),
						uaUserEvent.getVersionName(),
						uaUserEvent.getProjetName(),
						uaUserEvent.getRegionName(), uaUserEvent.getZoneName(),
						uaUserEvent.getDetails(),
						uaUserEvent.getEventdate());
				userEventList.add(userEvent);
			}

			return userEventList;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Group> getUserGroups(String userId) {
		List<Group> userGroups = new ArrayList<Group>();
		LDAPSecuritySettings sec = getLDAPSettings();
		if(sec.isLdapEnabled()){
			ldap.setConnectionSettings(sec.getLdapServer(), sec.getManagerDN(), sec.getManagerPassword(), sec.getUserSearchBase(), sec.getUserSearchFilter(), sec.getGroupSearchBase());
			userGroups=ldap.getLDAPuserGroups(userId);
			return userGroups;
		}else{
		List<UaUserMembership> uaUserMemberShips;
		
		Set<String> groupIds = new HashSet<String>(); 
		try {
			uaUserMemberShips = (List<UaUserMembership>) uaHelperDao
					.entity(UaUserMembership.class)
					.filterE("uaUser.id", userId).list(); //$NON-NLS-1$
			for (UaUserMembership uaUserMembership : uaUserMemberShips) {
				UaGroup uaGroup = getRefGroupById(uaUserMembership.getUaGroup()
						.getId());
				Group group = new Group(uaGroup.getId(),
						uaGroup.getGroupName(), uaGroup.getEnable(),
						uaGroup.getInsertdate(), uaGroup.getChangedate());
				if(!groupIds.contains(group.getId())){
					userGroups.add(group);
					groupIds.add(group.getId());
				}
					
			}
			// get all deduced groups but don't over-write the actual ones in case of intersection.
			Set<String> tempSet = new HashSet<String>(groupIds); 
			for(String groupId : tempSet){
				List<Group> deducedGroups = getGroupRelation(groupId, RelationshipTypeEnum.REPORTING_TO);
				if(deducedGroups!=null && deducedGroups.size()>0)
					for (Group group2 : deducedGroups) {
						if(!groupIds.contains(group2.getId())){
							group2.setDeduced(true);
							userGroups.add(group2);
							groupIds.add(group2.getId());
						}
					}
			}
			return userGroups;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		}
		return null;
	}

	@Override
	public UserPermissionCache getUserPermissionCache(User user) {
		List<PermissionRule> permissionRules = getAllPermissionRules(user);
		HashMap<ModuleEnum, ModuleAccessEnum> moduleAccesses = getAllAccessRoles(user);
		List<LightAction> allCurentActions = getLightActions();
		UserPermissionCache res = new UserPermissionCache(user, moduleAccesses,
				permissionRules, allCurentActions);
		return res;
	}

	@Override
	public ModuleAccessEnum getUserRoleForModule(String username,
			ModuleEnum module) {
		User user;
		try {
			user = getUserByName(username);
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
			return null;
		}
		ModuleAccessEnum moduleAccess = getAccessRole(user, module);
		return moduleAccess;
	}

	private boolean hasPermissionRules(Performer performer, ModuleEnum module) {
		if (performer == null)
			return false;
		List<PermissionRule> permissionsPerModule = getPermissionRules(
				performer, module, null);
		return permissionsPerModule != null && !permissionsPerModule.isEmpty();
	}

	@Override
	public int login(String userName, String password)
			throws UserAdminException {
		UaUser uaUser = getRefUserByNameAndPassword(userName, password);
		if (uaUser != null) {
			return LOGIN_SUCCESS;
		}
		return LOGIN_FAILED;
	}

	@Override
	public void logout(String userId) {
		// DO Nothing here.
	}

	@Override
	public void removeActionFromActionCategory(String actionId,
			String actionCategoryId,String changedBy) {
		UaAction uaAction = _removeActionFromActionCategory(actionId, actionCategoryId);
		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.REMOVE_ACTION_FROM_ACTION_CATEGORY().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
		userEvent.setDetails(uaAction.getId());
		createUserEvent(userEvent);
	}
	
	private UaAction _removeActionFromActionCategory(String actionId,
			String actionCategoryId) {
		UaAction uaAction =null;
		try {
			uaAction = (UaAction) uaHelperDao.entity(UaAction.class)
					.filterE("id", actionId).single(); //$NON-NLS-1$
			if (uaAction != null) {
				uaAction.setUaActionGroup(null);
				uaHelperDao.update(uaAction);
			}
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return uaAction;
	}
	@Override
	public void removeActionsFromActionCategory(Set<String> actionsIds, String actionCategoryId,String changedBy) throws UserAdminException{
		
		if(actionsIds==null || actionCategoryId==null){
			throw new UserAdminException("Missing input...");
		}
		List<String> actionNamesList = new ArrayList<>();
		for (String actionId : actionsIds) {
			UaAction uaAction = this._removeActionFromActionCategory(actionId, actionCategoryId);
			actionNamesList.add(uaAction.getId());
		}
		UaActionGroup uaActionGroup = (UaActionGroup) uaHelperDao
				.entity(UaActionGroup.class)
				.filterE("id", actionCategoryId).single();
		String actionNames = actionNamesList.stream().collect(Collectors.joining(","));
//		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.REMOVE_ACTION_FROM_ACTION_CATEGORY().toSting(), null, null, ModuleEnum.UA.name(), null, null, null, null);
		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.REMOVE_ACTION_FROM_ACTION_CATEGORY().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);

		userEvent.setObjectName(uaActionGroup.getGroupActionName());
		userEvent.setDetails(actionNames);
		createUserEvent(userEvent);
	}

	public void removeActionFromFeature(String actionId, String id) {
		try {
			UaAction uaAction = (UaAction) uaHelperDao.entity(UaAction.class)
					.filterE("id", actionId).single(); //$NON-NLS-1$
			if (uaAction != null) {
				uaAction.setUaFeature(null);
				uaHelperDao.update(uaAction);
			}
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public void removeUserFromGroup(String userId, String groupId,String changedBy) {
		try {
			Filter filterDao = uaHelperDao.entity(UaUserMembership.class);
			filterDao.filterE("uaUser.id", userId);
			filterDao.filterE("uaGroup.id", groupId);
			List<UaUserMembership> uaUserMemberships = (List<UaUserMembership>) filterDao
					.list();
			for (UaUserMembership uaUserMembership : uaUserMemberships)
				uaHelperDao.delete(uaUserMembership);
			UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.REMOVE_USER_FROM_GROUP().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
			userEvent.setObjectName(userId);
			userEvent.setDetails(groupId);
			createUserEvent(userEvent);
			
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		
		auditLog.debug("User memberShip has" + userId + "&" + groupId + "was removed by: "+changedBy); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
	}

	@Override
	public void resetPassword(String userId, String newPass,String changedBy) {
		try {
			UaUser uaUser = (UaUser) uaHelperDao.entity(UaUser.class)
					.filterE("id", userId).single(); //$NON-NLS-1$
			uaUser.setPassword(newPass);
			uaHelperDao.save(uaUser);
			UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.RESET_PASSWORD().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
			userEvent.setDetails(uaUser.getUserName());
			createUserEvent(userEvent);
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
	}

	public void saveFeatureActions(String featureId, List<String> actionIds)
			throws UserAdminException {

		UaFeature uaFeature = (UaFeature) uaHelperDao.entity(UaFeature.class)
				.filterE("id", featureId).single();
		List<UaAction> existingActions = uaFeature.getUaActions();
		if (existingActions != null) {
			for (UaAction existingAction : existingActions) {
				existingAction.setUaFeature(null);
				uaHelperDao.update(existingAction);
			}
			uaFeature.setUaActions(null);
			uaHelperDao.update(uaFeature);
		}
		for (String actionId : actionIds) {
			UaAction uaAction = (UaAction) uaHelperDao.entity(UaAction.class)
					.filterE("id", actionId).single();
			uaAction.setUaFeature(uaFeature);
			uaHelperDao.update(uaAction);
		}

	}

	@Override
	public void saveFeatureDependencies(String feature_idsrc,
			List<String> featureIddest) throws UserAdminException {

		@SuppressWarnings("unchecked")
		List<UaFeatureDependency> existingDependencies = (List<UaFeatureDependency>) uaHelperDao
				.entity(UaFeatureDependency.class)
				.filterE("uaFeatureSrc.id", feature_idsrc).list();

		if (existingDependencies != null) {
			for (UaFeatureDependency existingDependency : existingDependencies) {
				uaHelperDao.delete(existingDependency);
			}
		}

		UaFeature srcFeature = (UaFeature) uaHelperDao.entity(UaFeature.class)
				.filterE("id", feature_idsrc).single();

		for (String featureDestId : featureIddest) {
			UaFeature destFeature = (UaFeature) uaHelperDao
					.entity(UaFeature.class).filterE("id", featureDestId)
					.single();
			UaFeatureDependency uaFeatureDependency = new UaFeatureDependency(
					srcFeature, destFeature);
			uaHelperDao.save(uaFeatureDependency);
		}

	}

	@Override
	public void saveFeatureTechnicalDocs(String featureId, Topic topic) {
		try {
			UaFeature uaFeature = (UaFeature) uaHelperDao
					.entity(UaFeature.class).filterE("id", featureId).single();

			UaTopic existingTopic = uaFeature.getUaTopic();
			if (existingTopic != null) {
				uaFeature.setUaTopic(null);
				uaHelperDao.update(uaFeature);
			}
			if (uaFeature != null) {
				UaTopic uaTopic = new UaTopic();
				uaTopic.setId(IdGenerator.generateGUID());
				uaTopic.setFeatureDescription(topic.getFeatureDescription());
				uaTopic.setFeatureUserGuide(topic.getFeatureUserGuide());
				uaTopic.setFeatureVTP(topic.getFeatureVTP());

				uaHelperDao.save(uaTopic);
				uaFeature.setUaTopic(uaTopic);
				uaHelperDao.update(uaFeature);
			}

		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}

	}

	
	@Override
	public void saveFeaturesOrder(List<String> featureIds) throws UserAdminException {
		int x=1;
		for(String featureId : featureIds){
			UaFeature uaFeature = (UaFeature) uaHelperDao.entity(UaFeature.class).filterE("id", featureId).single();
			uaFeature.setOrderIndex(x++);
			uaHelperDao.update(uaFeature);
		}
	}
	
	@Override
	public void savePackagesOrder(List<String> packageIds) throws UserAdminException {
		int k=1;
			for(String packageId : packageIds){
				UaPackage uaPackage =(UaPackage) uaHelperDao.entity(UaPackage.class).filterE("id",packageId).single();
				uaPackage.setOrderIndex(k++);
				uaHelperDao.update(uaPackage);
			}
	}	
	
	@SuppressWarnings("unchecked")
	@Override
	public void savePackageDependencies(String packageDepenSrcid,
			List<String> packageDestIds) throws UserAdminException {

		List<UaPackageDependency> existingDependencies = (List<UaPackageDependency>) uaHelperDao
				.entity(UaPackageDependency.class)
				.filterE("uaPackageSrc.id", packageDepenSrcid).list();

		if (existingDependencies != null) {
			for (UaPackageDependency existingDependency : existingDependencies) {
				uaHelperDao.delete(existingDependency);
			}
		}

		UaPackage srcPackage = (UaPackage) uaHelperDao.entity(UaPackage.class)
				.filterE("id", packageDepenSrcid).single();

		for (String packageDestId : packageDestIds) {
			UaPackage destPackage = (UaPackage) uaHelperDao
					.entity(UaPackage.class).filterE("id", packageDestId)
					.single();
			UaPackageDependency uaPackageDependency = new UaPackageDependency(
					srcPackage, destPackage);
			uaHelperDao.save(uaPackageDependency);
		}
	}

	
	@SuppressWarnings("unchecked")
	@Override
	public List<FPackage> getOtherPackages(String packageId) {
		
		
		try {
			List<UaPackage> listUaPackages = (List<UaPackage>) uaHelperDao.entity(UaPackage.class).filterNE("id", packageId).list();// NON-NLS-1$
			List<FPackage> listFPackages = new ArrayList<FPackage>();
			for(UaPackage uaPackage : listUaPackages){
				FPackage fPackage = PersistenceConvertor.toFeaturePackage(uaPackage, null);
				listFPackages.add(fPackage);
			}
			return listFPackages;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		
		
		return null;
	}

	
	@SuppressWarnings("unchecked")
	@Override
	public List<FPackage> getFPackageDepends(String packageId)throws UserAdminException {
			
		List<UaPackageDependency> uaFPackageDepends = (List<UaPackageDependency>) uaHelperDao.entity(UaPackageDependency.class).filterE("uaPackageSrc.id", packageId).list();
		List<FPackage> fPackageDepends = new ArrayList<FPackage>();
		for(UaPackageDependency uaFPackageDepend : uaFPackageDepends){
			uaFPackageDepend.getUaPackageDest();
			FPackage fPackage = PersistenceConvertor.toFeaturePackage(uaFPackageDepend.getUaPackageDest(), null);
			fPackageDepends.add(fPackage);
		}

		return fPackageDepends;
	}

	
	@Override
	public String getFeatureUserGuide(String featureId) throws UserAdminException{
		
		UaFeature uaFeature = (UaFeature) uaHelperDao.entity(UaFeature.class).filterE("id", featureId).single();
		String userGuide = null;
		if(uaFeature.getUaTopic() != null){
		userGuide = uaFeature.getUaTopic().getFeatureUserGuide();
		
		return userGuide;
	}
		return null;
		
	}
	
	
	@Override
	public String getFeatureDescription(String featureId) throws UserAdminException {
		
		UaFeature uaFeature = (UaFeature) uaHelperDao.entity(UaFeature.class).filterE("id", featureId).single();
		String description = null;
		if(uaFeature.getUaTopic() !=null){
			description = uaFeature.getUaTopic().getFeatureDescription();
			return description;
		}
		
		return null;
	}
	
	
	public String getFeatureVTP(String featureId) throws UserAdminException {
		
		UaFeature uaFeature = (UaFeature) uaHelperDao.entity(UaFeature.class).filterE("id", featureId).single();
		String vtp = null;
		if(uaFeature.getUaTopic() != null){
			vtp = uaFeature.getUaTopic().getFeatureVTP();
			return vtp;
		}
		
		return null;
	}
		
	@Override
	public boolean getIsImageExist(String imageId) {
		boolean exists = false;
		try {
			exists = uaHelperDao.entity(UaImage.class).filterE("id", imageId).exist();
		}
		catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return exists;
	}
	
	@Override
	public String saveImage(Image image) {
		try {
			String id = Image.getImageId(image);
			boolean exists = uaHelperDao.entity(UaImage.class).filterE("id", id).exist();
			if(!exists) {
				UaImage uaImage = new UaImage();
				uaImage.setId(id);
				uaImage.setImageName(image.getImageName());
				uaImage.setImage(image.getImage());
				uaHelperDao.save(uaImage);
			}
			else {
				UaImageLight uaImage = new UaImageLight();
				uaImage.setId(id);
				uaImage.setImageName(image.getImageName());
				uaHelperDao.update(uaImage);
			}
			return id;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}
	
	@Override
	public Image getImage(String imageId) throws UserAdminException{
		UaImage uaImage = (UaImage) uaHelperDao.entity(UaImage.class).filterE("id", imageId).single();
			if(uaImage!=null && uaImage.getImage() !=null){
				Image img = new Image(uaImage.getId(),uaImage.getImageName(),uaImage.getImage());
				return img;
			}
		return null;
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public List<String> getActionsForUser(String userId, Optional<List<String>> modules) {		
		try{

//			SQL QUERY			
//			select a.id,a.group_id,p.user_id,p.user_group_id,p.moduleid,am.module_id from ua_action a, ua_permission_rule p,ua_action_module_membership am 
//			where (a.id=p.action_id or a.group_id=p.group_action_id) 
//			and a.id=am.action_id
//			and am.module_id=p.moduleid
//			and am.module_id in ('FIXED_NETWORK')
//			and p.user_id='mchami'
			
			Set<String> actions = new HashSet<>();		
			HashMap<String, Object> params = new HashMap<String, Object>();
			params.put("userId", userId);
						
						
			String selectQuery = "select distinct a.id from UaAction a, UaPermissionRule p, UaActionModuleMembership am";
			selectQuery += " where (a.id=p.uaAction.id or a.uaActionGroup.id=p.uaActionGroup.id) and a.id=am.uaAction.id and am.uaModule.id=p.moduleId and p.uaUser.id=:userId";
			
			if(modules.isPresent() && !modules.get().isEmpty()){
				params.put("modules", modules.get());
				selectQuery +=" and am.uaModule.id in (:modules)";
			}
			
			List<String> results = (List<String>)uaHelperDao.executeSelectQuery(selectQuery, params);
			
			if(results != null){
				for(String row : results){
					if(row != null)
						actions.add(row);
//					System.out.println(Arrays.asList(row));
				}
			}
			
//			SQL QUERY
//			select ar.user_id,ar.group_id,am.action_id,am.module_id from ua_access_role ar, ua_action_module_membership am
//			where am.module_id=ar.module_id 
//			and ar.module_access_id='ADMIN'
//			and am.module_id in ('FIXED_NETWORK') 
//			and ar.user_id='majouz'

			params = new HashMap<String, Object>();
			params.put("userId", userId);
			params.put("moduleAccessId", "ADMIN");
			
			selectQuery = "select  distinct am.uaAction.id from UaAccessRole ar, UaActionModuleMembership am ";
			selectQuery += " where am.uaModule.id=ar.uaModule.id and ar.uaModuleAccess.id= :moduleAccessId and ar.uaUser.id= :userId";
			
			if(modules.isPresent() && !modules.get().isEmpty()){
				params.put("modules", modules.get());
				selectQuery +=" and am.uaModule.id in (:modules)";
			}

			results = (List<String>)uaHelperDao.executeSelectQuery(selectQuery, params);
			
			if(results != null){
				for(String row : results){
					if(row != null)
						actions.add(row);
//					System.out.println(Arrays.asList(row));
				}
			}
			return actions.stream().collect(Collectors.toList());
		}
		catch(Exception exception) {
			getLogger().error(exception.getMessage(), exception);
		}
		return Collections.emptyList();
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<String> getActionsForGroups(List<String> groups, Optional<List<String>> modules) {
		try{

//			SQL QUERY			
//			select a.id,a.group_id,p.user_id,p.user_group_id,p.moduleid,am.module_id from ua_action a, ua_permission_rule p,ua_action_module_membership am 
//			where (a.id=p.action_id or a.group_id=p.group_action_id) 
//			and a.id=am.action_id
//			and am.module_id=p.moduleid
//			and p.user_group_id in ('Superprofile')
			
			Set<String> actions = new HashSet<>();		
			HashMap<String, Object> params = new HashMap<String, Object>();
			params.put("groups", groups);
						
						
			String selectQuery = "select distinct a.id from UaAction a, UaPermissionRule p, UaActionModuleMembership am";
			selectQuery += " where (a.id=p.uaAction.id or a.uaActionGroup.id=p.uaActionGroup.id) and a.id=am.uaAction.id and am.uaModule.id=p.moduleId and p.uaGroup.id in (:groups)";
			
			if(modules.isPresent() && !modules.get().isEmpty()){
				params.put("modules", modules.get());
				selectQuery +=" and am.uaModule.id in (:modules)";
			}
			
			List<String> results = (List<String>)uaHelperDao.executeSelectQuery(selectQuery, params);
			
			if(results != null){
				for(String row : results){
					if(row != null)
						actions.add(row);
//					System.out.println(Arrays.asList(row));
				}
			}
			
//			SQL QUERY
//			select ar.user_id,ar.group_id,am.action_id,am.module_id from ua_access_role ar, ua_action_module_membership am
//			where am.module_id=ar.module_id 
//			and ar.module_access_id='ADMIN'
//			and am.module_id in ('FIXED_NETWORK')
//			and ar.group_id in ('OMANTEL ACCOUNT MANAGERS')

			params = new HashMap<String, Object>();
			params.put("groups", groups);
			params.put("moduleAccessId", "ADMIN");
			
			selectQuery = "select  distinct am.uaAction.id from UaAccessRole ar, UaActionModuleMembership am ";
			selectQuery += " where am.uaModule.id=ar.uaModule.id and ar.uaModuleAccess.id= :moduleAccessId and ar.uaGroup.id in (:groups)";
					
			if(modules.isPresent() && !modules.get().isEmpty()){
				params.put("modules", modules.get());
				selectQuery +=" and am.uaModule.id in (:modules)";
			}

			results = (List<String>)uaHelperDao.executeSelectQuery(selectQuery, params);
			
			if(results != null){
				for(String row : results){
					if(row != null)
						actions.add(row);
//					System.out.println(Arrays.asList(row));
				}
			}
			return actions.stream().collect(Collectors.toList());
		}
		catch(Exception exception) {
			getLogger().error(exception.getMessage(), exception);
		}
		return Collections.emptyList();
	}
	
	private List<Group> getExceptionalUserGroups(String userId){
		try{
			return getUserGroups(userId).stream().distinct().collect(Collectors.toList());
		}
		catch(Exception e){
			return Collections.emptyList();
		}
	}
	
	@Override
	public List<String> getGrantedPrivilegesForUser(String userId, Optional<List<String>> modules) {
		Set<String> privileges = new HashSet<>();
		privileges.addAll(getActionsForUser(userId, modules));
		
		List<String> groups = getExceptionalUserGroups(userId).stream().map(Group::getId).collect(Collectors.toList());
		if(!groups.isEmpty())
			privileges.addAll(getActionsForGroups(groups, modules));
			
		
		return privileges.stream().collect(Collectors.toList());
	}

	@SuppressWarnings("unchecked")
	@Override
	public ActionMapping getActionMapping(String actionId, Optional<List<String>> modules) {
		try{

//			SQL QUERY			
//			select a.id,a.group_id,p.user_id,p.user_group_id,p.moduleid,am.module_id from ua_action a, ua_permission_rule p,ua_action_module_membership am 
//			where (a.id=p.action_id or a.group_id=p.group_action_id) 
//			and a.id=am.action_id
//			and am.module_id=p.moduleid
//			and am.module_id in ('FIXED_NETWORK')
//			and a.id='BUSINESS_PROCESS_ADMIN_ACTION'

			ActionMapping am = new ActionMapping(actionId);		
			HashMap<String, Object> params = new HashMap<String, Object>();
			params.put("privilegeId", actionId);
						
						
			String selectQuery = "select p.uaUser.id, p.uaGroup.id from UaAction a, UaPermissionRule p, UaActionModuleMembership am";
			selectQuery += " where (a.id=p.uaAction.id or a.uaActionGroup.id=p.uaActionGroup.id) and a.id=am.uaAction.id  and am.uaModule.id=p.moduleId and a.id=:privilegeId";
			
			if(modules.isPresent() && !modules.get().isEmpty()){
				params.put("modules", modules.get());
				selectQuery +=" and am.uaModule.id in (:modules)";
			}
			
			List<Object[]> results = (List<Object[]>)uaHelperDao.executeSelectQuery(selectQuery, params);
			
			if(results != null){
				for(Object[] row : results){
					if(row[0] != null)
						am.addUser(row[0].toString());
					if(row[1] != null)
						am.addGroup(row[1].toString());
//					System.out.println(Arrays.asList(row));
				}
			}
			
//			SQL QUERY
//			select ar.user_id,ar.group_id,am.action_id,am.module_id from ua_access_role ar, ua_action_module_membership am
//			where am.module_id=ar.module_id 
//			and ar.module_access_id='ADMIN'
//			and am.module_id in ('FIXED_NETWORK')
//			and am.action_id ='BUSINESS_PROCESS_ADMIN_ACTION' 
			params = new HashMap<String, Object>();
			params.put("privilegeId", actionId);
			params.put("moduleAccessId", "ADMIN");
			
			selectQuery = "select  ar.uaUser.id, ar.uaGroup.id from UaAccessRole ar, UaActionModuleMembership am ";
			selectQuery += " where am.uaAction.id= :privilegeId and am.uaModule.id=ar.uaModule.id and ar.uaModuleAccess.id= :moduleAccessId";
					
			if(modules.isPresent() && !modules.get().isEmpty()){
				params.put("modules", modules.get());
				selectQuery +=" and am.uaModule.id in (:modules)";
			}

			results = (List<Object[]>)uaHelperDao.executeSelectQuery(selectQuery, params);
			
			if(results != null){
				for(Object[] row : results){
					if(row[0] != null)
						am.addUser(row[0].toString());
					if(row[1] != null)
						am.addGroup(row[1].toString());
//					System.out.println(Arrays.asList(row));
				}
			}
			return am;
		}
		catch(Exception exception) {
			getLogger().error(exception.getMessage(), exception);
		}
		return null;

	}

	
	public List<String> getImageIdsByName(String imageName)  {
		try {
			HashMap<String, Object> params = new HashMap<String, Object>();
			params.put("imageName", imageName);
			String selectQuery = "select im.id from UaImage im where im.ImageName = :imageName";
			@SuppressWarnings("unchecked")
			List<String> res = (List<String>) uaHelperDao.executeSelectQuery(selectQuery, params);
			return res;
		}
		catch(Exception exception) {
			getLogger().error(exception.getMessage());
		}
		return null;
	}
	
	public void setEncoder(Md5PasswordEncoder encoderArg) {
		this.encoder = encoderArg;
	}

	public void setUaHelperDao(UaHelperDao uaHelperDaoArg) {
		this.uaHelperDao = uaHelperDaoArg;
	}

	@Override
	public void savePassword(String username, String password) throws UserAdminException {
		User user = getUserByName(username);
		if(user == null) {
			getLogger().error("user not found: " + username);
			return;
		}
		user.setPassword(password);
		editUser(user,null);
	}

	@Override
	public void createGroupRelationship(GroupRelationship groupRelationship,String changedBy)
			throws UserAdminException {
		UaGroupRelationship uaGroupRelationship = new UaGroupRelationship();
		uaGroupRelationship.setId(IdGenerator.generateGUID());
		UaGroup fromG = (UaGroup) uaHelperDao.entity(UaGroup.class).filterE("id", groupRelationship.getFromGroup().getId()).single();
		UaGroup toG = (UaGroup) uaHelperDao.entity(UaGroup.class).filterE("id", groupRelationship.getToGroup().getId()).single();
		uaGroupRelationship.setUaFromGroup(fromG);
		uaGroupRelationship.setUaToGroup(toG);
		uaGroupRelationship.setChangedate(GetCurrentDateTime.getCurrentDate());
		uaGroupRelationship.setInsertdate(GetCurrentDateTime.getCurrentDate());
		UaRelationshipType relationType = (UaRelationshipType) uaHelperDao.entity(UaRelationshipType.class).filterE("id", groupRelationship.getRelationshipType().name()).single();
		uaGroupRelationship.setUaRelationshipType(relationType);
		uaHelperDao.save(uaGroupRelationship);
		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.CREATE_GROUP_RELATIONSHIP().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
		userEvent.setObjectName(fromG.getGroupName());
		userEvent.setDetails(toG.getGroupName());
		createUserEvent(userEvent);
	}

	@SuppressWarnings("unchecked")
	@Override
	public void deleteAllGroupRelationships(String changedBy) throws UserAdminException {
		List<UaGroupRelationship> groupRels = (List<UaGroupRelationship>) uaHelperDao.entity(UaGroupRelationship.class).list();
		if(groupRels!=null && groupRels.size()>0)
			for (UaGroupRelationship uaGroupRelationship : groupRels) {
				uaHelperDao.delete(uaGroupRelationship);
		}
		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.DELETE_ALL_GROUP_RELATIONSHIPS().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
		createUserEvent(userEvent);

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Group> getGroupRelation(String groupId,
			RelationshipTypeEnum relationshipType) throws UserAdminException {
		if(groupId!=null && relationshipType!=null){
			List<Group> result = new ArrayList<Group>();
			List<UaGroupRelationship> groupRels = (List<UaGroupRelationship>) uaHelperDao.entity(UaGroupRelationship.class).filterE("uaRelationshipType.id", relationshipType.name()).list();
			if(groupRels!=null && groupRels.size()>0){
				result.addAll(getGroupRelation(groupId, groupRels));
				return result;
			}
		}
		return null;
	}
	
	private List<Group> getGroupRelation(String groupId, List<UaGroupRelationship> groupRel){
		List<Group> result = new ArrayList<Group>();
		if(groupRel!=null && groupRel.size()>0){
			for (UaGroupRelationship rel : groupRel) {
				UaGroup toG = rel.getUaToGroup();
				if(groupId.equals(toG.getId())){
					UaGroup fromG = rel.getUaFromGroup();
					result.add(new Group(fromG.getId(), fromG.getGroupName(), fromG.getEnable(), fromG.getInsertdate(), fromG.getChangedate()));
					result.addAll(getGroupRelation(fromG.getId(), groupRel));
				}
			}
		}
		return result;
	}
	
	@SuppressWarnings("unchecked")
	private List<Group> getReverseGroupRelation(String groupId, RelationshipTypeEnum relationshipType){
		List<Group> result = new ArrayList<Group>();
		List<UaGroupRelationship> groupRel;
		try {
			groupRel = (List<UaGroupRelationship>) uaHelperDao.entity(UaGroupRelationship.class).filterE("uaRelationshipType.id", relationshipType.name()).list();
			if(groupRel!=null && groupRel.size()>0){
				result.addAll(getReverseGroupRelation(groupId, groupRel));
			}
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage(), e);
		}
		return result;
	}

	private List<Group> getReverseGroupRelation(String groupId,
			List<UaGroupRelationship> groupRel) {
		List<Group> result = new ArrayList<Group>();
		if(groupRel!=null && groupRel.size()>0){
			for (UaGroupRelationship rel : groupRel) {
				UaGroup fromG = rel.getUaFromGroup();
				if(groupId.equals(fromG.getId())){
					UaGroup toG = rel.getUaToGroup();
					result.add(new Group(toG.getId(), toG.getGroupName(), toG.getEnable(), toG.getInsertdate(), toG.getChangedate()));
					result.addAll(getReverseGroupRelation(toG.getId(), groupRel));
				}
			}
		}
		return result;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<GroupRelationship> getAllGroupRelationships(
			RelationshipTypeEnum relationshipType) throws UserAdminException {
		List<GroupRelationship> result = new ArrayList<GroupRelationship>();
		List<UaGroupRelationship> groupRels = (List<UaGroupRelationship>) uaHelperDao.entity(UaGroupRelationship.class).filterE("uaRelationshipType.id", relationshipType.name()).list();
		if(groupRels!=null && groupRels.size()>0){
			for (UaGroupRelationship uaGroupRelationship : groupRels) {
				Group fromGroup = new Group(uaGroupRelationship.getUaFromGroup().getId(), uaGroupRelationship.getUaFromGroup().getGroupName(), uaGroupRelationship.getUaFromGroup().getEnable(), uaGroupRelationship.getUaFromGroup().getInsertdate(), uaGroupRelationship.getUaFromGroup().getChangedate());
				Group toGroup = new Group(uaGroupRelationship.getUaToGroup().getId(), uaGroupRelationship.getUaToGroup().getGroupName(), uaGroupRelationship.getUaToGroup().getEnable(), uaGroupRelationship.getUaToGroup().getInsertdate(), uaGroupRelationship.getUaToGroup().getChangedate());
				GroupRelationship groupRelationship = new GroupRelationship(fromGroup, toGroup,RelationshipTypeEnum.valueOf(uaGroupRelationship.getUaRelationshipType().getId()));
				groupRelationship.setId(uaGroupRelationship.getId());
				result.add(groupRelationship);
			}
		}
		
		return result;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Performed> getAllowedToDosComingFromDeducedGroups(Group group,
			ModuleEnum moduleEnum, PermissionItem perItem) {
		try {
			if (group == null || moduleEnum == null)
				return null;
			List<Performed> allowedToDosCommingFromDeducedGroups = new ArrayList<Performed>();
			List<UaPermissionRule> uaPermissionRulesList = new ArrayList<UaPermissionRule>();
			
			List<Group> duducedGroups = getGroupRelation(group.getId(), RelationshipTypeEnum.REPORTING_TO);
			
			if (duducedGroups!=null && duducedGroups.size()>0) {
				HashMap<String, Object> params = new HashMap<String, Object>();
				String statement = " from UaPermissionRule where uaGroup.id in ( :groupIds )";
				List<String> groupIds = new ArrayList<String>();

				for (Group group2 : duducedGroups) {
					groupIds.add(group2.getId());
				}

				params.put("groupIds", groupIds);

				statement+= " and moduleId = :moduleId";
				params.put("moduleId", moduleEnum.name());

				List<UaPermissionRule> uaPermissionRulesListFromGroup;
				if (perItem != null) {
					statement+= " and permissionItemType = :permissionItemType";
					params.put("permissionItemType", perItem.getPermissionItemType().name());

					statement+= " and permissionItemName = :permissionItemName";
					params.put("permissionItemName", perItem.getName());

					statement+= " and permissionItemId = :permissionItemId";
					params.put("permissionItemId", perItem.getId());
				}else
					statement += " and permissionItemId is null";

				uaPermissionRulesListFromGroup = (List<UaPermissionRule>) uaHelperDao.executeSelectQuery(statement, params);

				uaPermissionRulesList.addAll(uaPermissionRulesListFromGroup);

				for (UaPermissionRule uaPermissionRule : uaPermissionRulesList) {
					UaActionGroup uaActionGroup = uaPermissionRule
							.getUaActionGroup();
					Performed performed = uaPermissionRule.getUaAction() != null ? PersistenceConvertor
							.toAction(uaPermissionRule.getUaAction())
							: uaActionGroup != null ? PersistenceConvertor
									.toActionCategory(uaPermissionRule
											.getUaActionGroup()) : null;

									//Add only the enabled actions
									if(performed.isEnabled())
										allowedToDosCommingFromDeducedGroups.add(performed);

				}
			}
			return allowedToDosCommingFromDeducedGroups;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return null;
	}

	@Override
	public boolean getRuleAdminComingFromDeducedGroup(Group group,
			ModuleEnum moduleEnum) {
		try {
			UaAccessRole UaAccessRole = (UaAccessRole) uaHelperDao
					.entity(UaAccessRole.class)
					.filterE("uaGroup.id", group.getId()).filterE("uaModule.id", moduleEnum.name()).single(); //$NON-NLS-1$ //$NON-NLS-2$
			if (UaAccessRole == null) {
				return true;
			}
			
			return false;
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
		return false;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<UserAdditionalInfoField> getAllAdditionalInfoFields() throws UserAdminException{
		List<UaUserAdditionalInfoField> uaaddinfofields = (List<UaUserAdditionalInfoField>) uaHelperDao.entity(UaUserAdditionalInfoField.class).list();
		List<UserAdditionalInfoField> userAddFields = new ArrayList<UserAdditionalInfoField>();
		for(UaUserAdditionalInfoField uuaif : uaaddinfofields){
			userAddFields.add(new UserAdditionalInfoField(uuaif.getId(), uuaif.getFieldName(), uuaif.getFieldType()));
		}
		return userAddFields;
	}
	
	
	@Override
	public List<UserMembership> getUsersMembershipsByModule(ModuleEnum moduleEnum) throws UserAdminException {
		return _getUsersMembershipsByModule(moduleEnum, new HashSet<>(), false);
	}
	
	@Override
	public List<UserMembership> getUsersMembershipsByModuleAndGroup(ModuleEnum moduleEnum, Set<String> groupIds)throws UserAdminException {
		return _getUsersMembershipsByModule(moduleEnum, groupIds, true);
	}
	
	@SuppressWarnings("unchecked")
	private List<UserMembership> _getUsersMembershipsByModule(ModuleEnum moduleEnum,Set<String> groupIds, boolean filterGroup) throws UserAdminException {
		try{
			
			if(moduleEnum==null)
				throw new UserAdminException("Missing input module");
			
			if(filterGroup && (groupIds==null || groupIds.isEmpty()))
				return new ArrayList<>();
			
			List<UserMembership> res = new ArrayList<>();
			LDAPSecuritySettings securitySettings = getLDAPSettings();

			if(securitySettings.isLdapEnabled()){
				ldap.setConnectionSettings(securitySettings.getLdapServer(), securitySettings.getManagerDN(), securitySettings.getManagerPassword(), securitySettings.getUserSearchBase(), securitySettings.getUserSearchFilter(), securitySettings.getGroupSearchBase());
				List<UserMembership> userMemberships = ldap.getAllUsersMemberships();
				Set<String> moduleUsersIds= new HashSet<>();
				Set<String> moduleUsersNames= new HashSet<>();
				Set<String> moduleGroupsIds= new HashSet<>();
				Set<String> moduleGroupsNames= new HashSet<>();
				List<Performer> performers =_getPerformerByModule(moduleEnum);
				for (Performer performer : performers) {
					if(performer.isUser()){
						moduleUsersIds.add(performer.getId());
						moduleUsersNames.add(performer.getName());
					}
					else if(performer.isGroup()){
						moduleGroupsIds.add(performer.getId());
						moduleGroupsNames.add(performer.getName());
					}
				}

				for (UserMembership userMembership : userMemberships) {
					if(userMembership.getUser()!=null && userMembership.getUser().getName()!=null && userMembership.getUser().getName()!=null && 
							userMembership.getGroup()!=null && userMembership.getGroup().getName()!=null && userMembership.getGroup().getId()!=null
							&& ((moduleUsersIds.contains(userMembership.getUser().getId())
									|| moduleUsersNames.contains(userMembership.getUser().getName()))
									|| (moduleGroupsIds.contains(userMembership.getGroup().getId())
											|| moduleGroupsNames.contains(userMembership.getGroup().getName())))){
						
						if(filterGroup && !groupIds.contains(userMembership.getGroup().getId()) && !groupIds.contains(userMembership.getGroup().getName()))
							continue;
						
						res.add(userMembership);
					}
				}
			}else{
				List<User> users = getUsersByModule(moduleEnum);
				Map<String,List<Group>> usersGroup = new HashMap<>();
				List<UaUserMembership> userMemberships = (List<UaUserMembership>) uaHelperDao.entity(UaUserMembership.class).list();
				for (UaUserMembership userMembership : userMemberships) {
					if(userMembership.getUaUser()!=null & userMembership.getUaUser().getId()!=null && userMembership.getUaGroup()!=null && 
							userMembership.getUaGroup().getGroupName()!=null){
						if(!usersGroup.containsKey(userMembership.getUaUser().getId())){
							usersGroup.put(userMembership.getUaUser().getId(), new ArrayList<>());
						}
						usersGroup.get(userMembership.getUaUser().getId()).add(new Group(userMembership.getUaGroup().getId(), userMembership.getUaGroup().getGroupName(),
								userMembership.getUaGroup().getEnable(), userMembership.getUaGroup().getInsertdate(), userMembership.getUaGroup().getChangedate()));
					}
				}

				for(User user : users){
					if(usersGroup.containsKey(user.getId())){
						for (Group group : usersGroup.get(user.getId())) {
							
							if(filterGroup && !groupIds.contains(group.getId()) && !groupIds.contains(group.getName()))
								continue;
							
							res.add(new UserMembership(group, user));
						}
					}
				}

			};

			return res;
		}catch (Exception e) {
			getLogger().error("Error while getting UsersMembershipsByModule ",e);
			throw new UserAdminException("Error while getting UsersMembershipsByModule "+e.getMessage());
		}
	}

	@Override
	public void saveAdditionalInfos(
			List<UserAdditionalInfo> listOfAdditionalInfo, String userName,String changedBy) throws UserAdminException {
		
		String userId = listOfAdditionalInfo.get(0).getUserId();
		if(userId == null){
			userId = ((UaUser)(uaHelperDao.entity(UaUser.class).filterE("userName", userName).single())).getId();
		}
		
		User user = this.getUserById(userId);
		
		for(UserAdditionalInfo uai : listOfAdditionalInfo){
			if(uai.getUserId()==null){
				uai.setUserId(userId);
			}
			UserAdditionalInfo userinfo = user.getAdditionalInfo().get(uai.getField());
			
			if(userinfo!=null){
				UaUserAdditionalInfo uaUseradditionalInfo = (UaUserAdditionalInfo) uaHelperDao.entity(UaUserAdditionalInfo.class).filterE("id", userinfo.getId()).single();
				uaUseradditionalInfo.setValue(uai.getValue());
				if(uai.getValue()!=null && !uai.getValue().isEmpty()){
					uaHelperDao.update(uaUseradditionalInfo);
				}else{
					uaHelperDao.delete(uaUseradditionalInfo);
				}
			}else{
				if(uai.getValue()!=null && !uai.getValue().isEmpty()){
					UaUserAdditionalInfoField uaUserAdditionalInfoField = new UaUserAdditionalInfoField(uai.getField().getId(), uai.getField().getFieldName(), uai.getField().getFieldType());
					UaUserAdditionalInfo uInfo = new UaUserAdditionalInfo(IdGenerator.generateGUID(), uai.getUserId(), uaUserAdditionalInfoField, uai.getValue());
					uaHelperDao.save(uInfo);
				}
			}
		}
		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.SAVE_ADDITIONAL_INFO().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
		String additionalInfosName = listOfAdditionalInfo.stream().map(e-> e.getValue()).collect(Collectors.joining(","));
		userEvent.setObjectName(user.getUsername());
		userEvent.setDetails(additionalInfosName);
		createUserEvent(userEvent);
	}
	
	/////////////////////////////////////////LDAP/////////////////////////////////////////

	@Override
	public LDAPSecuritySettings getLDAPSettings() {
	    try {
	        return ldapSecuritySettings;
	    } catch (UserAdminException e) {
	        getLogger().error("Failed to retrieve LDAP settings: " + e.getMessage());
	    }
	    return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Action> getActionsContainPartOfString(String act, ActionFilter actionFilter) throws UserAdminException {
		String statement="SELECT a FROM UaAction a WHERE a.id like '%"+act+"%'";
		List<UaAction> uaActions=new ArrayList<>();
		try {
			uaActions = (List<UaAction>) uaHelperDao.executeSelectNonParamQuery(statement);
		} catch (UserAdminException e) {
			getLogger().error(e.getMessage());
		}
	try {
		Filter filterDao2 = uaHelperDao.entity(UaActionModuleMembership.class);
		Filter filterDao3 = uaHelperDao.entity(UaActionPitemMship.class);
		List<UaActionModuleMembership> listUaActionModuleMembership = null;
		List<UaActionPitemMship> listPermissionitemtypes = null;
		List<UaAction> mListActions;
		List<UaAction> pListActions;
		
		listUaActionModuleMembership = new ArrayList<UaActionModuleMembership>();
		if (actionFilter.getModuleEnum() == null)
			mListActions = null;
		else {
			mListActions = new ArrayList<UaAction>();
			for (ModuleEnum moduleEnum : actionFilter.getModuleEnum()) {
				filterDao2.filterE("uaModule.id", moduleEnum.name()); //$NON-NLS-1$
				listUaActionModuleMembership
						.addAll((List<UaActionModuleMembership>) filterDao2
								.list());
			}
			for (UaActionModuleMembership moduleMembership : listUaActionModuleMembership) {
				mListActions.add(moduleMembership.getUaAction());
			}
		}

		listPermissionitemtypes = new ArrayList<UaActionPitemMship>();
		if (actionFilter.getPermissionItemType() == null)
			pListActions = null;
		else {
			pListActions = new ArrayList<UaAction>();
			for (PermissionItemType itemType : actionFilter
					.getPermissionItemType()) {
				filterDao3.filterE(
						"uaPermissionitemtype.id", itemType.name()); //$NON-NLS-1$
				listPermissionitemtypes
						.addAll((List<UaActionPitemMship>) filterDao3
								.list());
			}
			for (UaActionPitemMship permissionitem : listPermissionitemtypes) {
				pListActions.add(permissionitem.getUaAction());
			}
		}
		if (mListActions != null) {
			uaActions.retainAll(mListActions);
		}
		if (pListActions != null) {
			uaActions.retainAll(pListActions);
		}
		final List<Action> listAction = new ArrayList<Action>();
		for (UaAction uaAction : uaActions) {
			final Action action = PersistenceConvertor.toAction(uaAction);
			listAction.add(action);
		}
		return listAction;
	} catch (UserAdminException e) {
		getLogger().error(e.getMessage());
	}
	return Collections.emptyList();

}

	@Override
	public void createCustomerAdminUser(User user,String changedBy) throws UserAdminException {
		createUser(user, null);
		saveAsCustomerAdmin(user, null);
		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.CREATE_CUSTOMER_USER().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
		userEvent.setObjectName(user.getUsername());
		createUserEvent(userEvent);
	}


	@Override
	public void addPermissionRule(List<PermissionRule> permissionRules, String changedBy) throws UserAdminException {
		for (PermissionRule permissionRule : permissionRules)
			addPermissionRule(permissionRule);	
		
		if(!permissionRules.isEmpty()) {
			UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.ADD_PERMISSION_RULE().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
			userEvent.setObjectName(permissionRules.get(0).getPerformer().getName());
			userEvent.setDetails(permissionRules.stream().map(e->e.getPerformed().getName()).collect(Collectors.joining(",")));
			createUserEvent(userEvent);
		}
	}

	@Override
	public void deletePermissionRule(List<PermissionRule> permissionRules, String changedBy) {
		for(PermissionRule permissionRule : permissionRules)
			deletePermissionRule(permissionRule);
		
		if(!permissionRules.isEmpty()) {
			UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.DELETE_PERMISSION_RULE().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
			userEvent.setObjectName(permissionRules.get(0).getPerformer().getName());
			userEvent.setDetails(permissionRules.stream().map(e->e.getPerformed().getName()).collect(Collectors.joining(",")));
			createUserEvent(userEvent);
		}
	}
	
	@Override
	public void saveAsCustomerAdmin(User user,String changedBy) throws UserAdminException {
		User u = getUserByName(user.getUsername());
		Performed performed = new Action("UA_MANAGE_USERS", "UA_MANAGE_USERS", null, null, 0, null, null);
		PermissionRule permissionRule = new PermissionRule(null, u, performed, ModuleEnum.UA, null);
		addPermissionRule(permissionRule);
	
		Performed performed2 = new Action("UA_MANAGE_SECURITYSETTINGS", "UA_MANAGE_SECURITYSETTINGS", null,
				null, 0, null, null);
		PermissionRule permissionRule2 = new PermissionRule(null, u, performed2, ModuleEnum.UA, null);
		addPermissionRule(permissionRule2);
		
		Performed performed3 = new Action("UA_CHECK_DETAILED_PERMISSIONS", "UA_CHECK_DETAILED_PERMISSIONS", null,
				null, 0, null, null);
		PermissionRule permissionRule3 = new PermissionRule(null, u, performed3, ModuleEnum.UA, null);
		addPermissionRule(permissionRule3);
		
		if(changedBy != null) {
			UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.SET_AS_CUSTOMER_ADMIN().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
			userEvent.setObjectName(user.getUsername());
			createUserEvent(userEvent);
		}
	}
	@Override
	public void saveAsRegularUser(User user,String changedBy) throws UserAdminException {
		
		User us = getUserByName(user.getUsername());
		us.setUserInformation(user.getUserInformation());
		us.setUserType(UserTypeEnum.REGULAR_USER);
		us.setPassword(null);
		editUser(us,null);
		User u = getUserByName(user.getUsername());
		Performed performed = new Action("UA_MANAGE_SECURITYSETTINGS", "UA_MANAGE_SECURITYSETTINGS", null, null,
				0, null, null);
		PermissionRule permissionRule = new PermissionRule(null, u, performed, ModuleEnum.UA, null);
		deletePermissionRule(permissionRule);

		Performed performed2 = new Action("UA_MANAGE_USERS", "UA_MANAGE_USERS", null, null, 0, null, null);
		PermissionRule permissionRule2 = new PermissionRule(null, u, performed2, ModuleEnum.UA, null);
		deletePermissionRule(permissionRule2);
		
		Performed performed3 = new Action("UA_CHECK_DETAILED_PERMISSIONS", "UA_CHECK_DETAILED_PERMISSIONS", null,
				null, 0, null, null);
		PermissionRule permissionRule3 = new PermissionRule(null, u, performed3, ModuleEnum.UA, null);
		deletePermissionRule(permissionRule3);
		
		UserEvent userEvent = new UserEvent(changedBy, UAActionEnumConst.SET_AS_REGULAR_USER().toString(), null, null, ModuleEnum.UA.name(), null, null, null, null);
		userEvent.setObjectName(user.getUsername());
		createUserEvent(userEvent);
	}
	

}
