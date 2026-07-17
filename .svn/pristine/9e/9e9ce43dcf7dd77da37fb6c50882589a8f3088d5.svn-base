/**
 * 
 */
package com.mobinets.nep.ua.ui;

import java.io.Serializable;

import org.springframework.beans.factory.annotation.Autowired;

import com.mobinets.nep.ua.ui.admin.actions.ActionGroupsView;
import com.mobinets.nep.ua.ui.admin.events.EventMainPanel;
import com.mobinets.nep.ua.ui.admin.feature.FPackagesView;
import com.mobinets.nep.ua.ui.admin.groups.GroupsView;
import com.mobinets.nep.ua.ui.admin.sessions.ActiveSessionPanel;
import com.mobinets.nep.ua.ui.admin.users.UsersView;
import com.mobinets.nep.ua.ui.identity.UserServiceHandler;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.flow.spring.annotation.VaadinSessionScope;

/**
 * @author majouz
 *
 */
@VaadinSessionScope
@SpringComponent
public class DefaultViewManager implements Serializable{

	@Autowired
	private UserServiceHandler userServiceHandler;
	
	
	private void navigate(Class<? extends Component> targetClass) {
		navigate(targetClass, null);
	}
	
	private void navigate(Class<? extends Component> targetClass, String actionKey) {
		if (targetClass != null)
			UI.getCurrent().navigate(targetClass);

		if (actionKey != null)
			userServiceHandler.createEvent(actionKey);
	}
	
	public void showHomePage() {
		showUsersPage();
	}
	
	public void showUsersPage() {
		navigate(UsersView.class);
	}
	
	public void showGroupsPage() {
		navigate(GroupsView.class);
		
	}
	
	public void showActionsPage() {
		navigate(ActionGroupsView.class);
	}
	
	public void showEventsPage() {
		navigate(EventMainPanel.class);
	}
	
	public void showActiveSessionsPage() {
		navigate(ActiveSessionPanel.class);
	}
	
	public void showFPackagesPage() {
		navigate(FPackagesView.class);
	}
	  
	public void showLogoutPage() {
		userServiceHandler.logout();
	}
}
