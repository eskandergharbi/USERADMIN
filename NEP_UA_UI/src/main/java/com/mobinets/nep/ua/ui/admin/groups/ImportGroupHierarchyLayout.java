package com.mobinets.nep.ua.ui.admin.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.ui.DefaultCsvPreviewer;
import com.mobinets.nep.ua.ui.MainApplication.UARightBottomChanged;
import com.mobinets.nep.ua.ui.event.NEPEventID;
import com.mobinets.nep.ua.ui.event.NEPEventParameter;
import com.mobinets.nep.ua.ui.event.ToolBarEvent;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.GroupRelationship;
import com.mobinets.toolbox.ua.RelationshipTypeEnum;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.data.provider.DataProvider;

import elemental.json.Json;

public class ImportGroupHierarchyLayout extends DefaultCsvPreviewer implements HasI18nMessages{
	
	private static final long serialVersionUID = -3400119871764256575L;
	
	private static final Logger log = Logger.getLogger(ImportGroupHierarchyLayout.class);
	
	private final String newLine = System.lineSeparator();
	private final List<String> allowedMimeTypesNames = Arrays.asList(instanceTranslate("nepw.config.import.allowedmimetypesnames").split(";"));
	private VerticalLayout mainLayout;
	private VerticalLayout restLayout;
	private Upload csvUpload;
	
	private Map<String, Group> availableGroups;
	private VerticalLayout errorLogs;
	
	private ComboBox<String> fromCol;
	private ComboBox<String> toCol;
	private ComboBox<String> relationType;
	private List<String> attributes;
	
	public ImportGroupHierarchyLayout() {
		super();
		generateGroupMap();
		fromCol = new ComboBox<>(instanceTranslate("nep.user.admin.panel.import.group.hierarchy.from.group"));
		toCol = new ComboBox<>(instanceTranslate("nep.user.admin.panel.import.group.hierarchy.to.group"));
		relationType = new ComboBox<>(instanceTranslate("nep.user.admin.panel.import.group.hierarchy.relationship.type"));
		attributes = new ArrayList<>();
		attributes.add(fromCol.getLabel());
		attributes.add(toCol.getLabel());
		attributes.add(relationType.getLabel());
		errorLogs = new VerticalLayout();
		init();
	}
	
	private void generateGroupMap() {
		availableGroups = new HashMap<String, Group>();
		List<Group> availableGroupsList = HasMainApplication.getCurrent().getUserAdminManager().getAllGroups();
		if(availableGroupsList != null && availableGroupsList.size() > 0)
			for (Group group : availableGroupsList)
				availableGroups.put(group.getGroupName(), group);
	}
	
	private void init() {
		
		mainLayout = new VerticalLayout();
		restLayout = new VerticalLayout();
		
		MemoryBuffer memoryBuffer = new MemoryBuffer();
		csvUpload = initUploadComponent(memoryBuffer, new Button("Upload csv file"));
		csvUpload.setDropLabel(new Label("Drop a csv file"));
		
		csvUpload.setAcceptedFileTypes(instanceTranslate("nepw.config.import.allowedmimetypes").split(";"));
		csvUpload.addFileRejectedListener(listener -> {
			StringBuffer alledAsString = new StringBuffer();
			for (String mimeType : allowedMimeTypesNames)
				alledAsString.append(mimeType + " - " + System.lineSeparator());
			String description = "The specified file type is not allowed!" + newLine + "Allowed File Types are: " + alledAsString.toString();
			HasMainApplication.getCurrent().getNotificationManager().showErrorNotification("File Import", description);
		});
		
		csvUpload.addFinishedListener(e -> {
			restLayout = finishedListener(instanceTranslate("menu.import.csvfile.name") + "  " + e.getFileName(), memoryBuffer);
			restLayout.add(initPropreties(), buildFooterPanel());
		});
		
		mainLayout.add(csvUpload, restLayout);
		add(mainLayout);
	}
	
	private HorizontalLayout initPropreties() {
		
		HorizontalLayout propLayout = new HorizontalLayout();
		propLayout.setAlignItems(Alignment.CENTER);
		
		String[] comboOptions = getHeaders();
		
		fromCol.setRequired(true);
		toCol.setRequired(true);
		relationType.setRequired(true);

		fromCol.setItems(comboOptions);
		toCol.setItems(comboOptions);
		relationType.setItems(comboOptions);
		
		propLayout.removeAll();
		propLayout.add(fromCol, toCol, relationType);
		return propLayout;
	}
	
