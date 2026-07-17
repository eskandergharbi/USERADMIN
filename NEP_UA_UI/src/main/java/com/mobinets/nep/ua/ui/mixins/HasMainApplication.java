package com.mobinets.nep.ua.ui.mixins;

import com.mobinets.nep.ua.backend.UserAdminManager;
import com.mobinets.nep.ua.ui.MainApplication;
import com.mobinets.nep.ua.ui.MainApplication.UAEventObject;
import com.mobinets.nep.ua.ui.dispatcher.PermissionItemProvider;
import com.mobinets.nep.ua.ui.identity.UserServiceHandler;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.mobinets.toolbox.ua.LDAPSecuritySettings;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.page.ExtendedClientDetails;
import com.vaadin.flow.function.SerializablePredicate;
import com.vaadin.flow.server.VaadinSession;

public interface HasMainApplication {

	
	static MainApplication getCurrent() {
		return VaadinSession.getCurrent().getService().getInstantiator().getOrCreate(MainApplication.class);
	}


	default ExtendedClientDetails getExtendedClientDetails() {
		return getCurrent().getExtendedClientDetails();
	}

	default UserServiceHandler getAuthenticationHandler() {
		return getCurrent().getAuthenticationHandler();
	}
	
	default <T extends UAEventObject> void addMainListener(Component source, Class<T> eventClass, ComponentEventListener<T> listener) {
		getCurrent().addListener(source, eventClass, listener);
	}
	

	default <T extends UAEventObject> void fireMainEvent(Class<T> eventClass, NEPEventObject eventObject) {
		getCurrent().fireEvent(eventClass, eventObject);
	}

	default UserAdminManager getUserAdminManager() {
		return getCurrent().getUserAdminManager();
	}

	default PermissionItemProvider getPermissionItemProvider() {
		return getCurrent().getPermissionItemProvider();
	}

	default boolean isGlobalAdminLoggedIn() {
		return getCurrent().isGlobalAdminLoggedIn();
	}
	
	default SerializablePredicate<Button> isNotLdapEnabled(LDAPSecuritySettings set) {
	    return button -> !set.isLdapEnabled();
	}
	
	default SerializablePredicate<Button> isGlobalAdminUser() {
	    return button -> isGlobalAdminLoggedIn();
	}
	
	default SerializablePredicate<Button> isGlobalAdminComponentVisible() {
	    return isUserComponentVisible().and(button -> isGlobalAdminLoggedIn());
	}

	default SerializablePredicate<Button> isUserComponentVisible() {
		LDAPSecuritySettings set = getLDAPSettings();
		return isNotLdapEnabled(set);
	}
	
	default boolean isActionButtonEnabled() {
		LDAPSecuritySettings set = getLDAPSettings();
		return set.isLdapEnabled();
	}

	default void close() {
		getCurrent().close();
	}

	default boolean isGlobalAdminOrAdminManagerLoggedIn() {
		return getCurrent().isGlobalAdminOrAdminManagerLoggedIn();
	}
	
	
	default LDAPSecuritySettings getLDAPSettings() {
		return getCurrent().getLDAPSettings();
	}

}