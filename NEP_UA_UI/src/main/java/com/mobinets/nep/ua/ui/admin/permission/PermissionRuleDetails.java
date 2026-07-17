package com.mobinets.nep.ua.ui.admin.permission;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.actions.UAActionEnumConst;
import com.mobinets.nep.ua.backend.UserAdminManager;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.toolbox.ua.Action;
import com.mobinets.toolbox.ua.ModuleAccessEnum;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.Performed;
import com.mobinets.toolbox.ua.Performer;
import com.mobinets.toolbox.ua.PermissionItem;
import com.mobinets.toolbox.ua.PermissionItemType;
import com.mobinets.toolbox.ua.PermissionRule;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserTypeEnum;
import com.vaadin.flow.component.AbstractField.ComponentValueChangeEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.Grid.SelectionMode;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.treegrid.TreeGrid;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.provider.hierarchy.TreeData;
import com.vaadin.flow.data.provider.hierarchy.TreeDataProvider;

/**
 *
 * @author nsalman
 *
 */
@SuppressWarnings("serial")
public class PermissionRuleDetails extends Composite<Component> implements HasMainApplication, HasI18nMessages {

	private static final Logger log = LoggerFactory.getLogger(PermissionRuleDetails.class);

	private static final String DATA_KEY_CHECKBOX = "DATA_KEY_CHECKBOX";

	private static final String PROPERTY_NAME = "name";
	private final String GROUPED = instanceTranslate("nep.user.admin.permission.grouped");
//      private final String SINGLE_ACTION = instanceTranslate("nep.user.admin.permission.single.action");
	private final PermissionItemType permissionItemType; // this should be one of PermissionItemType value or null
															// (module selected)
	private Performer performer;
	private UserAdminManager userAdminMgr = getUserAdminManager();
	private Set<String> initialActionStatuses;
	private List<Performed> rulesFromGroup;
	private List<Performed> rulesFromDeducedGroup;
	private HorizontalLayout filterLayout;
	private ComboBox<ModuleEnum> moduleCombo;
	private Checkbox isAdmin;
	private Grid<PermissionItem> permissionOnFilterTable;
	private HorizontalLayout permissionLayout;
	private TreeGrid<PerformedItem> permissionsTree;

	private Collection<PermissionItem> permissionItems;

	private Map<String, List<Performed>> permissionOnOccurrances;

	private boolean adminCheck;

	private final VerticalLayout rootLayout = new VerticalLayout();
	private List<PerformedItem> lst = new ArrayList<>();

	public PermissionRuleDetails(Performer performer, PermissionItemType supportedIn,
			Collection<PermissionItem> permissionItems) {
		this.permissionItemType = supportedIn;
		this.performer = performer;
		this.permissionItems = permissionItems;
		init();
	}

	@Override
	protected Component initContent() {
		return rootLayout;
	}

	private void init() {

//              rootLayout.withContent(new Label(this.getClass().getSimpleName()+ " content of "+permissionItemType));
//              rootLayout.add(new Label(this.getClass().getSimpleName()+ " content of "+permissionItemType));
//
//
//              rootLayout.setSpacing(true);
//              rootLayout.setMargin(true);
//              rootLayout.setHeight("95%");
//              rootLayout.setExpandRatio(filterLayout, 0.2f);
//              rootLayout.setExpandRatio(permissionLayout, 0.8f);
		Component filterHeader = initFilterOptions();

		Component filterTable = buildFilterTablePermissionOn(permissionItemType);
		Component permTree = buildPermissionTree();

		permissionLayout = new HorizontalLayout();
		permissionLayout.add(filterTable);
		permissionLayout.add(permTree);
		permissionLayout.setFlexGrow(0.5, filterTable);
		permissionLayout.setFlexGrow(0.5, permTree);
		permissionLayout.setSizeFull();
		permissionLayout.setSpacing(true);

		rootLayout.add(filterHeader);
		rootLayout.add(permissionLayout);
		rootLayout.setSpacing(true);
		rootLayout.setMargin(true);
		rootLayout.setHeight("95%");
		rootLayout.setFlexGrow(0.2f, filterHeader);
		rootLayout.setFlexGrow(0.8f, permissionLayout);
		rootLayout.setSpacing(false);
		rootLayout.setPadding(false);
//              rootLayout.setFlexGrow(0, filterHeader);
		rootLayout.setSizeFull();

	}

