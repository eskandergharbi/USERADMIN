package com.mobinets.nep.ua.ui.admin;

import com.mobinets.nep.ua.ui.Images;
import com.mobinets.nep.ua.ui.admin.actions.NewActionCategoryDialog;
import com.mobinets.nep.ua.ui.admin.feature.AddNewPackageDialog;
import com.mobinets.nep.ua.ui.admin.groups.GroupHierarchyDialog;
import com.mobinets.nep.ua.ui.admin.groups.NewGroupDialog;
import com.mobinets.nep.ua.ui.admin.users.EditUserWindow;
import com.mobinets.nep.ua.ui.admin.users.ImportUserMembershipDialog;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.nep.ua.ui.mixins.HasViewManager;
import com.mobinets.nep.vaadin.custom.ui.explorer.TabWithButtonsToolBar;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.button.Button;

/**
 * The menu bar which is shown when 'User Administration' is selected in the main menu.
 * 
 */
public class AdminPageToolBar extends TabWithButtonsToolBar implements HasViewManager, HasMainApplication ,HasI18nMessages {

	private static final long serialVersionUID = 1L;

	public static final String ENTRY_USERS = "users";
	public static final String ENTRY_GROUPS = "groups";
	public static final String ENTRY_ACTIONS = "actions";
	public static final String ENTRY_EVENTS = "events";
	public static final String ENTRY_TECHNICALDOCUMENTATION = "TechnicalDocumentation";
	public static final String ENTRY_ACTIVESESSIONS = "activeSessions";

	public AdminPageToolBar() {
		initItems();
	}

