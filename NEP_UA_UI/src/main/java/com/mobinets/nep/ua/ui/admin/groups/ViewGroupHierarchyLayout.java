package com.mobinets.nep.ua.ui.admin.groups;

import java.util.ArrayList;
import java.util.List;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.ui.admin.events.EventMainPanel.EventFilterResultHeader;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.nep.vaadin.custom.ui.export.CSVFileBuilder;
import com.mobinets.nep.vaadin.custom.ui.export.ExportUtils;
import com.mobinets.toolbox.ua.GroupRelationship;
import com.mobinets.toolbox.ua.RelationshipTypeEnum;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.textfield.TextFieldVariant;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.server.StreamResource;

public class ViewGroupHierarchyLayout extends VerticalLayout implements HasI18nMessages{
	
	private static final long serialVersionUID = 9219068790243195459L;
	
	/*********** UI **************/
	private VerticalLayout mainLayout;
	private Grid<GroupRelationship> filterTable;
	private final String FROM_GROUP_PROP_ID = instanceTranslate("nep.user.admin.panel.import.group.hierarchy.from.group");
	private final String TO_GROUP_PROP_ID = instanceTranslate("nep.user.admin.panel.import.group.hierarchy.to.group");
	private final String RELATIONSHIP_TYPE_PROP_ID = instanceTranslate("nep.user.admin.panel.import.group.hierarchy.relationship.type");
	private TextField toStringFilter;
	private TextField fromStringFilter;
	private TextField relStringFilter;
	
	public ViewGroupHierarchyLayout() {
		init();
	}
	
	private void init() {
		filterTable = buildTable();
		fillTable();
		String fileName = "EventReport.csv"; //$NON-NLS-1$
		Grid<GroupRelationship> tmpTable = filterTable;
		Component download = ExportUtils.buildExportToCsv(new StreamResource(fileName, new CSVFileBuilder<>(tmpTable, () -> ",")::build));
		download.getElement().setText(instanceTranslate("nep.user.admin.event.export"));
//		HasMainApplication.getCurrent().requestExitNotificationOneTimePass();
		Hr hr = new Hr();
		mainLayout = new VerticalLayout(filterTable, hr, download);
		mainLayout.setAlignItems(Alignment.END);
		mainLayout.setHeight("370px");
		this.setHeight("390px");;
		this.add(mainLayout);
	}
	
	private Grid<GroupRelationship> buildTable() {
		filterTable = new Grid<GroupRelationship>();
		filterTable.setWidth("100%");
		filterTable.setHeight("99%");
		
		// To get a bold Header Row
		filterTable.addColumn(GroupRelationship::getFromGroup).setHeader(new Span(FROM_GROUP_PROP_ID) {{
	        getStyle().set("font-weight", "bold");
	    }}).setAutoWidth(true).setKey(FROM_GROUP_PROP_ID);
		filterTable.addColumn(GroupRelationship::getToGroup).setHeader(new Span(TO_GROUP_PROP_ID) {{
	        getStyle().set("font-weight", "bold");
	    }}).setAutoWidth(true).setKey(TO_GROUP_PROP_ID);
		filterTable.addColumn(GroupRelationship::getRelationshipType).setHeader(new Span(RELATIONSHIP_TYPE_PROP_ID) {{
	        getStyle().set("font-weight", "bold");
	    }}).setAutoWidth(true).setKey(RELATIONSHIP_TYPE_PROP_ID);
		
		prepareFilterFields();
		return filterTable;
	}
	
	private void prepareFilterFields() {
		HeaderRow headerRow = filterTable.appendHeaderRow();
		
		toStringFilter = gridTextFieldFilter(TO_GROUP_PROP_ID, headerRow);
		fromStringFilter = gridTextFieldFilter(FROM_GROUP_PROP_ID, headerRow);
		relStringFilter = gridTextFieldFilter(RELATIONSHIP_TYPE_PROP_ID, headerRow);
	}
	
	private TextField gridTextFieldFilter(String columnKey, HeaderRow headerRow) {
		TextField filter = new TextField();
		filter.setValueChangeMode(ValueChangeMode.TIMEOUT);
		filter.addThemeVariants(TextFieldVariant.LUMO_SMALL);
		filter.addValueChangeListener(event -> this.onFilterChange());
		filter.setWidthFull();
		headerRow.getCell(filterTable.getColumnByKey(columnKey)).setComponent(filter);
		return filter;
	}
	
	private void onFilterChange() {
		@SuppressWarnings("unchecked")
		ListDataProvider<GroupRelationship> listDataProvider = (ListDataProvider<GroupRelationship>) filterTable.getDataProvider();
		// Since this will be the only active filter, it needs to account for all values of my filter fields
		listDataProvider.setFilter(item -> {
			boolean toStringFilterMatch = true;
			boolean fromStringFilterMatch = true;
			boolean relFilterMatch = true;
			
			if(!toStringFilter.isEmpty())
			{
				toStringFilterMatch = item.getToGroup().getName().contains(toStringFilter.getValue());
			}
			if(!fromStringFilter.isEmpty())
			{
				fromStringFilterMatch = String.valueOf(item.getFromGroup().getGroupName()).contains(fromStringFilter.getValue());
			}
			if(!relStringFilter.isEmpty())
			{
				relFilterMatch = item.getRelationshipType().name().equals(relStringFilter.getValue());
			}
			return toStringFilterMatch && fromStringFilterMatch && relFilterMatch;
		});
	}
	
	public void fillTable() {
		
		List<GroupRelationship> items = new ArrayList<>();
		try
		{
			List<GroupRelationship> relationships = HasMainApplication.getCurrent().getUserAdminManager().getAllGroupRelationships(RelationshipTypeEnum.REPORTING_TO);
			if(relationships != null && relationships.size() > 0)
			{
				for (GroupRelationship groupRelationship : relationships)
				{
					//					filterTable.addItem(new Object[]{groupRelationship.getFromGroup().getGroupName(), groupRelationship.getToGroup().getGroupName(), groupRelationship.getRelationshipType().name()}, groupRelationship.getId());
					items.add(new GroupRelationship(groupRelationship.getFromGroup(), groupRelationship.getToGroup(), groupRelationship.getRelationshipType()));
				}
				filterTable.setItems(items);
			}
		}
		catch(UserAdminException e)
		{
			e.printStackTrace();
		}
		
	}
	
}