	private List<ModuleEnum> getModuleComboItems() {
		List<ModuleEnum> items = new ArrayList<>(Arrays.asList(ModuleEnum.values()));
		if (permissionItemType == null) { // only for module tab
			try {
				String username = SecurityUtils.getUsername();
				User user = userAdminMgr.getUserByName(username);
				if (user != null && user.getUserType() != UserTypeEnum.GLOBAL_ADMIN)
					items.remove(ModuleEnum.UA);
			} catch (Exception e) {

			}
		}
		return items;
	}

	private Component buildFilterTablePermissionOn(PermissionItemType itemType) {

		permissionOnFilterTable = new Grid<>();
		permissionOnFilterTable.setSelectionMode(SelectionMode.MULTI);

		// To get a bold Header Row
		permissionOnFilterTable.addColumn(PermissionItem::getName).setHeader(new Span(PROPERTY_NAME) {
			{
				getStyle().set("font-weight", "bold");
			}
		});

		permissionOnFilterTable.setSizeFull();
		permissionOnFilterTable.setDataProvider(buildContainer(itemType));
		permissionOnFilterTable.setVisible(false);

//              table.setFilterBarVisible(true);
//              table.addValueChangeListener(this);

		return permissionOnFilterTable;
	}

	private ListDataProvider<PermissionItem> buildContainer(PermissionItemType permissionItemType) {
		if (permissionItemType == null || permissionItems == null)
			return new ListDataProvider<>(Collections.emptyList());

		return new ListDataProvider<>(permissionItems);
	}

	private Component initFilterOptions() {
		filterLayout = new HorizontalLayout();
		moduleCombo = new ComboBox<>(instanceTranslate("nep.user.admin.permission.module"), getModuleComboItems());
		moduleCombo.setAllowCustomValue(false);
//              moduleCombo.setNullSelectionAllowed(false);
		moduleCombo.setValue(ModuleEnum.values()[0]);
		moduleCombo.addValueChangeListener(this::addValueChangeListener);
//              moduleCombo.setImmediate(true);
		filterLayout.add(moduleCombo);

		if (permissionItemType == null) { // only for module tab
			isAdmin = createAdminCombo();
//			isAdmin.getStyle().set("margin", "auto");
			filterLayout.add(isAdmin);

			// to align the combo box and the check box
			filterLayout.setDefaultVerticalComponentAlignment(Alignment.END);
		}

		filterLayout.setMargin(true);
//		filterLayout.setWidthFull();
//              filterLayout.setComponentAlignment(filterOptions, Alignment.TOP_LEFT);
//              filterLayout.setJustifyContentMode(JustifyContentMode.START);
//		filterLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		return filterLayout;
	}

	private Checkbox createAdminCombo() {
		boolean isAdmin = getAdminRole((ModuleEnum) moduleCombo.getValue());
		adminCheck = isAdmin;
		Checkbox combo = new Checkbox(instanceTranslate("nep.user.admin.permission.is.admin"), isAdmin);
//              combo.setImmediate(true);
		combo.addValueChangeListener(event -> {
			String changedBy = SecurityUtils.getUsername();
			if ((Boolean) event.getValue())
				userAdminMgr.addAdminAccessRole(performer, (ModuleEnum) moduleCombo.getValue(), changedBy);
			else
				userAdminMgr.deleteAdminAccessRole(performer, (ModuleEnum) moduleCombo.getValue(), changedBy);
			// invalidate user session
			getAuthenticationHandler().clearCachedAuthentication(performer);

			adminCheck = event.getValue();
			Boolean hasAdminRole = getAdminRole((ModuleEnum) moduleCombo.getValue());
			boolean hasDetailedActionsPermission = SecurityUtils
					.isAllowedToDo(UAActionEnumConst.UA_CHECK_DETAILED_PERMISSIONS());
			List<Performed> actionsList = getSupporedToDo();
			setTreeDataProvider(hasAdminRole, actionsList, hasDetailedActionsPermission, event.getValue());

			refreshPermissionsTree();

		});
		if (performer.isUser() && isAdmin)
			combo.setEnabled(!checkAdminFromGroup());
		if (performer.isGroup() && isAdmin)
			combo.setEnabled(!checkAdminFromDeducedGroup());

		return combo;
	}

