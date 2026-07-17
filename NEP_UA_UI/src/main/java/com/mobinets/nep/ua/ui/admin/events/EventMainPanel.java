package com.mobinets.nep.ua.ui.admin.events;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.vaadin.olli.FileDownloadWrapper;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.ui.Images;
import com.mobinets.nep.ua.ui.admin.AdminPageLayout;
import com.mobinets.nep.ua.ui.admin.AdminPageToolBar;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.nep.ua.ui.util.CustomExcelExporter;
import com.mobinets.nep.vaadin.custom.ui.common.components.ComponentsUtil.BlockListLayout;
import com.mobinets.nep.vaadin.custom.ui.common.components.layout.Panel;
import com.mobinets.nep.vaadin.custom.ui.explorer.ExplorerPage;
import com.mobinets.nep.vaadin.custom.ui.filters.input.FilterInputFactory;
import com.mobinets.nep.vaadin.custom.ui.filters.input.text.StringFilterInput;
import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.ActionGroup;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.PermissionItem;
import com.mobinets.toolbox.ua.PermissionItemType;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserEvent;
import com.mobinets.toolbox.ua.UserEventFilter;
import com.vaadin.flow.component.AbstractField;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.Html;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.Grid.Column;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.function.ValueProvider;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.StreamResource;

@Route(value = AdminPageToolBar.ENTRY_EVENTS, layout = AdminPageLayout.class)
public class EventMainPanel extends ExplorerPage implements HasMainApplication,HasI18nMessages {
        private static final long serialVersionUID = -1115388798297850026L;
        private static final String ANY_SERVER = "Default Server";

        private static final String FORM_DATA_KEY = "FORM_DATA_KEY";
        private Grid<UserEvent> table;
        private  FileDownloadWrapper xlsWrapper;
        private StreamResource sr;
        private String[] headers;
        
        List<Component> form = new ArrayList<>();
        VerticalLayout tableLayout;
        VerticalLayout resultPanelLayout;
        IdentityHashMap<StringFilterInput, ValueProvider<UserEvent, ?>> filtersProvider = new IdentityHashMap<>();

        public EventMainPanel() {
              init();
        }
        
        @Override
        public String getPageTitle() {
        	return instanceTranslate("nep.user.admin.toolbar.events");
        }
        
    	@Override
    	public void afterNavigation(AfterNavigationEvent event) {
    	}
        
        @Override
        public void setParameter(List<String> parameters, QueryParameters queryParamerters) {
        }

        private void init() {

        	// Use a bold span to minimize the height of the caption content
        	Span searchCriteriaSpan = new Span(instanceTranslate("nep.user.admin.event.search.criteria"));
        	searchCriteriaSpan.getStyle().set("font-weight", "bold");
        	searchCriteriaSpan.getElement().getStyle().set("margin-top", "10px");
        	
        	HorizontalLayout buttonLayout = new HorizontalLayout();
        	buttonLayout.add(buildFilterApplyButton());
        	buttonLayout.add(buildFilterResetButton());
        	buttonLayout.getStyle().set("margin-inline-start", "auto");
        	
        	HorizontalLayout seachCriteriaLayout = new HorizontalLayout(searchCriteriaSpan, buttonLayout);
        	seachCriteriaLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
        	seachCriteriaLayout.setWidthFull();
        	
                Panel filterPanel = Panel.buildHorizontal()
                                .withCaptionContent(seachCriteriaLayout)
                                .withContent(buildFilterPanelContent());

                Div div = new Div();
        		div.add(filterPanel);
        		div.setWidthFull();
        		
                Span resultSpan = new Span(instanceTranslate("nep.user.admin.event.result"));
            	resultSpan.getStyle().set("font-weight", "bold");
            	
                Panel resultPanel = Panel.buildVertical()
                                .withCaptionContent(resultSpan)
                                .withContent(buildResultPanelContent());
                
                getContent().add(div, resultPanel);
                getContent().setPadding(true);

                resetResultLayout();
        }

