package com.mobinets.nep.ua.ui.admin;

import com.mobinets.nep.ua.ui.MainLayout;
import com.mobinets.nep.ua.ui.mixins.HasViewManager;
import com.mobinets.nep.vaadin.custom.ui.explorer.ExplorerPageLayout;
import com.mobinets.nep.vaadin.custom.ui.explorer.ExplorerPageToolBar;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RoutePrefix;

@ParentLayout(MainLayout.class)
@RoutePrefix(value = HasViewManager.MAIN_NAVIGATION_ADMIN)
public class AdminPageLayout extends ExplorerPageLayout {

	
	
	public AdminPageLayout() {
	}

	@Override
	protected ExplorerPageToolBar createMenuBar() {
		return new AdminPageToolBar();
	}
	
	

}