	private Component buildPermissionTree() {
		initialActionStatuses = new HashSet<String>();
		permissionOnOccurrances = new HashMap<String, List<Performed>>();
		rulesFromGroup = new ArrayList<Performed>();
		rulesFromDeducedGroup = new ArrayList<Performed>();
		permissionsTree = new TreeGrid<>();

		permissionsTree.addComponentColumn(this::getItemCheckbox).setFlexGrow(0).setWidth("50px");

		// to get an auto width
		permissionsTree.addHierarchyColumn(PerformedItem::getLabel)
				.setHeader(instanceTranslate("nep.user.admin.permission.action.name")).setAutoWidth(true);

		permissionsTree.setDataProvider(new TreeDataProvider<>(new TreeData<>()));

		refreshPermissionsTree();

		permissionsTree.setSizeFull();
		return permissionsTree;
	}

	private Component getItemCheckbox(PerformedItem arg) {
		TreeData<PerformedItem> td = permissionsTree.getTreeData();
		PerformedItem result = null;
		if (arg.getItem().isAction()) {
			result = td.getChildren(td.getParent(arg)).stream().filter(i -> i.getId().equals(arg.getId())).findFirst()
					.orElseGet(null);
		} else if (arg.getItem().isActionCategory()) {
			result = td.getRootItems().stream().filter(i -> i.getId().equals(arg.getId())).findFirst().orElseGet(null);
		}
		if (result == null)
			return new Label("PB");
		return result.getCheckbox();
	}

	// Value Change Listener for Module
	private void addValueChangeListener(ComponentValueChangeEvent<ComboBox<ModuleEnum>, ModuleEnum> evt) {
		if (evt.getSource().equals(moduleCombo)) { // changes on module
			if (permissionItemType == null) {
				filterLayout.remove(isAdmin);
				isAdmin = createAdminCombo();
				filterLayout.addComponentAtIndex(1, isAdmin);

				// to align the combo box and the check box
				filterLayout.setDefaultVerticalComponentAlignment(Alignment.END);
			}
			refreshPermissionsTree();
		}

	}

	private Boolean getAdminRole(ModuleEnum value) {
		ModuleAccessEnum res = null;
		try {
			res = userAdminMgr.getAccessRole(performer, value);
		} catch (UserAdminException e) {
			e.printStackTrace();
		}
		return (res != null ? ModuleAccessEnum.ADMIN.equals(res) : false);
	}

	private boolean checkAdminFromDeducedGroup() {
		return userAdminMgr.getRuleAdminComingFromDeducedGroup(performer.toGroup(),
				(ModuleEnum) moduleCombo.getValue());
	}

	private boolean checkAdminFromGroup() {
		return userAdminMgr.getRuleAdminComingFromGroup(performer.toUser(), (ModuleEnum) moduleCombo.getValue());
	}

	public void refreshPermissionsTree() {
		if (permissionsTree == null)
			return;

		refreshInitialActionStatues();
		Boolean hasAdminRole = getAdminRole((ModuleEnum) moduleCombo.getValue());
		boolean hasDetailedActionsPermission = SecurityUtils
				.isAllowedToDo(UAActionEnumConst.UA_CHECK_DETAILED_PERMISSIONS());
		List<Performed> actionsList = getSupporedToDo();

		Comparator<Performed> comparator = new Comparator<Performed>() {
			@Override
			public int compare(Performed o1, Performed o2) {
				if (o1.isActionCategory() && o2.isActionCategory())
					return o1.toActionCategory().getGroupActionName()
							.compareTo(o2.toActionCategory().getGroupActionName());
				if (o1.isAction() && o2.isAction())
					return o1.toAction().toString().compareTo(o2.toAction().toString());
				return 0;

			}
		};

		actionsList.sort(comparator);
//              permissionsTree.setDataProvider(buildTreeDataProvider(hasAdminRole,
//                              buildactionMap(actionsList, hasDetailedActionsPermission), hasDetailedActionsPermission));

		setTreeDataProvider(hasAdminRole, actionsList, hasDetailedActionsPermission, false);

	}

	private Map<Performed, Set<Performed>> buildactionMap(List<Performed> actionsList,
			boolean hasDetailedActionsPermission) {
		Map<Performed, Set<Performed>> results = new LinkedHashMap<>();
		Map<String, Performed> rootById = new HashMap<>();
		for (Performed action1 : actionsList) {
			if (action1.isActionCategory()) {
				results.put(action1, new LinkedHashSet<>());
				rootById.put(action1.id(), action1);
			}
		}
		if (hasDetailedActionsPermission)
			for (Performed action1 : actionsList) {
				if (action1.isAction()) {
					Optional.ofNullable(rootById.get(action1.toAction().getActionGroupId())).ifPresent(root -> {
						results.get(root).add(action1);
					});
				}
			}
		return results;
	}