        private Component buildFilterPanelContent(){

        		HorizontalLayout firstLine = new HorizontalLayout();
//        		firstLine.setWidthFull();
        		
        		Component versionComponent = initFilterField(EventFilterOptions.Version, instanceTranslate(EventFilterOptions.Version.getI18Key()));
                Component projectComponent = initFilterField(EventFilterOptions.Project, instanceTranslate(EventFilterOptions.Project.getI18Key()));
                Component regionComponent = initFilterField(EventFilterOptions.Region , instanceTranslate(EventFilterOptions.Region.getI18Key()));
                Component zoneComponent = initFilterField(EventFilterOptions.Zone, instanceTranslate(EventFilterOptions.Zone.getI18Key()));
                Component formDateComponent = initFilterField(EventFilterOptions.FromDate, instanceTranslate(EventFilterOptions.FromDate.getI18Key()));
                
                firstLine.add(versionComponent, projectComponent, regionComponent, zoneComponent, formDateComponent);
                
                // To get look much better
                firstLine.setFlexGrow(1, versionComponent, projectComponent, regionComponent, zoneComponent, formDateComponent);
                
                HorizontalLayout secondLine = new HorizontalLayout();
//                secondLine.setWidthFull();
                
                Component userComponent = initFilterField(EventFilterOptions.User, instanceTranslate(EventFilterOptions.User.getI18Key()));
                Component actionComponent = initFilterField(EventFilterOptions.Action, instanceTranslate(EventFilterOptions.Action.getI18Key()));
                Component actionGroupComponent = initFilterField(EventFilterOptions.ActionGroup, instanceTranslate(EventFilterOptions.ActionGroup.getI18Key()));
                Component moduleComponent = initFilterField(EventFilterOptions.Module,  instanceTranslate(EventFilterOptions.Module.getI18Key()));
                
                Component toDateComponent = initFilterField(EventFilterOptions.ToDate, instanceTranslate(EventFilterOptions.ToDate.getI18Key()));

                secondLine.add(actionComponent, actionGroupComponent, moduleComponent, userComponent, toDateComponent);
                
                // To get look much better
                secondLine.setFlexGrow(1, actionComponent, actionGroupComponent, moduleComponent, userComponent, toDateComponent);
                
//                BlockListLayout layout = BlockListLayout.build("0 10px 5px 10px")
//                                .withComponents(firstLine).withComponents(secondLine);
                
                Div layout = new Div(firstLine, secondLine);
                layout.setWidthFull();
                layout.getStyle().set("margin-left", "10px");
                layout.getStyle().set("margin-right", "10px");
                layout.getStyle().set("margin-bottom", "10px");
                
                return layout;
        }

        private Component buildFilterButtons(){
                HorizontalLayout layout = new HorizontalLayout();
                layout.setSizeUndefined();
                layout.add(buildFilterApplyButton());
                layout.add(buildFilterResetButton());
//              layout.getStyle().set("background", "lightgreen");
                layout.setDefaultVerticalComponentAlignment(Alignment.END);
                return layout;
        }


        private Button buildFilterApplyButton(){
                Button apply = new Button(instanceTranslate("nep.user.admin.event.search"), evt ->{
//                      ProgressBar progressBar = new ProgressBar();
//              progressBar.setIndeterminate(true);
//              Dialog progressWindow = new Dialog(new Label("Going live with ") , progressBar);
//              UI.getCurrent().add(progressBar);
//              progressWindow.addOpenedChangeListener(ev ->{
//                      UI.getCurrent().access(() ->{
//                      });
//              });
//              progressWindow.open();

                UI.getCurrent().access(() -> applySearchCriteria());
//              progressWindow.close();


                });

                apply.setIcon(new Image("img/search.png", ""));

                return apply;
        }


        private Button buildFilterResetButton(){
                Button reset = new Button(instanceTranslate("nep.user.admin.event.reset"), evt ->{
                        resetSearchCriteria();
                });

                reset.setIcon(new Image("img/delete.png",""));
                return reset;
        }



        private Component buildResultPanelContent(){
                resultPanelLayout = new VerticalLayout();


                resultPanelLayout.setSpacing(false);
                resultPanelLayout.setPadding(false);

                Component grid = buildUserEventGrid();
                grid.getElement().getStyle().set("height", "88%");


                Component footer = buildResultFooter();
                footer.getElement().getStyle().set("height", "10%");


                //resultPanelLayout.setVisible(false);
                resultPanelLayout.add(grid);
                resultPanelLayout.add(footer);
                resultPanelLayout.setSizeFull();
                return resultPanelLayout;
        }

