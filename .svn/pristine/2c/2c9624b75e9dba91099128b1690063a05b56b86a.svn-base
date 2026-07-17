package com.mobinets.nep.ua.actions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mobinets.toolbox.ua.ActionEnum;

/**
 * @author chammoud
 *
 */
public abstract class UAActionEnumConst {
	
	private static Logger logger = LoggerFactory.getLogger(UAActionEnumConst.class);

	private static final String ACTION_ENUM_VALUES_CLASS = "com.mobinets.nep.ua.actions.UAActionEnumValues";

	static {

		if (!ActionEnum.isInitialized()) {
			try {
				Class.forName(ACTION_ENUM_VALUES_CLASS);
			} catch (IllegalArgumentException e) {
				validationIssue(e);
			} catch (ClassNotFoundException e) {
				validationIssue(e);
			}
		}

	}
	
	public static void validationIssue(Throwable th) {
		logger.warn(String.valueOf("!!!!!" + th.getMessage()).toUpperCase() + "!!!!!");
	}

	
	public static ActionEnum LOGIN_ATTEMPT_FAILED(){return ActionEnum.get("LOGIN_ATTEMPT_FAILED") ;} 
	public static ActionEnum LOGOUT_SUCCEEDED(){return ActionEnum.get("LOGOUT_SUCCEEDED") ;} 
	public static ActionEnum LOGIN_SUCCEEDED(){return ActionEnum.get("LOGIN_SUCCEEDED") ;} 
	
	public static ActionEnum DELETE_USER() {return ActionEnum.get("DELETE_USER");}

	
	public static ActionEnum EDIT_USER() {return ActionEnum.get("EDIT_USER");}
	public static ActionEnum ADD_ACTION_CATEGORY() {return ActionEnum.get("ADD_ACTION_CATEGORY");}
	public static ActionEnum CREATE_USER() {return ActionEnum.get("CREATE_USER");}
	public static ActionEnum UA_MANAGE_ACTIVESESSIONS() {return ActionEnum.get("UA_MANAGE_ACTIVESESSIONS");}
	public static ActionEnum EDIT_GROUP() {return ActionEnum.get("EDIT_GROUP");}
	public static ActionEnum REMOVE_ACTION_FROM_ACTION_CATEGORY() {return ActionEnum.get("REMOVE_ACTION_FROM_ACTION_CATEGORY");}
	public static ActionEnum CREATE_GROUP_RELATIONSHIP() {return ActionEnum.get("CREATE_GROUP_RELATIONSHIP");}
	public static ActionEnum UA_CHECK_DETAILED_PERMISSIONS() {return ActionEnum.get("UA_CHECK_DETAILED_PERMISSIONS");}
	public static ActionEnum ADD_PERMISSION_RULE() {return ActionEnum.get("ADD_PERMISSION_RULE");}
	public static ActionEnum ADD_ADMIN_ACCESS_ROLE() {return ActionEnum.get("ADD_ADMIN_ACCESS_ROLE");}
	public static ActionEnum CREATE_GROUP() {return ActionEnum.get("CREATE_GROUP");}
	public static ActionEnum UA_MANAGE_USERS() {return ActionEnum.get("UA_MANAGE_USERS");}
	public static ActionEnum UA_MANAGE_SECURITYSETTINGS() {return ActionEnum.get("UA_MANAGE_SECURITYSETTINGS");}
	public static ActionEnum EDIT_ACTION_ENABLE_STATUS() {return ActionEnum.get("EDIT_ACTION_ENABLE_STATUS");}
	public static ActionEnum UA_MANAGE_ACTIONS() {return ActionEnum.get("UA_MANAGE_ACTIONS");}
	public static ActionEnum DELETE_GROUP() {return ActionEnum.get("DELETE_GROUP");}
	public static ActionEnum CREATE_CUSTOMER_USER() {return ActionEnum.get("CREATE_CUSTOMER_USER");}
	public static ActionEnum DELETE_PERMISSION_RULE() {return ActionEnum.get("DELETE_PERMISSION_RULE");}
	public static ActionEnum ADD_USER_TO_GROUP() {return ActionEnum.get("ADD_USER_TO_GROUP");}
	public static ActionEnum RESET_PASSWORD() {return ActionEnum.get("RESET_PASSWORD");}
	public static ActionEnum ADD_ACTION_TO_ACTION_CATEGORY() {return ActionEnum.get("ADD_ACTION_TO_ACTION_CATEGORY");}
	public static ActionEnum DELETE_ADMIN_ACCESS_ROLE() {return ActionEnum.get("DELETE_ADMIN_ACCESS_ROLE");}
	public static ActionEnum SAVE_ADDITIONAL_INFO() {return ActionEnum.get("SAVE_ADDITIONAL_INFO");}
	public static ActionEnum SET_AS_REGULAR_USER() {return ActionEnum.get("SET_AS_REGULAR_USER");}
	public static ActionEnum SET_AS_CUSTOMER_ADMIN() {return ActionEnum.get("SET_AS_CUSTOMER_ADMIN");}
	public static ActionEnum EDIT_ACTION() {return ActionEnum.get("EDIT_ACTION");}
	public static ActionEnum DELETE_ACTION_CATEGORY() {return ActionEnum.get("DELETE_ACTION_CATEGORY");}
	public static ActionEnum DELETE_ALL_GROUP_RELATIONSHIPS() {return ActionEnum.get("DELETE_ALL_GROUP_RELATIONSHIPS");}
	public static ActionEnum REMOVE_USER_FROM_GROUP() {return ActionEnum.get("REMOVE_USER_FROM_GROUP");}
	
}