	private void setTreeDataProvider(boolean hasAdminRole, List<Performed> itemsList,
			boolean hasDetailedActionsPermission, boolean isAdmin) {
//              TreeData<PerformedItem> treeData = new TreeData<>();
		Map<Performed, Set<Performed>> actionsMap = buildactionMap(itemsList, hasDetailedActionsPermission);
		TreeDataProvider<PerformedItem> tdp = (TreeDataProvider<PerformedItem>) permissionsTree.getDataProvider();
		TreeData<PerformedItem> treeData = tdp.getTreeData();
		treeData.clear();

		actionsMap.keySet().forEach(action1 -> {
			PerformedItem item = new PerformedItem(action1);
			Checkbox groupCheck = item.getCheckbox();
//			if (!lst.contains(item)) {
//				lst.add(item);
//				onRootItemCheckBoxEvent(treeData, item);
//			}
			if (!permissionOnOccurrances.isEmpty()) {
				int counter = 0;
				for (String key : permissionOnOccurrances.keySet()) {
					List<Performed> list = permissionOnOccurrances.get(key);
					if (list.contains(action1)) {
						counter++;
					}
				}
				if (counter == 0) {
					groupCheck.setValue(false);
				} else if (counter == permissionOnOccurrances.size()) {
					groupCheck.setValue(true);
				} else {
					groupCheck.setIndeterminate(true);
				}
			}

//			for (Map.Entry<Performed, Set<Performed>> entry : actionsMap.entrySet()) {
//			    Performed key = entry.getKey();
//			    Set<Performed> values = entry.getValue();
//
//			    for (Performed value : values)
//			        System.out.println("   Value: " + value);
//			}

//                      groupCheck.setData(action1.toActionCategory());
//                      groupCheck.addValueChangeListener(addValueChangeActionCategoryListener(groupCheck));
			if (hasAdminRole) {
				groupCheck.setEnabled(false);
				groupCheck.setValue(true);
			}
			if (performer.isUser() && rulesFromGroup.contains(action1.toActionCategory()))
				groupCheck.setEnabled(false);

			if (performer.isGroup() && rulesFromDeducedGroup.contains(action1.toActionCategory()))
				groupCheck.setEnabled(false);

			treeData.addRootItems(item);
		});

		actionsMap.values().forEach((actionsList) -> {
			actionsList.forEach(action1 -> {
				treeData.getRootItems().stream()
						.filter(item -> item.getId().equals(action1.toAction().getActionGroupId())).findFirst()
						.ifPresent(parent -> {
							PerformedItem item = new PerformedItem(action1);
							Action action = action1.toAction();
							Checkbox check = item.getCheckbox();
//                                      check.setData(action);
							if (!permissionOnOccurrances.isEmpty()) {
								int counter = 0;
								for (String key : permissionOnOccurrances.keySet()) {
									List<Performed> list = permissionOnOccurrances.get(key);
									if (list.contains(action)) {
										counter++;
									}
								}
								if (counter == 0) {
									check.setValue(false);
								} else if (counter == permissionOnOccurrances.size()) {
									check.setValue(true);
								} else {
									check.setIndeterminate(true);
								}

							}
							if (initialActionStatuses.contains(action.getActionGroupId()) || hasAdminRole) // disable
																											// action
																											// that
																											// their
																											// categories
																											// are
																											// selected
																											// OR Admin
																											// role on
																											// selected
								// Module
								check.setEnabled(false);
							if (performer.isUser() && rulesFromGroup.contains(action))
								check.setEnabled(false);
							if (performer.isGroup() && rulesFromDeducedGroup.contains(action))
								check.setEnabled(false);

							if (!isAdmin)
								check.setValue(initialActionStatuses.contains(action.getActionGroupId()) ? true
										: initialActionStatuses.contains(action.getId()));
							else
								check.setValue(true);

							treeData.addItems(parent, item);

						});
			});
		});

		setParentInitialCheckStatus(treeData);
		tdp.refreshAll();

//              TreeDataProvider tdp =  new TreeDataProvider<>(treeData);
		treeData.getRootItems().forEach(root -> {
			root.getCheckbox().addClickListener(evt -> {
				onRootItemCheckBoxEvent(treeData, root);
			});
			treeData.getChildren(root).forEach(child -> {
				child.getCheckbox().addClickListener(evt -> {
					onChildItemCheckBoxEvent(treeData, child);
				});
			});
		});

	}

