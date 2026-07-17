package com.mobinets.nep.ua.backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.model.useradmin.persistence.UaAction;
import com.mobinets.nep.model.useradmin.persistence.UaUserEvent;
import com.mobinets.nep.ua.backend.domain.service.UaActionService;
import com.mobinets.nep.ua.backend.domain.service.UaUserEventService;
import com.mobinets.nep.ua.backend.support.sync.DynamicActionExecutor;
import com.mobinets.nep.ua.backend.util.GetCurrentDateTime;
import com.mobinets.nep.ua.model.util.IdGenerator;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.UserEvent;

/**
 * @author majouz
 *
 */
@Transactional
public class UserEventManager implements HasLogger{

	@Autowired
	private UaUserEventService uaUserEventService;
	
	@Autowired
	private UaActionService uaActionService;
	
	@Autowired
	private DynamicActionExecutor dynamicActionExecutor;
	
	@Transactional
	public void createUserEvent(UserEvent userEvent) throws UserAdminException {
		if (userEvent != null) {
			String actionCategory = null;
			if (userEvent.getAction() != null)
				actionCategory = userEvent.getActionCategory();

			UaUserEvent uaUserEvent = new UaUserEvent();
			String id = userEvent.getId();
			if(id == null)
				id = IdGenerator.generateGUID();
			uaUserEvent.setId(id);
			uaUserEvent.setEventdate(GetCurrentDateTime.getCurrentDate());
			uaUserEvent.setUserName(userEvent.getUserName());
			uaUserEvent.setModuleId(userEvent.getModuleEnum());
			uaUserEvent.setUaAction(getOrCreateActionById(userEvent.getAction(), userEvent.getModuleEnum()));
			uaUserEvent.setActionCategory(actionCategory);
			uaUserEvent.setObjectName(userEvent.getObjectName());
			uaUserEvent.setObjectType(userEvent.getObjectType());
			uaUserEvent.setVersionName(userEvent.getVersionName());
			uaUserEvent.setProjetName(userEvent.getProjetName());
			uaUserEvent.setRegionName(userEvent.getRegionName());
			uaUserEvent.setZoneName(userEvent.getZoneName());
			uaUserEvent.setDetails(userEvent.getDetails());
			uaUserEventService.save(uaUserEvent);
		}
	}
	
	private UaAction getOrCreateActionById(String action_id, String moduleEnum) throws UserAdminException{
		UaAction uaAction = uaActionService.findOneOrNull(action_id);
		if(uaAction == null) {
			try {
				dynamicActionExecutor.syncAction(action_id, ModuleEnum.valueOf(moduleEnum));
				uaAction = uaActionService.findOneOrNull(action_id);
			}
			catch(Exception ex) {
				getLogger().error(ex.getMessage(), ex);
			}
		}
		return uaAction;
	}
	
	
}
