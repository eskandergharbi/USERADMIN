package com.mobinets.nep.ua.ui.dispatcher;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.mobinets.nep.client.app.ExceptionsUtil;
import com.mobinets.nep.ua.backend.PermissionItemManager;
import com.mobinets.nep.useradmin.idap.rest.HasLogger;
import com.mobinets.toolbox.ua.PermissionItem;
import com.mobinets.toolbox.ua.PermissionItemType;


@Component
public class PermissionItemProvider implements HasLogger {

//	@Autowired
//	ApplicationContext applicationContext;

	@Autowired
	PermissionItemManager permissionItemManager;

//	public Set<PermissionItem> getPermissionItems(PermissionItemType itemType) {
//
//		Set<PermissionItem> permissionItems = new HashSet<PermissionItem>();
//		try {
//			UserAdminConnector connector = applicationContext.getBean(UserAdminConnector.class);
//			permissionItems = connector.getPermissionItems(itemType);
//		} catch (Exception gex) {
//			getLogger()
//					.error(">>> Error while trying to get NEP permissions for " + itemType + "\n" + gex.getMessage());
//			getLogger().error(ExceptionsUtil.getSummaryTrace(gex));
//		}
//		return permissionItems;
//
//	}
	
	public Set<PermissionItem> getPermissionItems(PermissionItemType itemType) {

		Set<PermissionItem> permissionItems = new HashSet<PermissionItem>();
		try {
			permissionItems = permissionItemManager.getPermissionItems(itemType);
		} catch (Exception gex) {
			getLogger()
					.error(">>> Error while trying to get item permissions for " + itemType + "\n" + gex.getMessage());
			getLogger().error(ExceptionsUtil.getSummaryTrace(gex));
		}
		return permissionItems;

	}

	
	

}