        private Component buildResultFooter(){
                HorizontalLayout hLayout = new HorizontalLayout();
                hLayout.setDefaultVerticalComponentAlignment(Alignment.BASELINE);
                hLayout.setSizeFull();

                Label label = new Label("");
                hLayout.add(label);

                Component button = buildResultExportButton();
                button.getElement().getStyle().set("margin-left", "auto");
                hLayout.add(button);
//              hLayout.getStyle().set("background", "pink");

                return hLayout;
        }

		private Component buildResultExportButton() {
			String log = "This Table is EMPTY!";
			ByteArrayInputStream byteArr = new ByteArrayInputStream(log.toString().getBytes());
			StreamResource initSr = new StreamResource("error.xls", () -> { return byteArr; });
			Button exportBtn = new Button(instanceTranslate("nep.user.admin.event.export"), Images.EXCEL_16x16.create());
			if(xlsWrapper==null)xlsWrapper = new FileDownloadWrapper(initSr);
			xlsWrapper.wrapComponent(exportBtn);
			return xlsWrapper;
		}
		
		private void updateExport() {
			String fileName = "EventReport";
			if(table == null)
			{
				String log = "This Table is EMPTY!";
				sr = new StreamResource("error.xls", () -> {
					return new ByteArrayInputStream(log.toString().getBytes());
				});
			}
			else if(table != null) {
				CustomExcelExporter<UserEvent> xlsExporter = new CustomExcelExporter<UserEvent>(table, "EventReport" , "EventReport"); 
				List<UserEvent> data = xlsExporter.getAllGridRows(table);
    			List<Object[]> fragmentedData = new ArrayList<>();
    			for (int k = 0; k < data.size(); k++)
    			{
    				UserEvent point = data.get(k);
    				fragmentedData.add(new Object[] { point.getUserName(), point.getAction(), point.getActionCategory(), point.getObjectType(), point.getObjectName(), point.getDetails(),
    				        point.getModuleEnum(), point.getVersionName(), point.getProjetName(), point.getRegionName(), point.getZoneName(), point.getEventdate() });
    			}
                InputStream is = xlsExporter.export(headers , fragmentedData);
                ByteArrayInputStream bais;
				try
				{
					bais = new ByteArrayInputStream(IOUtils.toByteArray(is));
					sr = new StreamResource(fileName.replaceAll(" ", "") + ".xlsx" , () -> {return bais;});
				}
				catch(IOException e)
				{
					e.printStackTrace();
				}
			}
			UI.getCurrent().access(() -> xlsWrapper.setResource(sr));
		}
        
        private Component buildUserEventGrid(){
                tableLayout = new VerticalLayout();
                tableLayout.setSpacing(false);
                tableLayout.setPadding(false);
                tableLayout.setSizeFull();
                return tableLayout;
        }

        private Component buildFilterColumn(Grid<UserEvent> table, Column<?> c, HeaderRow filterRow, ValueProvider<UserEvent, ?> dp){
        	StringFilterInput searchBar = FilterInputFactory.newStringFilterInput();
        searchBar.setPlaceholder("Filter");
        searchBar.addValueChangeListener(e -> applyFilter(table));
        searchBar.setSizeFull();

        filterRow.getCell(c).setComponent(searchBar);

        filtersProvider.put(searchBar, dp);


        return searchBar;
        }



        @SuppressWarnings("unchecked")
        private void applyFilter(Grid<UserEvent> table){
                ListDataProvider<UserEvent> dataProvider = (ListDataProvider<UserEvent>)table.getDataProvider();
                dataProvider.clearFilters();

                filtersProvider.forEach((filter, valueProvider) ->{
                        if(filter.getValue() != null)
                                dataProvider.addFilter(
                                        event -> StringUtils.containsIgnoreCase(String.valueOf(valueProvider.apply(event)),
                                                        filter.getValue()));
                });
                UI.getCurrent().access(() -> updateExport());
        }

