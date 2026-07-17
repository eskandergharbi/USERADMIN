package com.mobinets.nep.ua.ui.admin.feature;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.vaadin.tabs.PagedTabs;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.toolbox.ua.FPackage;
import com.mobinets.toolbox.ua.Feature;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid.SelectionMode;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.treegrid.TreeGrid;
import com.vaadin.flow.data.value.ValueChangeMode;

public class FeatureTopicsDialog extends Dialog implements HasI18nMessages{
	
	private static final long serialVersionUID = 7508423590699688385L;
	
	private VerticalLayout fullLayout = new VerticalLayout();
	
	private VerticalLayout leftLayout = new VerticalLayout();
	private VerticalLayout rightLayout = new VerticalLayout();
	
	private TreeGrid<TreeModule> tree;
	private SplitLayout split;
	VerticalLayout container = new VerticalLayout();
	PagedTabs tabs = new PagedTabs(container);
	
	private static final String DESCRIPTION = HasI18nMessages.translate("nep.user.admin.toolbar.window.description"); //$NON-NLS-1$
	private static final String USERGUIDE = HasI18nMessages.translate("nep.user.admin.toolbar.window.userguide"); //$NON-NLS-1$
	private static final String VTP = HasI18nMessages.translate("nep.user.admin.toolbar.window.vtp"); //$NON-NLS-1$
	private static final String WIND_CAPTION = "Feature Topics";
	
	public FeatureTopicsDialog() {
		super();
		Div titleBar = new Div();
		titleBar.getStyle().set("margin-left", "-24px");
		titleBar.getStyle().set("margin-bottom", "18px");
		titleBar.getStyle().set("width", "calc(100% + 48px)");
		titleBar.getStyle().set("margin-top", "-24px");
		titleBar.getStyle().set("color", "grey");
		
		Icon i = new Icon(VaadinIcon.CLOSE_CIRCLE);
		i.getElement().getStyle().set("float", "right");
		i.getElement().getStyle().set("width", "15px");
		i.getElement().getStyle().set("margin-right", "10px");
		i.getElement().getStyle().set("margin-top", "7px");
		i.getElement().getStyle().set("cursor", "pointer");
		
		titleBar.add(i);
		i.addClickListener(listener -> {
			close();
		});
		
		add(titleBar);
		setSizeFull();
		
		init();
	}
	
	private void init() {
		
		//TreeGrid :
		tree = new TreeGrid<>();
		tree.setSelectionMode(SelectionMode.SINGLE);
		tree.setRowsDraggable(false);
		tree.addThemeVariants(GridVariant.LUMO_NO_BORDER);
		tree.addThemeVariants(GridVariant.LUMO_NO_ROW_BORDERS);
		final TextField search = new TextField("Search");
		search.focus();
		search.setValueChangeMode(ValueChangeMode.LAZY);
		search.addValueChangeListener(event -> {
			String filter = event.getValue();
			presentComboBoxItems(filter);
		});
		leftLayout.add(search);
		presentComboBoxItems("");
		
		leftLayout.setMinWidth("230px");
		leftLayout.setMaxWidth("231px");
		VerticalLayout rightSide = new VerticalLayout();
		
		tabs.add(DESCRIPTION, rightLayout, false);
		tabs.add(USERGUIDE, rightLayout, false);
		tabs.add(VTP, rightLayout, false);
		
		rightSide.add(tabs, container);
		rightSide.setMinWidth("540px");
		container.setMinWidth("540px");
		
		tabs.addSelectedChangeListener(listener -> {
			Set<TreeModule> t1 = tree.getSelectedItems();
			if(t1 != null && !t1.isEmpty())
			{
				Iterator<TreeModule> treeItemsIterator = t1.iterator();
				TreeModule t2 = treeItemsIterator.next();
				String featureId = t2.getFeatureId();
				
				String selectedLabel = listener.getLabel();
				switch (selectedLabel)
				{
					case "Description":
						showDescription(featureId);
						break;
					case "User Guide":
						showUserGuide(featureId);
						break;
					case "Validation Test Plan":
						ShowVTPPanel(featureId);
						break;
					default:
						break;
				}
			}
		});
		
		tree.addSelectionListener(listener -> {
			TreeModule selected = listener.getFirstSelectedItem().get();
			String featureId = selected.getFeatureId();
			Tab selectedTab = tabs.getSelectedTab();
			String selectedLabel = tabs.getText(selectedTab);
			switch (selectedLabel)
			{
				case "Description":
					showDescription(featureId);
					break;
				case "User Guide":
					showUserGuide(featureId);
					break;
				case "Validation Test Plan":
					ShowVTPPanel(featureId);
					break;
				default:
					break;
			}
		});
		
		tabs.select(tabs.get("Validation Test Plan"));
		split = new SplitLayout(leftLayout, rightSide);
		fullLayout.add(split);
		
		add(new H3(WIND_CAPTION), fullLayout);
		open();
	}
	
	private void presentComboBoxItems(String filter) {
		
		tree.getTreeData().clear();
		
		final List<FPackage> fPackages = HasMainApplication.getCurrent().getUserAdminManager().getAllFeaturePackages();
		
		if(fPackages != null & !fPackages.isEmpty())
		{
			for (FPackage fPackage : fPackages)
			{
				TreeModule rootItem = new TreeModule(fPackage.getPackageName());
				tree.getTreeData().addItem(null, rootItem);
				List<Feature> a = HasMainApplication.getCurrent().getUserAdminManager().getFeatures(fPackage.getId());
				if(null != a && !a.isEmpty())
				{
					for (Feature feature : a)
					{
						if(!feature.getFeatureName().toLowerCase().startsWith(filter.toLowerCase()))
							continue;
						TreeModule childItem = new TreeModule(feature.getFeatureName(), feature.getId());
						tree.getTreeData().addItem(rootItem, childItem);
					}
					tree.expand(rootItem);
				}
			}
			tree.removeAllColumns();
			tree.addHierarchyColumn(TreeModule::getPackageName).setAutoWidth(true).setKey("tree");
			leftLayout.add(tree);
		}
		
	}
	
	private void showDescription(String featureId) {
		if(featureId != null)
		{
			rightLayout.removeAll();
			Text descriptionLabel = new Text("");
			String description;
			try
			{
				description = HasMainApplication.getCurrent().getUserAdminManager().getFeatureDescription(featureId);
				descriptionLabel = new Text(description != null ? description : "");
				rightLayout.add(descriptionLabel);
			}
			catch(UserAdminException e)
			{
				e.printStackTrace();
			}
		}
	}
	
	private void showUserGuide(String featureId) {
		if(featureId != null)
		{
			rightLayout.removeAll();
			Text descriptionLabel = new Text("");
			String userGuide;
			try
			{
				userGuide = HasMainApplication.getCurrent().getUserAdminManager().getFeatureUserGuide(featureId);
				descriptionLabel = new Text(userGuide != null ? userGuide : "");
				rightLayout.add(descriptionLabel);
			}
			catch(UserAdminException e)
			{
				e.printStackTrace();
			}
		}
	}
	
	private void ShowVTPPanel(String featureId) {
		if(featureId != null)
		{
			rightLayout.removeAll();
			Text descriptionLabel = new Text("");
			String vtp;
			try
			{
				vtp = HasMainApplication.getCurrent().getUserAdminManager().getFeatureVTP(featureId);
				descriptionLabel = new Text(vtp != null ? vtp : "");
				rightLayout.add(descriptionLabel);
			}
			catch(UserAdminException e)
			{
				e.printStackTrace();
			}
		}
	}
	
}