	static class PerformedItem implements Serializable {
		final Checkbox checkbox;
		final Performed item;

		public PerformedItem(Performed item) {
			this.item = item;
			this.checkbox = new Checkbox();
			checkbox.setEnabled(true);
			checkbox.setValue(false);
			checkbox.setIndeterminate(false);
		}

		public Checkbox getCheckbox() {
			return checkbox;
		}

		public Performed getItem() {
			return item;
		}

		public String getLabel() {
			return item.isActionCategory() ? item.toActionCategory().getGroupActionName() : item.toAction().toString();
		}

		public String getId() {
			return item.isActionCategory() ? item.toActionCategory().id() : item.toAction().id();
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (!(obj instanceof PerformedItem))
				return false;
			return getItem().equals(((PerformedItem) obj).getItem());
		}

		@Override
		public int hashCode() {
			return getItem().hashCode();
		}
	}

	private void onRootItemCheckBoxEvent(TreeData<PerformedItem> treeData, PerformedItem rootItem) {
		Checkbox groupCheck = rootItem.getCheckbox();
//              Performed performed = (Performed) groupCheck.getData();
		Performed performed = rootItem.getItem();
		ModuleEnum moduleEnum = (ModuleEnum) moduleCombo.getValue();
		List<PermissionItem> perItems = new ArrayList<PermissionItem>();
		// TODO
		if (permissionItemType != null) {
			Set<PermissionItem> selectedItems = permissionOnFilterTable.asMultiSelect().getValue();
			for (PermissionItem obj : selectedItems) {
				String selectedItem = obj.getName();
				perItems.add(new PermissionItem(obj.getId(), selectedItem, permissionItemType));
			}
//                      Set<String> selectedItemIds = (Set<String>) permissionOnFilterTable.getValue();
//                      for(String obj : selectedItemIds){
//                              Item item = permissionOnFilterTable.getItem(obj);
//                              String selectedItem = item.getItemProperty(PROPERTY_NAME).getValue().toString();
//                              perItems.add(new PermissionItem(obj, selectedItem, permissionItemType));
//                      }
		}
		List<PermissionRule> permissionRules = new ArrayList<PermissionRule>();
		if (!perItems.isEmpty()) {
			for (PermissionItem permissionItem : perItems) {
				PermissionRule permissionRule = new PermissionRule(null, performer, performed, moduleEnum,
						permissionItem);
				permissionRules.add(permissionRule);
			}
		} else {
			permissionRules.add(new PermissionRule(null, performer, performed, moduleEnum, null));
		}
		String changedBy = SecurityUtils.getUsername();

		if (groupCheck.getValue() || groupCheck.isIndeterminate()) {
			disableChildren(treeData, rootItem);
			try {
				userAdminMgr.addPermissionRule(permissionRules, changedBy);
			} catch (UserAdminException e) {
				e.printStackTrace();
			}
		} else {
			userAdminMgr.deletePermissionRule(permissionRules, changedBy);
		}

		// invalidate user session
		getAuthenticationHandler().clearCachedAuthentication(performer);
		refreshPermissionsTree();

	}

	private void onChildItemCheckBoxEvent(TreeData<PerformedItem> treeData, PerformedItem childItem) {
		Performed performed = childItem.getItem();
		Action action = performed.toAction();
		if (parentIsCheked(treeData, childItem) == initialActionStatuses.contains(action.getActionGroupId())) { // no
																												// changes
																												// on
																												// category
			ModuleEnum moduleEnum = (ModuleEnum) moduleCombo.getValue();
			List<PermissionItem> perItems = new ArrayList<PermissionItem>();

			if (permissionItemType != null) {
				Set<PermissionItem> selectedItems = permissionOnFilterTable.asMultiSelect().getValue();
				for (PermissionItem obj : selectedItems) {
					String selectedItem = obj.getName();
					perItems.add(new PermissionItem(obj.getId(), selectedItem, permissionItemType));
				}
			}
			List<PermissionRule> permissionRules = new ArrayList<PermissionRule>();
			if (!perItems.isEmpty()) {
				for (PermissionItem permissionItem : perItems) {
					PermissionRule permissionRule = new PermissionRule(null, performer, performed, moduleEnum,
							permissionItem);
					permissionRules.add(permissionRule);
				}
			} else {
				permissionRules.add(new PermissionRule(null, performer, performed, moduleEnum, null));
			}
			String changedBy = SecurityUtils.getUsername();

			try {
				if (childItem.getCheckbox().getValue()) {
					userAdminMgr.addPermissionRule(permissionRules, changedBy);
				} else {
					userAdminMgr.deletePermissionRule(permissionRules, changedBy);
				}
			} catch (Exception e) {
				log.error(e.getMessage(), e);
				// invalidate user session
				getAuthenticationHandler().clearCachedAuthentication(performer);
				refreshPermissionsTree();
			}

		}
	}

