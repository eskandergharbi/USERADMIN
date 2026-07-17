package com.mobinets.nep.ua.ui.admin.actions;

import java.util.List;

import com.mobinets.nep.ua.ui.MainApplication.UALeftSideContentChanged;
import com.mobinets.nep.ua.ui.admin.AdminPageLayout;
import com.mobinets.nep.ua.ui.admin.AdminPageToolBar;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.nep.vaadin.custom.ui.explorer.ExplorerCrudPanel;
import com.mobinets.toolbox.ua.ActionGroup;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.function.ValueProvider;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 *
 * @author majouz
 */
@Route(value = AdminPageToolBar.ENTRY_ACTIONS, layout = AdminPageLayout.class)
public class ActionGroupsView extends ExplorerCrudPanel<ActionGroup> implements HasMainApplication,HasI18nMessages{
	
	private static final long serialVersionUID = 1L;
	private Grid<ActionGroup> grid;

	public ActionGroupsView() {
		super(ActionGroup.class);
		addMainListener(this, UALeftSideContentChanged.class, e -> {
			List<ActionGroup> groups = refreshAll();
			grid.select(groups.get(0));
		});
	}
	
	@Override
	protected void setupGrid(Grid<ActionGroup> grid) {
		super.setupGrid(grid);
		this.grid = grid;
	}
	
	@Override
	protected Component buildDetailPanel(ActionGroup selected) {
		return new ActionFilterPanel(selected);
	}
	@Override
	protected ValueProvider<ActionGroup, String> getNameColumnValueProvider() {		
		return ActionGroup::getGroupActionName;
	}
	
	@Override
	public void setParameter(List<String> parameters, QueryParameters queryParamerters) {
	}
	
	@Override
	public void afterNavigation(AfterNavigationEvent event) {
	}
	
	@Override
	public String getPageTitle() {
		return instanceTranslate("nep.user.admin.toolbar.actions");
	}

	@Override
	protected List<ActionGroup> findAll() {
		final List<ActionGroup> actionCategoryList = getUserAdminManager().getAllActionGroups();
		return actionCategoryList;
	}
	

}