	private List<Integer> mapAttributesToColumns(List<String> selectedValues, String[] headers) {
		
		List<Integer> indexes = new ArrayList<>();
		for (String selected : selectedValues)
		{
			int prime = 0;
			for (int i = 0; i < headers.length; i++)
			{
				if(headers[i].trim().toLowerCase().equalsIgnoreCase(selected.trim().toLowerCase()))
				{
					indexes.add(i);
					prime++;
				}
			}
			if(prime == 0)
				indexes.add(null);
		}
		return indexes;
	}
	
	private void generate() {
		
		if(getCombosValues() == null)
		{
			HasMainApplication.getCurrent().getNotificationManager().showWarningNotification("Message", instanceTranslate("nep.user.admin.panel.import.group.hierarchy.required.column"));
			return;
		}
		
		ConfirmDialog confirmation = new ConfirmDialog();
		confirmation.setCancelable(true);
		confirmation.setHeader("Confirmation");
		confirmation.setText(new Div(new Text(instanceTranslate("nep.user.admin.panel.import.group.hierarchy.confirmation") + "   "), VaadinIcon.QUESTION_CIRCLE_O.create()));
		confirmation.addConfirmListener(listener -> {
			try
			{
				String changedBy = SecurityUtils.getUsername();
				HasMainApplication.getCurrent().getUserAdminManager().deleteAllGroupRelationships(changedBy);
			}
			catch(UserAdminException e2)
			{
				log.error(e2);
			}
			
			List<String[]> allEntries = getGridEntries();
			List<String> selectedValues = getCombosValues();
			String[] headers = getHeaders();
			List<Integer> indexes = mapAttributesToColumns(selectedValues, headers);
			
			for (int i = 0; i < allEntries.size(); i++)
			{
				if(i == 0 && getHeaderIsFirstRow().getValue() == true)
					continue;
				String[] row = allEntries.get(i);
				String fromGroupName = row[indexes.get(0)];
				String toGroupName = row[indexes.get(1)];
				String relationshipType = row[indexes.get(2)];
				
				Group fromGroup = availableGroups.get(fromGroupName);
				if(fromGroup == null)
					errorLogs.add(new Div(new Text(newLine + " Invalid From Group at line (" + i + ") --> " + fromGroupName)));
				
				Group toGroup = availableGroups.get(toGroupName);
				if(toGroup == null)
					errorLogs.add(new Div(new Text(newLine + " Invalid To Group at line (" + i + ") --> " + toGroupName)));
				
				RelationshipTypeEnum relTyp = null;
				try
				{
					relTyp = RelationshipTypeEnum.valueOf(relationshipType);
				}
				catch(Exception e1)
				{
					errorLogs.add(new Div(new Text(newLine + " Invalid Relationship Type at line (" + i + ") --> " + relationshipType)));
				}
				
				if(fromGroup != null && toGroup != null && relTyp != null)
				{
					GroupRelationship groupRelationship = new GroupRelationship(fromGroup, toGroup, relTyp);
					try
					{
						String changedBy = SecurityUtils.getUsername();
						HasMainApplication.getCurrent().getUserAdminManager().createGroupRelationship(groupRelationship, changedBy);
					}
					catch(UserAdminException e)
					{
						log.error(e.getMessage(), e);
					}
				}
			}
			if(errorLogs.getComponentCount() > 0)
			{
				ConfirmDialog error = new ConfirmDialog();
				error.setSizeFull();
				error.setWidth("500px");
				error.add(new H4(instanceTranslate("nep.user.admin.panel.import.group.hierarchy.invalid.data")), errorLogs);
				error.setCancelable(false);
				error.setConfirmText("Close");
				error.open();
				HasMainApplication.getCurrent().getNotificationManager().showInformationNotification("Imported Successfully, with Errors", "");
			}
			else
				HasMainApplication.getCurrent().getNotificationManager().showInformationNotification("Imported Successfully.", "");
			HasMainApplication.getCurrent().fireEvent(UARightBottomChanged.class,
			        new NEPEventObject(NEPEventID.USER_ADMIN_RIGHT_BOTTOM_CHANGED.name(), NEPEventParameter.ToolBarEventType.name(), ToolBarEvent.Group));
			HasMainApplication.getCurrent().fireEvent(UARightBottomChanged.class,
			        new NEPEventObject(NEPEventID.USER_ADMIN_RIGHT_BOTTOM_CHANGED.name(), NEPEventParameter.ToolBarEventType.name(), ToolBarEvent.User));
		});
		confirmation.open();
	}
	
