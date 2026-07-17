package com.mobinets.nep.ua.ui;

import java.io.Serializable;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.ua.backend.UserAdminManager;
import com.mobinets.nep.ua.ui.dispatcher.PermissionItemProvider;
import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.identity.UserServiceHandler;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.mobinets.toolbox.ua.LDAPSecuritySettings;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserTypeEnum;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.page.ExtendedClientDetails;
import com.vaadin.flow.component.page.Page.ExtendedClientDetailsReceiver;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.shared.Registration;
import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.flow.spring.annotation.VaadinSessionScope;


@VaadinSessionScope
@SpringComponent
public class MainApplication implements Serializable, ExtendedClientDetailsReceiver, HasLogger {
	
	/** generated serialVersionUID */
	private static final long serialVersionUID = 1;
	
	public static final String SESSION_USER_PARAMETER_NAME = "USER_INSTANCE"; 
	
	@Autowired
	private NotificationManager notificationManager;
	
	@Autowired
	private UserServiceHandler authenticationHandler;
	
	@Autowired
	private UserAdminManager userAdminManager;
	
	@Autowired
	private PermissionItemProvider permissionItemProvider;
	
	
	private ExtendedClientDetails extendedClientDetails;
	

	@PostConstruct
	public void init() {
		UI.getCurrent().getPage().retrieveExtendedClientDetails(this);
	}
	
	@Override
	public void receiveDetails(ExtendedClientDetails extendedClientDetails) {
		this.extendedClientDetails = extendedClientDetails;		
	}
	
	public ExtendedClientDetails getExtendedClientDetails() {
		return extendedClientDetails;
	}

	public UserServiceHandler getAuthenticationHandler() {
		return authenticationHandler;
	}

	
	public <T extends UAEventObject> void addListener(Component source, Class<T> eventClass, ComponentEventListener<T> listener) {
		Registration r  = ComponentUtil.addListener(UI.getCurrent(), eventClass, listener);
		source.addDetachListener(e -> {
			r.remove();
		});
	}
	
	private <T extends UAEventObject> T newUAEvent(Class<T> eventClass, NEPEventObject eventObject) {
		try {
			return eventClass.getConstructor(Component.class, NEPEventObject.class)
					.newInstance(UI.getCurrent(), eventObject);
		}
		catch(Exception e) {
			getLogger().error("Could not instantiate event "+eventClass, e);
			return null;
		}
	}
	
	public <T extends UAEventObject> void fireEvent(Class<T> eventClass, NEPEventObject eventObject) {
		try {
			ComponentUtil.fireEvent(UI.getCurrent(), newUAEvent(eventClass, eventObject));
		} catch (Exception exp) {
			exp.printStackTrace();
		}
	}
	
	
	public static abstract class UAEventObject extends ComponentEvent<Component> {
		
		final NEPEventObject eventObject;
		
		public UAEventObject(Component source, NEPEventObject eventObject) {
			super(source, false);
			this.eventObject = eventObject;
		}
		
		public NEPEventObject getEventObject() {
			return eventObject;
		}
		
	}
	
	
	public static class UALeftSideContentChanged extends UAEventObject{

		public UALeftSideContentChanged(Component source, NEPEventObject eventObject) {
			super(source, eventObject);
		}
		
	}
	
	public static class UARightBottomChanged extends UAEventObject{

		public UARightBottomChanged(Component source, NEPEventObject eventObject) {
			super(source, eventObject);
		}
		
	}
	
	public static class UAToolBarSelectionChanged extends UAEventObject{

		public UAToolBarSelectionChanged(Component source, NEPEventObject eventObject) {
			super(source, eventObject);
		}
		
	}

	
	public UserAdminManager getUserAdminManager() {
		return userAdminManager;
	}
	
	public PermissionItemProvider getPermissionItemProvider() {
		return permissionItemProvider;
	}
	
	
	public boolean isGlobalAdminLoggedIn() {
		try {
			String username = SecurityUtils.getUsername();
			User user = getUserAdminManager().getUserByName(username);
			return user.getUserType() == UserTypeEnum.GLOBAL_ADMIN;
		}
		catch(Throwable th) {
			getLogger().error(th.getMessage(), th);
		}
		return false;
	}
	
	public void close()
    {
		if(VaadinSession.getCurrent() != null && VaadinSession.getCurrent().getSession() != null){
			VaadinSession.getCurrent().getSession().invalidate();
			UI.getCurrent().getPage().executeJs("window.location.href=''");
		}
    }

	
	
	public boolean isGlobalAdminOrAdminManagerLoggedIn() {
		try {
			String username = SecurityUtils.getUsername();
			User user = userAdminManager.getUserByName(username);
			 if((user.getUserType() == UserTypeEnum.GLOBAL_ADMIN) ||(user.getUserType() == UserTypeEnum.ADMIN_MANAGER))
				 return true;
			 return false;
		}
		catch(Throwable th) {
			getLogger().error(th.getMessage(), th);
		}
		return false;
	}
	
	public LDAPSecuritySettings getLDAPSettings() {
		return getUserAdminManager().getLDAPSettings();
	}
	
    public com.mobinets.nep.ua.ui.NotificationManager getNotificationManager()
    {
        return notificationManager;
    }
    
	public void setNotificationManager(com.mobinets.nep.ua.ui.NotificationManager notificationManagerArg) {
		this.notificationManager = notificationManagerArg;
	}
}
