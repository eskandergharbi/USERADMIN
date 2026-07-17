package com.mobinets.nep.ua.ui.identity;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.ua.ui.login.LoginView;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.server.ServiceInitEvent;
import com.vaadin.flow.server.VaadinServiceInitListener;
import com.vaadin.flow.server.VaadinServlet;
import com.vaadin.flow.spring.annotation.SpringComponent;

/**
 * Adds before enter listener to check access to views.
 * Adds the Offline banner.
 * 
 */
@SpringComponent
public class ConfigureUIServiceInitListener implements VaadinServiceInitListener, HasLogger {
	
	/** default serialVersionUID */
	private static final long serialVersionUID = 1L;

	@Override
	public void serviceInit(ServiceInitEvent event) {
		event.getSource().addUIInitListener(uiEvent -> {
			final UI ui = uiEvent.getUI();
			//ui.add(new OfflineBanner());
			ui.addBeforeEnterListener(this::beforeEnter);
		});
	}
	
	/**
	 * Reroutes the user if she is not authorized to access the view. 
	 *
	 * @param event
	 *            before navigation event with event details
	 */
	private void beforeEnter(BeforeEnterEvent event) {
		
		debug(event);
        
		if (!LoginView.class.equals(event.getNavigationTarget()) 
				&& !SecurityUtils.isUserLoggedIn()) {
			event.rerouteTo(LoginView.class);
		}
		
//		final boolean accessGranted = SecurityUtils.isAccessGranted(event.getNavigationTarget(), event.getLocation());
//		if (!accessGranted) {
//			if (SecurityUtils.isUserLoggedIn()) {
//				event.rerouteTo(getLogoutLink());
//			} else {
//				event.rerouteTo(LoginView.class);
//			}
//		}
	}
	
	private void debug(BeforeEnterEvent event) {
		// Get the location object from the event
        String fullUrl = event.getLocation().getPath();  // Get the URL path
        String queryString = event.getLocation().getQueryParameters().getQueryString();  // Get the query string

        // Combine the path and query string to form the full URL
        if (!queryString.isEmpty()) {
            fullUrl += "?" + queryString;
        }
        
        getLogger().debug("beforeEnter.fullUrl:"+fullUrl+"  beforeEnter.eventTarget:"+event.getNavigationTarget());
	}
	
	private String getLogoutLink() {
		String contextPath = VaadinServlet.getCurrent().getServletContext().getContextPath();
		return contextPath + "/logout";
	}
}
