/**
 * 
 */
package com.mobinets.nep.ua.ui.admin.users;

import java.util.ArrayList;
import java.util.List;

import com.mobinets.nep.ua.ui.AppConst;
import com.mobinets.nep.ua.ui.MainApplication.UALeftSideContentChanged;
import com.mobinets.nep.ua.ui.MainApplication.UAToolBarSelectionChanged;
import com.mobinets.nep.ua.ui.admin.AdminPageLayout;
import com.mobinets.nep.ua.ui.admin.AdminPageToolBar;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.nep.vaadin.custom.ui.explorer.ExplorerCrudPanel;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserTypeEnum;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.function.ValueProvider;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouteAlias;
import com.vaadin.flow.server.PWA;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 *
 * @author majouz
 */
@Route(value = AdminPageToolBar.ENTRY_USERS, layout = AdminPageLayout.class)
@RouteAlias(value = "", layout = AdminPageLayout.class, absolute = true)
@PWA(name = "NEP User Administration", shortName = "NEP UA", iconPath = "icons/nuiva-32x32px favicon.png", startPath = "login", backgroundColor = "#227aef", themeColor = "#227aef", offlinePath = "offline-page.html", offlineResources = {
"images/offline-login-banner.jpg" })
public class UsersView extends ExplorerCrudPanel<User> implements HasMainApplication , HasI18nMessages{
	
	private static final long serialVersionUID = 1L;

	Grid<User> grid;

	public UsersView() {
		super(User.class);
		
		addMainListener(this, UALeftSideContentChanged.class, e -> {
			List<User> users = refreshAll();
			grid.select(users.get(0));
		});
		
		
		addMainListener(this, UAToolBarSelectionChanged.class, e -> {

		});
	}
		
	@Override
	protected ValueProvider<User, String> getNameColumnValueProvider() {		
		return User::getUsername;
	}
	
	
	@Override
	protected void setupGrid(Grid<User> grid) {
		super.setupGrid(grid);
		this.grid = grid;
	}
	
	
	@Override
	public void setParameter(List<String> parameters, QueryParameters queryParamerters) {
	}
	
	@Override
	public void afterNavigation(AfterNavigationEvent event) {
	}
	
	@Override
	public String getPageTitle() {
		return instanceTranslate("nep.user.admin.toolbar.users");
	}
	
	
	@Override
	protected Component buildDetailPanel(User selected) {
		return new UserPanel(selected);
	}

	@Override
	protected List<User> findAll() {
		
		final List<User> userList = getUserAdminManager().getAllUsers();
		List<User> users=new ArrayList<>();
        if (userList != null && !userList.isEmpty())
        {	
            List<User> customerUsers=new ArrayList<>();
            for (User user : userList)
            {
            	if(user.getUserType() == UserTypeEnum.REGULAR_USER || user.getUserType() == UserTypeEnum.CUSTOMER_ADMIN )
            	{	
            		if(user.getUserType() == UserTypeEnum.CUSTOMER_ADMIN ){
            			customerUsers.add(user);
            		}else{
            			users.add(user);
            		}
            	}
               
            }
    		for(User cu:customerUsers){
    			users.add(0,cu);
    		}
        }
        return users;
	}
	

}
