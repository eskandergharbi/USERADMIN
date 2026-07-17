package com.mobinets.nep.ua.ui.admin.groups;

import java.util.List;

import com.mobinets.nep.ua.ui.MainApplication.UALeftSideContentChanged;
import com.mobinets.nep.ua.ui.admin.AdminPageLayout;
import com.mobinets.nep.ua.ui.admin.AdminPageToolBar;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.nep.vaadin.custom.ui.explorer.ExplorerCrudPanel;
import com.mobinets.toolbox.ua.Group;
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
@Route(value = AdminPageToolBar.ENTRY_GROUPS, layout = AdminPageLayout.class)
public class GroupsView extends ExplorerCrudPanel<Group> implements HasMainApplication , HasI18nMessages {
	
	private static final long serialVersionUID = 1L;

	Grid<Group> grid;

	public GroupsView() {
		super(Group.class);
		addMainListener(this, UALeftSideContentChanged.class, e -> {
			List<Group> groups = refreshAll();
			grid.select(groups.get(0));
		});
	}
	
	@Override
	protected void setupGrid(Grid<Group> grid) {
		super.setupGrid(grid);
		this.grid = grid;
	}

	@Override
	protected Component buildDetailPanel(Group selected) {
		return new GroupPanel(selected);
	}
	
	@Override
	protected ValueProvider<Group, String> getNameColumnValueProvider() {		
		return Group::getGroupName;
	}
	
	@Override
	public void setParameter(List<String> parameters, QueryParameters queryParamerters) {
	}
	
	@Override
	public void afterNavigation(AfterNavigationEvent event) {
	}
	
	@Override
	public String getPageTitle() {
		return instanceTranslate("nep.user.admin.toolbar.groups");
	}

	@Override
	protected List<Group> findAll() {
		
		final List<Group> userGroupList = getUserAdminManager().getAllGroups();
		return userGroupList;
	}
	

}