	protected boolean parentIsCheked(TreeData<PerformedItem> treeData, PerformedItem childItem) {
		return treeData.getParent(childItem).getCheckbox().getValue();
	}

	protected void disableChildren(TreeData<PerformedItem> treeData, PerformedItem rootItem) {

//              Collection<String> children = (Collection<String>) permissionsTree.getContainerDataSource().getChildren(((Performed) data.getData()).id());
		List<PerformedItem> children = treeData.getChildren(rootItem);
		if (children != null)
			for (PerformedItem child : children) {
				Checkbox check = child.getCheckbox();
				check.setValue(true);
				check.setEnabled(false);
			}
	}

	private void setParentInitialCheckStatus(TreeData<PerformedItem> treeData) {
		List<PerformedItem> rootItems = treeData.getRootItems();
		for (PerformedItem rootItem : rootItems) {
			int counter = 0;
			for (PerformedItem childItem : treeData.getChildren(rootItem)) {
				if (childItem.getCheckbox().getValue()) {
					counter++;
				}
			}
			if (counter == treeData.getChildren(rootItem).size())
				rootItem.getCheckbox().setValue(true);
			else if (counter > 0)
				rootItem.getCheckbox().setIndeterminate(true);
		}
	}

	private List<Performed> getSupporedToDo() {

		List<Performed> result = null;
		boolean hasDetailedActionsPermission = SecurityUtils
				.isAllowedToDo(UAActionEnumConst.UA_CHECK_DETAILED_PERMISSIONS());
		try {
			result = userAdminMgr.getSupportedToDos(((ModuleEnum) moduleCombo.getValue()), permissionItemType,
					hasDetailedActionsPermission);
		} catch (UserAdminException e) {
			e.printStackTrace();
		}
		return result;
	}

	@SuppressWarnings("unchecked")
	private void refreshInitialActionStatues() {
		// TODO
		initialActionStatuses.clear();
		permissionOnOccurrances.clear();
		List<PermissionItem> perItems = new ArrayList<PermissionItem>();
		List<Performed> allowedToDo = new ArrayList<Performed>();
		if (permissionItemType != null) {
			permissionOnFilterTable.setVisible(true);
			Set<PermissionItem> selectedItems = permissionOnFilterTable.asMultiSelect().getValue();
			for (PermissionItem obj : selectedItems) {
				String selectedItem = obj.getName();
				perItems.add(new PermissionItem(obj.getId(), selectedItem, permissionItemType));
			}
			try {
				for (PermissionItem perItem : perItems) {
					List<Performed> performeds = userAdminMgr.getAllowedToDos(performer,
							(ModuleEnum) moduleCombo.getValue(), perItem);
					allowedToDo.addAll(performeds);
					permissionOnOccurrances.put(perItem.getName(), performeds);
				}
			} catch (UserAdminException e) {
				e.printStackTrace();
			}
		} else {
			permissionOnFilterTable.setVisible(false);
			try {
				List<Performed> performeds = userAdminMgr.getAllowedToDos(performer,
						(ModuleEnum) moduleCombo.getValue(), null);
				allowedToDo.addAll(performeds);

			} catch (UserAdminException e) {
				e.printStackTrace();
			}
		}
		if (performer.isUser()) {
			for (PermissionItem perItem : perItems) {
				rulesFromGroup = userAdminMgr.getAllowedToDosComingFromGroups(performer.toUser(),
						((ModuleEnum) moduleCombo.getValue()), perItem);
			}
		}
		if (performer.isGroup()) {
			for (PermissionItem perItem : perItems) {
				rulesFromDeducedGroup = userAdminMgr.getAllowedToDosComingFromDeducedGroups(performer.toGroup(),
						((ModuleEnum) moduleCombo.getValue()), perItem);
			}
		}
		if (allowedToDo != null)
			for (Performed rule : allowedToDo)
				initialActionStatuses.add(rule.id());
	}

}