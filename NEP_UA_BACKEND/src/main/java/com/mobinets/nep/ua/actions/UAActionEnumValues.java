package com.mobinets.nep.ua.actions;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.ModuleEnum;

/**
 * @author chammoud
 *
 */
public class UAActionEnumValues {

	final static boolean PERMISSION_VERIFICATION = true;
	final static boolean NO_PERMISSION_VERIFICATION = false;
	final static boolean LOG_USER_ACTION = true;
	final static boolean DONT_LOG_USER_ACTION = false;

	private static Logger logger = LoggerFactory.getLogger(UAActionEnumValues.class);

	private static final String ACTION_ENUM_CONSTANTS_CLASS = "com.mobinets.nep.ua.actions.UAActionEnumConst";

	static {
		if (!ActionEnum.isInitialized()) {
			initActionsDbSync();
			try {
				validateActionEnumNames(Class.forName(ACTION_ENUM_CONSTANTS_CLASS));
			} catch (IllegalArgumentException e) {
				validationIssue(e);
			} catch (IllegalAccessException e) {
				validationIssue(e);
			} catch (InvocationTargetException e) {
				validationIssue(e);
			} catch (ClassNotFoundException e) {
				validationIssue(e);
			}
		}

	}

	public static void validationIssue(Throwable th) {
		logger.warn(String.valueOf("!!!!!" + th.getMessage()).toUpperCase() + "!!!!!");
	}

	private static void validateActionEnumNames(Class<?> actionStaticClass)
			throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
		Method[] methods = actionStaticClass.getMethods();
		for (Method method : methods) {
			if (method.getReturnType().equals(ActionEnum.class) && method.getParameterTypes().length == 0) {
				if (Modifier.isStatic(method.getModifiers())) {
					ActionEnum val = (ActionEnum) method.invoke(null);
					if (val == null || false == method.getName().equals(val.toString())) {
						throw new RuntimeException("wrong method: " + method.getName());
					}
				} else
					throw new RuntimeException("not suitable method: " + method.getName());
			}
		}
	}

	public static void initActionsDbSync() {

		new ActionEnum("LOGIN_SUCCEEDED", NO_PERMISSION_VERIFICATION, LOG_USER_ACTION);
		new ActionEnum("LOGIN_ATTEMPT_FAILED", NO_PERMISSION_VERIFICATION, LOG_USER_ACTION);
		new ActionEnum("LOGOUT_SUCCEEDED", NO_PERMISSION_VERIFICATION, LOG_USER_ACTION);

		new ActionEnum("DELETE_USER");


		new ActionEnum("ADD_PERMISSION_RULE", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("DELETE_PERMISSION_RULE", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("DELETE_ALL_GROUP_RELATIONSHIPS", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("SET_AS_REGULAR_USER", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("SET_AS_CUSTOMER_ADMIN", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("RESET_PASSWORD", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("DELETE_ADMIN_ACCESS_ROLE", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("ADD_ADMIN_ACCESS_ROLE", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("DELETE_ACTION_CATEGORY", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("ADD_ACTION_CATEGORY", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("REMOVE_ACTION_FROM_ACTION_CATEGORY", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("ADD_ACTION_TO_ACTION_CATEGORY", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("EDIT_ACTION_ENABLE_STATUS", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("EDIT_ACTION", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("CREATE_GROUP_RELATIONSHIP", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("EDIT_GROUP", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("DELETE_GROUP", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("CREATE_GROUP", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("SAVE_ADDITIONAL_INFO", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("CREATE_CUSTOMER_USER", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("CREATE_USER", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("EDIT_USER", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("REMOVE_USER_FROM_GROUP", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("ADD_USER_TO_GROUP", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("UA_MANAGE_ACTIONS", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("UA_MANAGE_USERS", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("UA_MANAGE_ACTIVESESSIONS", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("UA_MANAGE_SECURITYSETTINGS", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);
		new ActionEnum("UA_CHECK_DETAILED_PERMISSIONS", PERMISSION_VERIFICATION, DONT_LOG_USER_ACTION, ModuleEnum.UA);

//		List<String> prop = new ArrayList<>();
//		String ua = "UA_Action_Enums.properties";
//		prop.add(ua);
//
//		new ActionsDbSync(prop);
	}
}