        private Component initFilterField(EventFilterOptions option, String label) {
            switch (option)
            {
                case Action:
                {
                    ComboBox<ActionEnum> actions = buildFilterCombobox(label);
                    actions.setAllowCustomValue(false);
                    actions.setItems(ActionEnum.values());
                    ComponentUtil.setData(actions, FORM_DATA_KEY, option);
                    form.add(actions);
                    return actions;
                }
                case ActionGroup:
                {
                    ComboBox<ActionGroup> groups = buildFilterCombobox(label);
                    List<ActionGroup> groupList = getUserAdminManager().getAllActionGroups();
                    if (groupList != null)
                    {
                        groups.setItems(groupList);
                    }
                    ComponentUtil.setData(groups, FORM_DATA_KEY, option);
                    form.add(groups);
                    return groups;
                }
                case FromDate:
                {
                    DatePicker fromDate = new DatePicker(label);
                    ComponentUtil.setData(fromDate, FORM_DATA_KEY, option);
                    form.add(fromDate);
                    return fromDate;
                }
                case Module:
                {
                    ComboBox<String> modules = buildFilterCombobox(label);
                    ModuleEnum[] moduleList = ModuleEnum.values();
                    if (moduleList != null){
                            String[] moduleListStr = new String[moduleList.length];
                            for(int i=0; i< moduleList.length; i++)
                                    moduleListStr[i] = moduleList[i].name();

                            modules.setItems(moduleListStr);
                    }
                    ComponentUtil.setData(modules, FORM_DATA_KEY, option);
                    form.add(modules);
                    return modules;
                }
                case Project:
                {
                    ComboBox<String> projects = buildFilterCombobox(label);
                    Set<PermissionItem> projectList = getPermissionItemProvider().getPermissionItems(PermissionItemType.PROJECTS);
                    if (projectList != null)
                    {
                        projects.setItems(projectList.stream().map(PermissionItem::getName).collect(Collectors.toList()));
                    }
                    ComponentUtil.setData(projects, FORM_DATA_KEY, option);
                    form.add(projects);
                    return projects;
                }
                case Region:
                {
                    ComboBox<String> regions = buildFilterCombobox(label);
                    Set<PermissionItem> regionList = getPermissionItemProvider().getPermissionItems(PermissionItemType.REGIONS);
                    if (regionList != null)
                    {
                        regions.setItems(regionList.stream().map(PermissionItem::getName).collect(Collectors.toList()));
                    }
                    ComponentUtil.setData(regions, FORM_DATA_KEY, option);
                    form.add(regions);
                    return regions;
                }
                case ToDate:
                {
                    DatePicker toDate = new DatePicker(label);
                    // don't default to now(), leave null so it's optional
                    ComponentUtil.setData(toDate, FORM_DATA_KEY, option);
                    form.add(toDate);
                    return toDate;
                }
                case User:
                {
                    ComboBox<User> users = buildFilterCombobox(label);
                    List<User> userList = getUserAdminManager().getAllUsers();
                    if (userList != null) {
                        users.setItems(userList);
                    }
                    ComponentUtil.setData(users, FORM_DATA_KEY, option);
                    form.add(users);
                    return users;
                }
                case Version:
                {
                    ComboBox<String> versions = buildFilterCombobox(label);
                    Set<PermissionItem> versionList = getPermissionItemProvider().getPermissionItems(PermissionItemType.VERSIONS);
                    if (versionList != null)
                    {
                        versions.setItems(versionList.stream().map(PermissionItem::getName).collect(Collectors.toList()));
                    }
                    ComponentUtil.setData(versions, FORM_DATA_KEY, option);
                    form.add(versions);
                    return versions;
                }
                case Zone:
                {
                    ComboBox<String> zones = buildFilterCombobox(label);
                    Set<PermissionItem> zonesList = getPermissionItemProvider().getPermissionItems(PermissionItemType.ZONES);
                    if (zonesList != null)
                    {
                        zones.setItems(zonesList.stream().map(PermissionItem::getName).collect(Collectors.toList()));
                    }
                    ComponentUtil.setData(zones, FORM_DATA_KEY, option);
                    form.add(zones);
                    return zones;
                }

                default:
                    break;

            }
            TextField tf = new TextField(label);
            // if using the fallback text field, register it too
            ComponentUtil.setData(tf, FORM_DATA_KEY, EventFilterOptions.valueOf(label)); // optional: adjust if needed
            form.add(tf);
            return tf;
        }


