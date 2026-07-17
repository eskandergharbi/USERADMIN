package com.mobinets.nep.ua.ui.login;


import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.ua.ui.AppConst;
import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.util.UrlUtils;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.component.login.LoginOverlay;
import com.vaadin.flow.component.page.Viewport;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.AfterNavigationObserver;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route
@PageTitle("NEP User Administration")
@JsModule("./styles/shared-styles.js")
@Viewport(AppConst.VIEWPORT)
public class LoginView extends LoginOverlay implements BeforeEnterObserver,AfterNavigationObserver,HasLogger {
	
	private static final long serialVersionUID = 5853034700254012935L;
	
	
	
	public LoginView() {
		LoginI18n i18n = buildDefaultI18n();
		setI18n(i18n);
		//addLoginListener(this::loginListener);
		setForgotPasswordButtonVisible(false);
		setAction("login");
		
		//comment out below 3 lines to display login view
		
		//		UI.getCurrent().getPage().executeJs("document.getElementById('vaadinLoginUsername').value = 'global-admin'");
		//		UI.getCurrent().getPage().executeJs("document.getElementById('vaadinLoginPassword').value = 'manager'");
		//		UI.getCurrent().getPage().executeJs("document.getElementById('vaadinLoginForm').submit()");
		
		// Add listeners to reset the error when the user starts typing again
	    getElement().executeJs(
	        "document.getElementById('vaadinLoginUsername').addEventListener('input', () => this.error = false);" +
	        "document.getElementById('vaadinLoginPassword').addEventListener('input', () => this.error = false);"
	    );
		
	}
	
	
	private LoginI18n buildDefaultI18n() {
		LoginI18n i18n = LoginI18n.createDefault();
		i18n.setHeader(new LoginI18n.Header());
		i18n.getHeader().setDescription("USER ADMINISTRATION");
		//		i18n.setAdditionalInformation("Fixed Network Inventory");
		i18n.setForm(new LoginI18n.Form());
		i18n.getForm().setSubmit("Sign in");
		//		i18n.getForm().setTitle("NEP Fixed Network Inventory");
		i18n.getForm().setUsername("Username");
		i18n.getForm().setPassword("Password");
		return i18n;
	}
	
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		if(SecurityUtils.isUserLoggedIn())
		{
			getLogger().info("forward to /");
			event.forwardTo("/");
		}
		else
		{
			setOpened(true);
			
			if (event.getLocation().getQueryParameters().getParameters().containsKey("error")) {
			    String errorMessage = event.getLocation().getQueryParameters().getParameters().get("error").get(0);
			    
			    errorMessage = UrlUtils.decode(errorMessage);
			    
			    setError(true);
			    // Retrieve existing i18n settings instead of creating a new one
			    LoginI18n i18n = buildDefaultI18n();

	            // Modify only the error message, keeping the rest unchanged
	            i18n.getErrorMessage().setTitle("Authentication Failed"); // Customize error title
	            i18n.getErrorMessage().setMessage(errorMessage); // Set actual error message

	            // Apply the updated i18n settings
	            setI18n(i18n);
			}
			
				
		}
		
	}
	
	@Override
	public void afterNavigation(AfterNavigationEvent event) {
		//setError(event.getLocation().getQueryParameters().getParameters().containsKey("error"));
	}
	
}
