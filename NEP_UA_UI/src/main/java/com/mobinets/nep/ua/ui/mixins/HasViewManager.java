package com.mobinets.nep.ua.ui.mixins;

import com.mobinets.nep.ua.ui.DefaultViewManager;
import com.vaadin.flow.server.VaadinSession;

/**
 * @author majouz
 *
 */
public interface HasViewManager {

	static final String MAIN_NAVIGATION_ADMIN = "admin";
	
	static DefaultViewManager get() {
		return VaadinSession.getCurrent().getService().getInstantiator().getOrCreate(DefaultViewManager.class);
	}
	
	default void showHomePage() {
		get().showHomePage();
	}
	
	default void showUsersPage() {
		get().showUsersPage();
	}
	
	default void showGroupsPage() {
		get().showGroupsPage();
	}
	
	default void showActionsPage() {
		get().showActionsPage();
	}
	
	default void showEventsPage() {
		get().showEventsPage();
	}
	
	default void showActiveSessionssPage() {
		get().showActiveSessionsPage();
	}
	
	default void showFPackagesPage() {
		get().showFPackagesPage();
	}
	
	default void showLogoutPage() {
		get().showLogoutPage();
	}
	
	
}