        private void applySearchCriteria(){



                try{
                        resetResultLayout();
                        List<UserEvent> result = null;
                        try {
                                result = getUserAdminManager().getUserEvents(buildFilter(form));
                        } catch (UserAdminException e) {
                                Notification.show(e.getMessage());
                        }

                        if (result != null && result.size() > 0){
                                table = buildTable(result);


                                HorizontalLayout horizontalLayout = (HorizontalLayout)resultPanelLayout.getComponentAt(1);
                                Html html = new Html("<b>" //$NON-NLS-1$
                            + instanceTranslate("nep.user.admin.event.total.row") //$NON-NLS-1$
                            + ": <span style='color:blue'>" + result.size() //$NON-NLS-1$
                            + "</span></b>");
                                horizontalLayout.replace(horizontalLayout.getComponentAt(0), html);




                                tableLayout.getElement().appendChild(table.getElement());
                                resultPanelLayout.setVisible(true);
                                
                                UI.getCurrent().access(() -> updateExport());
                        }
                        else{
                    Notification.show(instanceTranslate("nep.user.admin.event.no.result"), //$NON-NLS-1$
                            5000, Position.BOTTOM_CENTER).addThemeVariants(NotificationVariant.LUMO_CONTRAST);

                        }
                }
                finally{

                }

        }

        private Grid<UserEvent> buildTable(List<UserEvent> events){
                Grid<UserEvent> table = new Grid<>();
                table.setDataProvider(new ListDataProvider<>(events));

                // To get a bold Header Row
                Column<?> cUserName = table.addColumn(UserEvent::getUserName).setKey("userName").setHeader(new Span(EventFilterResultHeader.User.getTitle()) {{
        	        getStyle().set("font-weight", "bold");
        	    }});
                Column<?> cAction = table.addColumn(UserEvent::getAction).setKey("action").setHeader(new Span(EventFilterResultHeader.Action.getTitle()) {{
        	        getStyle().set("font-weight", "bold");
        	    }});
                Column<?> cActionCategory = table.addColumn(UserEvent::getActionCategory).setKey("actionCategory").setHeader(new Span(EventFilterResultHeader.ActionGroup.getTitle()) {{
        	        getStyle().set("font-weight", "bold");
        	    }});
                Column<?> cObjectType = table.addColumn(UserEvent::getObjectType).setKey("objectType").setHeader(new Span(EventFilterResultHeader.ObjectType.getTitle()) {{
        	        getStyle().set("font-weight", "bold");
        	    }});
                Column<?> cObjectName = table.addColumn(UserEvent::getObjectName).setKey("objectName").setHeader(new Span(EventFilterResultHeader.ObjectName.getTitle()) {{
        	        getStyle().set("font-weight", "bold");
        	    }});
                Column<?> cDetails = table.addColumn(UserEvent::getDetails).setKey("details").setHeader(new Span(EventFilterResultHeader.Details.getTitle()) {{
        	        getStyle().set("font-weight", "bold");
        	    }});
                Column<?> cModuleEnum = table.addColumn(UserEvent::getModuleEnum).setKey("moduleEnum").setHeader(new Span(EventFilterResultHeader.Module.getTitle()) {{
        	        getStyle().set("font-weight", "bold");
        	    }});
                Column<?> cVersionName = table.addColumn(UserEvent::getVersionName).setKey("versionName").setHeader(new Span(EventFilterResultHeader.Version.getTitle()) {{
        	        getStyle().set("font-weight", "bold");
        	    }});
                Column<?> cProjectName = table.addColumn(UserEvent::getProjetName).setKey("projetName").setHeader(new Span(EventFilterResultHeader.Project.getTitle()) {{
        	        getStyle().set("font-weight", "bold");
        	    }});
                Column<?> cRegionName = table.addColumn(UserEvent::getRegionName).setKey("regionName").setHeader(new Span(EventFilterResultHeader.Region.getTitle()) {{
        	        getStyle().set("font-weight", "bold");
        	    }});
                Column<?> cZoneName = table.addColumn(UserEvent::getZoneName).setKey("zoneName").setHeader(new Span(EventFilterResultHeader.Zone.getTitle()) {{
        	        getStyle().set("font-weight", "bold");
        	    }});
                Column<?> cEventDate = table.addColumn(UserEvent::getEventdate).setKey("eventdate").setHeader(new Span(EventFilterResultHeader.EventDate.getTitle()) {{
        	        getStyle().set("font-weight", "bold");
        	    }});

				headers = new String[] { EventFilterResultHeader.User.getTitle(), EventFilterResultHeader.Action.getTitle(), EventFilterResultHeader.ActionGroup.getTitle(),
				        EventFilterResultHeader.ObjectType.getTitle(), EventFilterResultHeader.ObjectName.getTitle(), EventFilterResultHeader.Details.getTitle(),
				        EventFilterResultHeader.Module.getTitle(), EventFilterResultHeader.Version.getTitle(), EventFilterResultHeader.Project.getTitle(), EventFilterResultHeader.Region.getTitle(),
				        EventFilterResultHeader.Zone.getTitle(), EventFilterResultHeader.EventDate.getTitle() };
				
                HeaderRow filterRow = table.appendHeaderRow();
                buildFilterColumn(table, cUserName, filterRow, UserEvent::getUserName);
                buildFilterColumn(table, cAction, filterRow, UserEvent::getAction);
                buildFilterColumn(table, cActionCategory, filterRow, UserEvent::getActionCategory);
                buildFilterColumn(table, cObjectType, filterRow, UserEvent::getObjectType);
                buildFilterColumn(table, cObjectName, filterRow, UserEvent::getObjectName);
                buildFilterColumn(table, cDetails, filterRow, UserEvent::getDetails);
                buildFilterColumn(table, cModuleEnum, filterRow, UserEvent::getModuleEnum);
                buildFilterColumn(table, cVersionName, filterRow, UserEvent::getVersionName);
                buildFilterColumn(table, cProjectName, filterRow, UserEvent::getProjetName);
                buildFilterColumn(table, cRegionName, filterRow, UserEvent::getRegionName);
                buildFilterColumn(table, cZoneName, filterRow, UserEvent::getZoneName);
                buildFilterColumn(table, cEventDate, filterRow, UserEvent::getEventdate);
                

                table.getColumns().forEach(column -> column.setResizable(true).setWidth("200px"));

//              table.setSelectionMode(Grid.SelectionMode.SINGLE);
//              table.setSizeFull();
                table.setHeightFull();
                table.setWidth("100%");

                return table;


        }