	private void setToolbarStyle(Button button) {
		button.getElement().getStyle().set("magin-right", "auto");
	}
	
	
	protected void initItems() {
		setWidth("100%");

//		switch (toolEvent)
//        {
//            case User:
//                fireEventInternal(toolEvent);
//                break;
//            case Action:
//                fireEventInternal(toolEvent);
//                break;
//            case TechnicalDocumentation:
//                fireEventInternal(toolEvent);
//                break;
//            case Group:
//                fireEventInternal(toolEvent);
//                break;
//            case Event:
//                ((UserAdminUnit) MainApplication.getCurrent().getSelectedUnit()).changeToFullContent(ToolBarEvent.Event);
//                hideOtherAction(toolEvent);
//                break;
//            case SecuritySettings:
//                ((UserAdminUnit) MainApplication.getCurrent().getSelectedUnit()).changeToFullContent(ToolBarEvent.SecuritySettings);
//                hideOtherAction(toolEvent);
//                break;
//            case ActiveSession:
//                ((UserAdminUnit) MainApplication.getCurrent().getSelectedUnit()).changeToFullContent(ToolBarEvent.ActiveSession);
//                hideOtherAction(toolEvent);
//                break;
//            case Permission:
//                UI.getCurrent().addWindow(new PermissionRuleWindow());
//                break;
//            // Sub Events
//            case CreateUser:
//                UI.getCurrent().addWindow(new EditUserWindow());
//                break;
//            case CreateCustomerAdmin:
//            	UI.getCurrent().addWindow(new EditUserWindow(true));
//            	break;
//            case CreateGroup:
//                UI.getCurrent().addWindow(new NewGroupWindow());
//                break;
//            case ImportUserMembership:
//            	UI.getCurrent().addWindow(new ImportUserMembershipWindow());
//            	break;
//            case ImportGroupHierarchy:
//            	
//            	PopupNormalWindow window = new PopupNormalWindow(instanceTranslate("nep.user.admin.toolbar.group.hierarchy"));
//            	window.setWidth("40%");
//            	window.setHeight("60%");
//            	GroupHierarchyPanel panel = new GroupHierarchyPanel(window);
//            	window.setContent(panel);
//            	window.show();
//            	break;
//            case AddNewActionCategory:
//                final AbstractActionWindow addNewActionCategoryWindow = new AddNewActionCategoryWindow();
//                addNewActionCategoryWindow.build();
//                UI.getCurrent().addWindow(addNewActionCategoryWindow);
//                break;
//            case AddNewPackage:
//                final AddNewPackageWindow addNewPackageWindow = new AddNewPackageWindow();
//                addNewPackageWindow.build();
//                UI.getCurrent().addWindow(addNewPackageWindow);
//                break;
//            case OrganizeTopics: 
//            	final FeatureTopicsWindow featureWindow = new FeatureTopicsWindow();
//            	UI.getCurrent().addWindow(featureWindow);
//            	break;
//            //Organize Topics Window Events
//            case Description:
//            	fireEventInternal(toolEvent);
//                break;
//            case UserGuide:
//            	fireEventInternal(toolEvent);
//                break;
//            case VTP:
//            	fireEventInternal(toolEvent);
//                break;
//            default:
//                break;
//        }

		Button addUserActionItem = new Button(instanceTranslate("nep.user.admin.toolbar.create.user"));
		addUserActionItem.setIcon(Images.USER_16.create());
		ComponentUtil.setData(addUserActionItem, BUTTON_VISIBILITY_PREDICATE, isUserComponentVisible());
		setToolbarStyle(addUserActionItem);
		addUserActionItem.addClickListener(e -> {
			EditUserWindow editUserDialog = new EditUserWindow();
			editUserDialog.open();
		});          
		
		Button addCustomerAdminActionItem = new Button(instanceTranslate("nep.user.admin.toolbar.create.customerAdmin"));
		addCustomerAdminActionItem.setIcon(Images.USER_16.create());
		ComponentUtil.setData(addCustomerAdminActionItem, BUTTON_VISIBILITY_PREDICATE, isGlobalAdminComponentVisible());
		setToolbarStyle(addCustomerAdminActionItem);
		addCustomerAdminActionItem.addClickListener(e -> {
			EditUserWindow editUserDialog = new EditUserWindow(true);
			editUserDialog.open();
		});
		
		Button addGroupActionItem = new Button(instanceTranslate("nep.user.admin.toolbar.create.group"));
		addGroupActionItem.setIcon(Images.USER_16.create());
		ComponentUtil.setData(addGroupActionItem, BUTTON_VISIBILITY_PREDICATE, isUserComponentVisible());
		setToolbarStyle(addGroupActionItem);
		addGroupActionItem.addClickListener(e -> {
			NewGroupDialog newGroupDialog  = new NewGroupDialog();
			newGroupDialog.open();
		});
		
		Button importUserMembership = new Button(instanceTranslate("nep.user.admin.toolbar.import.user.membership"));
		importUserMembership.setIcon(Images.GROUP_16.create());
		ComponentUtil.setData(importUserMembership, BUTTON_VISIBILITY_PREDICATE, isUserComponentVisible());
		setToolbarStyle(importUserMembership);
		importUserMembership.addClickListener(e -> {
			ImportUserMembershipDialog importUserMembershipDialog = new ImportUserMembershipDialog();
			importUserMembershipDialog.open();
		});
		
		Button importGroupHierarchyItem = new Button(instanceTranslate("nep.user.admin.toolbar.group.hierarchy"));
		importGroupHierarchyItem.setIcon(Images.GROUP_16.create());
		ComponentUtil.setData(importGroupHierarchyItem, BUTTON_VISIBILITY_PREDICATE, isUserComponentVisible());
		setToolbarStyle(importGroupHierarchyItem);
		importGroupHierarchyItem.addClickListener(e -> {
			GroupHierarchyDialog groupHierarchyDialog = new GroupHierarchyDialog();
			groupHierarchyDialog.open();
		});
		
		Button addActionCategoryItem = new Button(instanceTranslate("nep.user.admin.toolbar.new.actionCategory"));
		addActionCategoryItem.setIcon(Images.GROUP_16.create());
		setToolbarStyle(addActionCategoryItem);
		addActionCategoryItem.addClickListener(e -> {
			NewActionCategoryDialog newActionCategoryDialog  = new NewActionCategoryDialog();
			newActionCategoryDialog.open();
		});
		
		Button addNewPackage = new Button(instanceTranslate("nep.user.admin.toolbar.new.newpackage"));
		addNewPackage.setIcon(Images.GROUP_16.create());
		setToolbarStyle(addNewPackage);
		addNewPackage.addClickListener(e -> {
			AddNewPackageDialog addNewPackageDialog = new AddNewPackageDialog();
			addNewPackageDialog.open();
		});
		
		Button organizeFeatureItem = new Button(instanceTranslate("nep.user.admin.toolbar.OrganizeTopics"));
		organizeFeatureItem.setIcon(Images.PAPER_ICON.create());
		setToolbarStyle(organizeFeatureItem);
		organizeFeatureItem.addClickListener(e -> {
			com.mobinets.nep.ua.ui.admin.feature.FeatureTopicsDialog featureTopicsDialog = new com.mobinets.nep.ua.ui.admin.feature.FeatureTopicsDialog();
			featureTopicsDialog.open();
		});
		
		// Users
		addTab(ENTRY_USERS, 
				instanceTranslate("nep.user.admin.toolbar.users"), 
				this::showUsersPage,
				addUserActionItem, 
				importUserMembership, 
				addCustomerAdminActionItem).getStyle().set("background-color", "var(--lumo-shade-10pct)");

		// Groups
		addTab(ENTRY_GROUPS, 
				instanceTranslate("nep.user.admin.toolbar.groups"), 
				this::showGroupsPage, 
				addGroupActionItem, 
				importGroupHierarchyItem).getStyle().set("background-color", "var(--lumo-shade-10pct)");

		// Actions
		addTab(ENTRY_ACTIONS, 
				instanceTranslate("nep.user.admin.toolbar.actions"), 
				this::showActionsPage, 
				addActionCategoryItem).getStyle().set("background-color", "var(--lumo-shade-10pct)");

		//remove the addTab to remove the TechnicalDocumentation
		
		
		// TechnicalDocumentation
//		addTab(ENTRY_TECHNICALDOCUMENTATION, 
//				instanceTranslate("nep.user.admin.toolbar.TechnicalDocumentation"), 
//				this::showFPackagesPage, 
//				organizeFeatureItem,
//				addNewPackage).getStyle().set("background-color", "var(--lumo-shade-10pct)");;

		// eventsItem
		addTab(ENTRY_EVENTS, 
				instanceTranslate("nep.user.admin.toolbar.events"),  
				this::showEventsPage).getStyle().set("background-color", "var(--lumo-shade-10pct)");

		// activeSessions
		addTab(ENTRY_ACTIVESESSIONS, 
				instanceTranslate("nep.user.admin.toolbar.activeSessions"), 
				this::showActiveSessionssPage).getStyle().set("background-color", "var(--lumo-shade-10pct)");
	}

}
