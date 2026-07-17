package com.mobinets.nep.model.useradmin.persistence;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import com.mobinets.toolbox.ua.Action;
import com.mobinets.toolbox.ua.ActionGroup;
import com.mobinets.toolbox.ua.FPackage;
import com.mobinets.toolbox.ua.Feature;
import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.GroupRelationship;
import com.mobinets.toolbox.ua.LightAction;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.PermissionItemType;
import com.mobinets.toolbox.ua.RelationshipTypeEnum;
import com.mobinets.toolbox.ua.Topic;

public class PersistenceConvertor {

	public static final List<Action> idNameGroupToActions(List<?> idNameGroupList, List<ActionGroup> actionGroups) {
		List<Action> res = new ArrayList<Action>();
		if(idNameGroupList.isEmpty())
			return res;
		
		Map<String, ActionGroup> groupsMap = actionGroupsMap(actionGroups);
		
		for(Object idNameGroupObject : idNameGroupList) {
			Object[] idNameGroup = (Object[])idNameGroupObject;
			String id = (String) idNameGroup[0];
			String name = (String) idNameGroup[1];
			String groupId = (String) idNameGroup[2];
			ActionGroup group = groupId ==  null ? null : groupsMap.get(groupId);
			Action action = new Action(id, name, group, null, 1, null, null);
			res.add(action);
		}
		return res;
	}
	
	public final static Map<String, ActionGroup> actionGroupsMap(List<ActionGroup> actionGroups) {
		Map<String, ActionGroup> res = new HashMap<String, ActionGroup>();
		for(ActionGroup actionGroup : actionGroups) {
			res.put(actionGroup.getId(), actionGroup);
		}
		return res;
	}

	public static final Action toAction(UaAction uaAction) {
		if(uaAction.getUaFeature() != null) {
			//nullilfy inner feature actions to prevent
			//an inifinte loop of conversion
			uaAction.getUaFeature().setUaActions(null);
		}
		Action action = new Action(uaAction.getId(),
				uaAction.getActionName(),
				uaAction.getUaActionGroup() == null ? null: toActionCategory(uaAction.getUaActionGroup()),
				uaAction.getUaFeature() == null ? null : toFeature(uaAction.getUaFeature(), null), 
				uaAction.getEnable(),
				uaAction.getInsertdate(),
				uaAction.getChangedate());

		HashSet<ModuleEnum> moduleEnums = new HashSet<ModuleEnum>();
		for (UaActionModuleMembership membership : uaAction.getUaActionModuleMemberships()) {
			try {
				moduleEnums.add(ModuleEnum.valueOf(membership.getUaModule().getId()));
			} catch (Throwable th) {
			}
		}
		HashSet<PermissionItemType> permissionItemTypes = new HashSet<PermissionItemType>();
		for (UaActionPitemMship permissionitemtype : uaAction.getUaActionPitemMships()) {
			try {
				permissionItemTypes.add(PermissionItemType.valueOf(permissionitemtype.getUaPermissionitemtype().getId()));

			} catch (Throwable th) {
			}
		}

		action.setModuleEnums(new ArrayList<ModuleEnum>(moduleEnums));
		action.setPermissionItemTypes(new ArrayList<PermissionItemType>(permissionItemTypes));

		return action;
	}

	public static final ActionGroup toActionCategory(
			UaActionGroup uaActionCategory) {
		ActionGroup actionCategory = new ActionGroup(uaActionCategory.getId(),
				uaActionCategory.getGroupActionName(),
				uaActionCategory.getEnable(), uaActionCategory.getInsertdate(),
				uaActionCategory.getInsertdate() 
		);
		return actionCategory;
	}

	public static final Feature toFeature(UaFeature uaFeature, List<UaFeature> dependencies)
    {
		List<Feature> features = null;
		if(dependencies != null) {
			features = new ArrayList<Feature>();
			for(UaFeature uaDependency : dependencies) {
				Feature dependency = toFeature(uaDependency, null);
				features.add(dependency);
			}
		}
			
    	Feature actionFeature = new Feature(
    			uaFeature.getId(),
    			uaFeature.getFeatureName(),
    			uaFeature.getUaPackage() == null ? null: toFeaturePackage(uaFeature.getUaPackage(),null),
    			uaFeature.getUaTopic() == null ? null: toFeatureTopic(uaFeature.getUaTopic()),
    			uaFeature.getUaActions() == null ? null: toListAction(uaFeature.getUaActions()),
    			features,
    			uaFeature.getOrderIndex(),
    			uaFeature.getEnable(),
    			uaFeature.getInsertdate(),
    			uaFeature.getChangedate()
    			);
    	
		return actionFeature;
    	
    }
	
	private static final List<Action> toListAction(List<UaAction> uaActions) {
		if(uaActions == null)
			return null;
		List<Action> actions = new ArrayList<Action>();
		for (UaAction uaAction : uaActions) {
			Action action = toAction(uaAction);
			actions.add(action);

		}
		return actions;
	}
		

	private static final List<Feature> toListFeature(List<UaFeature> uaFeatures){
		return null;
	}
	
	public static final FPackage toFeaturePackage(UaPackage uaPackage, List<UaPackage> dependencies) {
		
		List<FPackage> packages = null;
		if(dependencies !=null){
			packages = new ArrayList<FPackage>();
			for(UaPackage uaPDependency : dependencies){
				FPackage packageDependency = toFeaturePackage(uaPDependency, null);
				packages.add(packageDependency);
			}
		}
		FPackage featurePackage = new FPackage(
				uaPackage.getId(),
				uaPackage.getPackageName(),
				uaPackage.getUaFeatures() == null? null: toListFeature(uaPackage.getUaFeatures()),
				packages,
				uaPackage.getOrderIndex(),
				uaPackage.getEnable(),
				uaPackage.getInsertdate(),
				uaPackage.getChangedate());
		return featurePackage;
	}
	
	public static final Topic toFeatureTopic(UaTopic uaTopic){
		Topic featureTopic = new Topic(
				uaTopic.getId(),
				uaTopic.getFeatureDescription(),
				uaTopic.getFeatureUserGuide(),
				uaTopic.getFeatureVTP());
		
		return featureTopic;
	}
	
	public static final GroupRelationship toUaGroupRelationship(UaGroupRelationship uaGroupRelationship){
		Group fromG = new Group(uaGroupRelationship.getUaFromGroup().getId(), uaGroupRelationship.getUaFromGroup().getGroupName(), 
				uaGroupRelationship.getUaFromGroup().getEnable(), uaGroupRelationship.getUaFromGroup().getInsertdate(), uaGroupRelationship.getUaFromGroup().getChangedate());
		
		Group toG = new Group(uaGroupRelationship.getUaToGroup().getId(), uaGroupRelationship.getUaToGroup().getGroupName(), 
				uaGroupRelationship.getUaToGroup().getEnable(), uaGroupRelationship.getUaToGroup().getInsertdate(), uaGroupRelationship.getUaToGroup().getChangedate());
		GroupRelationship groupRelationship = new GroupRelationship(uaGroupRelationship.getId(), fromG, toG, RelationshipTypeEnum.valueOf(uaGroupRelationship.getUaRelationshipType().getId()), uaGroupRelationship.getInsertdate(), uaGroupRelationship.getChangedate());
		return groupRelationship;
	}

	public static LightAction toLightAction(UaLightAction uaLightAction) {
		return new LightAction(uaLightAction.getId(), uaLightAction.getGroup(), uaLightAction.isEnabled());
	}
	
}