        private void resetResultLayout(){
        tableLayout.removeAll();
                HorizontalLayout horizontalLayout = (HorizontalLayout)resultPanelLayout.getComponentAt(1);
                horizontalLayout.replace(horizontalLayout.getComponentAt(0), new Label(""));
                resultPanelLayout.setVisible(false);
        }

        private void resetSearchCriteria(){
        Iterator<Component> itr = form.iterator();
        while (itr.hasNext())
        {
            Component tmp = itr.next();
            if (tmp instanceof AbstractField)
                ((AbstractField<?, ?>) tmp).setValue(null);
        }
        resetResultLayout();
        }

        private <T> ComboBox<T> buildFilterCombobox(String label){
                ComboBox<T> combo =  new ComboBox<>(label);
                combo.setAllowCustomValue(false);
                combo.getStyle().set("width", "auto");
                return combo;
        }

        private <T> ComboBox<T> buildFilterCombobox(String label, String width){
                ComboBox<T> combo = buildFilterCombobox(label);
                combo.setWidth(width);
                return combo;
        }


        private static Object getFieldValue(List<Component> form, EventFilterOptions option) {
                for(Component c : form){
                        Object data = ComponentUtil.getData(c, FORM_DATA_KEY);
                        assert data != null;
                        assert c instanceof AbstractField;

                        if(data.equals(option))
                                return ((AbstractField<?, ?>)c).getValue();
                }
                return null;
        }



