package com.mobinets.nep.ua.ui.admin.feature;

import java.util.List;

import com.mobinets.nep.ua.ui.MainApplication.UALeftSideContentChanged;
import com.mobinets.nep.ua.ui.admin.AdminPageLayout;
import com.mobinets.nep.ua.ui.admin.AdminPageToolBar;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.nep.vaadin.custom.ui.explorer.ExplorerCrudPanel;
import com.mobinets.toolbox.ua.FPackage;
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
@Route(value = AdminPageToolBar.ENTRY_TECHNICALDOCUMENTATION, layout = AdminPageLayout.class)
public class FPackagesView extends ExplorerCrudPanel<FPackage> implements HasMainApplication , HasI18nMessages{
	
	private static final long serialVersionUID = 1L;
	private Grid<FPackage> grid;

	public FPackagesView() {
		super(FPackage.class);
		addMainListener(this, UALeftSideContentChanged.class, e -> {
			List<FPackage> groups = refreshAll();
			grid.select(groups.get(0));
		});
	}
	
	@Override
	protected void setupGrid(Grid<FPackage> grid) {
		super.setupGrid(grid);
		this.grid = grid;
	}
	
	@Override
	protected Component buildDetailPanel(FPackage selected) {
		return new TechnicalDocumentationPanel(selected);
	}
	
	@Override
	protected ValueProvider<FPackage, String> getNameColumnValueProvider() {		
		return FPackage::getPackageName;
	}
	
	@Override
	public void setParameter(List<String> parameters, QueryParameters queryParamerters) {
	}
	
	@Override
	public void afterNavigation(AfterNavigationEvent event) {
	}
	
	@Override
	public String getPageTitle() {
		return HasI18nMessages.translate("nep.user.admin.toolbar.TechnicalDocumentation");
	}
	
	@Override
	protected List<FPackage> findAll() {
		final List<FPackage> TechnicalDocList = getUserAdminManager().getAllFeaturePackages();
		return TechnicalDocList;
	}
	

}