	private HorizontalLayout buildFooterPanel() {
		
		HorizontalLayout hLayout = new HorizontalLayout();
		hLayout.setSpacing(true);
		
		Button gButton = new Button(instanceTranslate("menu.import.import.tonep"));
		gButton.setIcon(new Image("img/import.png", "import"));
		gButton.addClickListener(listener -> {
			generate();
		});
		hLayout.add(gButton);
		hLayout.setAlignItems(Alignment.CENTER);
		
		Button cButton = new Button(instanceTranslate("menu.import.clear"));
		cButton.setIcon(new Image("img/clear.png", "clear"));
		cButton.addClickListener(listener -> {
			getPreviewGrid().removeAllColumns();
			getPreviewGrid().getDataProvider().refreshAll();
			getHeadSection().setVisible(false);
			refreshCombos();
			getPreviewGrid().setVisible(false);
			csvUpload.getElement().setPropertyJson("files", Json.createArray());
			csvUpload.setDropAllowed(true);
			restLayout.removeAll();
			restLayout.add(csvUpload);
		});
		hLayout.add(cButton);
		hLayout.setVerticalComponentAlignment(Alignment.END, cButton);
		
		Button autoButton = new Button(instanceTranslate("menu.import.auto.detect"));
		autoButton.setIcon(new Image("img/auto_detect.png", "auto detect"));
		autoButton.addClickListener(listener -> {
			String[] head = getHeaders();
			List<Integer> indexes = mapAttributesToColumns(attributes, head);
			autoMapAttrToCol(indexes);
		});
		hLayout.add(autoButton);
		hLayout.setVerticalComponentAlignment(Alignment.END, autoButton);
		
		add(hLayout);
		return hLayout;
	}
	
	public void autoMapAttrToCol(List<Integer> indexes) {
		if(getHeaderIsFirstRow().getValue() == true)
		{
			for (int i = 0; i < indexes.size(); i++)
			{
				if(indexes.get(i) != null)
				{
					switch (i)
					{
						case 0:
							fromCol.setValue(fromCol.getLabel());
							fromCol.getDataProvider().refreshAll();
							break;
						
						case 1:
							toCol.setValue(toCol.getLabel());
							toCol.getDataProvider().refreshAll();
							break;
						
						case 2:
							relationType.setValue(relationType.getLabel());
							relationType.getDataProvider().refreshAll();
							break;
					}
				}
			}
		}
		else if(getHeaderIsFirstRow().getValue() == false)
		{
			String[] head = getHeaders(); 					// represents : A - B - C - D - E       etc....
			String[] subHead = getGridEntries().get(0); 	// represents : From Col - name - email etc....
			Map<String, String> data = new HashMap<String, String>();
			for (int i = 0; i < subHead.length; i++)
			{
				data.put(subHead[i], head[i]);
			}
			List<Integer> indexes2 = mapAttributesToColumns(attributes, subHead);
			fromCol.setValue((indexes2.get(0) != null) ? data.get(subHead[indexes2.get(0)]) : "");
			fromCol.getDataProvider().refreshAll();
			toCol.setValue((indexes2.get(1) != null) ? data.get(subHead[indexes2.get(1)]) : "");
			toCol.getDataProvider().refreshAll();
			relationType.setValue((indexes2.get(2) != null) ? data.get(subHead[indexes2.get(2)]) : "");
			relationType.getDataProvider().refreshAll();
		}
	}
	
	private void refreshCombos() {
		fromCol.clear();
		toCol.clear();
		relationType.clear();
		
		fromCol.setDataProvider(DataProvider.ofCollection(Arrays.asList(getHeaders())));
		fromCol.getDataProvider().refreshAll();
		
		toCol.setDataProvider(DataProvider.ofCollection(Arrays.asList(getHeaders())));
		toCol.getDataProvider().refreshAll();
		
		relationType.setDataProvider(DataProvider.ofCollection(Arrays.asList(getHeaders())));
		relationType.getDataProvider().refreshAll();
	}
	
	private List<String> getCombosValues() {
		
		List<String> values = new ArrayList<>();
		if(fromCol.getValue() == null || toCol.getValue() == null || relationType.getValue() == null)
			return null;
		values.add(fromCol.getValue());
		values.add(toCol.getValue());
		values.add(relationType.getValue());
		return values;
	}
	
	@Override
	protected VerticalLayout finishedListener(String fileName, MemoryBuffer memoryBuffer) {
		VerticalLayout fullLayout = super.finishedListener(fileName, memoryBuffer);
		
		getHeaderIsFirstRow().addValueChangeListener(check -> {
			refreshCombos();
		});
		
		getSeparatorcombo().addValueChangeListener(listener -> {
			refreshCombos();
		});
		
		return fullLayout;
	}
}