    private static UserEventFilter buildFilter(List<Component> form)
    {
        UserEventFilter eventF = new UserEventFilter();
        for (EventFilterOptions option : EventFilterOptions.values())
        {
            if (getFieldValue(form, option) != null) switch (option)
            {
                case Action:
                    eventF.setActionFilter(((ActionEnum) getFieldValue(form, option)).id());
                    break;
                case ActionGroup:
                    eventF.setActionCategoryFilter(((ActionGroup) getFieldValue(form, option)).getGroupActionName());
                    break;
                case FromDate:
                    eventF.setDateFromFilter(asDate((LocalDate) getFieldValue(form, option)));
                    break;
                case Module:
                    eventF.setModuleFilter((String) getFieldValue(form, option));
                    break;
                case Project:
                    eventF.setProjetNameFilter((String) getFieldValue(form, option));
                    break;
                case Region:
                    eventF.setRegionNameFilter((String) getFieldValue(form, option));
                    break;
                case ToDate:
                    eventF.setDateToFilter(asDate((LocalDate) getFieldValue(form, option)));
                    break;
                case User:
                    eventF.setUserNameFilter(((User) getFieldValue(form, option)).getUsername());
                    break;
                case Version:
                    eventF.setVersionNameFilter((String) getFieldValue(form, option));
                    break;
                case Zone:
                        eventF.setZoneNameFilter((String) getFieldValue(form, option));
                default:
                    break;
            }
        }
        return eventF;
    }

    public static Date asDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
     }

    public enum EventFilterOptions
    {
        User, Action, ActionGroup, Module, Project, Version, Region, FromDate, ToDate, Zone;
        public String getI18Key()
        {
            switch (this)
            {
                case Action:
                    return "nep.user.admin.event.action"; //$NON-NLS-1$
                case ActionGroup:
                    return "nep.user.admin.event.action.group"; //$NON-NLS-1$
                case FromDate:
                    return "nep.user.admin.event.from.date"; //$NON-NLS-1$
                case Module:
                    return "nep.user.admin.event.module"; //$NON-NLS-1$
                case Project:
                    return "nep.user.admin.event.project"; //$NON-NLS-1$
                case Region:
                    return "nep.user.admin.event.region"; //$NON-NLS-1$
                case ToDate:
                    return "nep.user.admin.event.to.date"; //$NON-NLS-1$
                case User:
                    return "nep.user.admin.event.user"; //$NON-NLS-1$
                case Version:
                    return "nep.user.admin.event.version"; //$NON-NLS-1$
                case Zone:
                        return "nep.user.admin.event.zone"; //$NON-NLS-1$
//                case Server:
//                    return "nep.user.admin.event.server"; //$NON-NLS-1$
                default:
                    return ""; //$NON-NLS-1$
            }
        }
    }

    public enum EventFilterResultHeader
    {
        User, Action, ActionGroup, ObjectType, ObjectName,Module, Version, Project, Region, Zone, EventDate, Details;
        public String getTitle()
        {
            switch (this)
            {
                case Action:
                    return HasI18nMessages.translate("nep.user.admin.event.header.action"); //$NON-NLS-1$
                case ActionGroup:
                    return HasI18nMessages.translate("nep.user.admin.event.header.action.category"); //$NON-NLS-1$
                case Details:
                    return HasI18nMessages.translate("nep.user.admin.event.header.details"); //$NON-NLS-1$
                case EventDate:
                    return HasI18nMessages.translate("nep.user.admin.event.header.date"); //$NON-NLS-1$
                case Module:
                    return HasI18nMessages.translate("nep.user.admin.event.header.module"); //$NON-NLS-1$
                case ObjectName:
                    return HasI18nMessages.translate("nep.user.admin.event.header.object.name"); //$NON-NLS-1$
                case ObjectType:
                    return HasI18nMessages.translate("nep.user.admin.event.header.object.type"); //$NON-NLS-1$
                case Project:
                    return HasI18nMessages.translate("nep.user.admin.event.header.project"); //$NON-NLS-1$
                case Region:
                    return HasI18nMessages.translate("nep.user.admin.event.header.region"); //$NON-NLS-1$
                case User:
                    return HasI18nMessages.translate("nep.user.admin.event.header.user"); //$NON-NLS-1$
                case Version:
                    return HasI18nMessages.translate("nep.user.admin.event.header.version"); //$NON-NLS-1$
                case Zone:
                        return HasI18nMessages.translate("nep.user.admin.event.header.zone"); //$NON-NLS-1$
                default:
                    break;

            }
            return ""; //$NON-NLS-1$
        }
    }

}