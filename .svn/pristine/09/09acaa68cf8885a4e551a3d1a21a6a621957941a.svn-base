package com.mobinets.nep.ua.ui.admin.groups;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.flowingcode.vaadin.addons.twincolgrid.TwinColGrid;
import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.ui.MainApplication.UARightBottomChanged;
import com.mobinets.nep.ua.ui.event.NEPEventID;
import com.mobinets.nep.ua.ui.event.NEPEventParameter;
import com.mobinets.nep.ua.ui.event.ToolBarEvent;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.User;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;

@SuppressWarnings("serial")
public class AssingUsersToGroupDialog extends ConfirmDialog implements HasI18nMessages{
	
	final String PROPERTY_USER_NAME = "username";
	Group group;
	private TwinColGrid<User> twinColGrid;
	Set<User> preselected = new HashSet<User>();
	List<User> availableItems = new ArrayList<>();
	List<String> selectedItems = new ArrayList<>();
	
	public AssingUsersToGroupDialog(Group group) {
		super();
		this.group = group;
		init();
	}
	
	private void init() {
		
		buildSelect();
		setHeader(instanceTranslate("nep.user.admin.group.add.members") + "  "+ group.getGroupName());
		twinColGrid = new TwinColGrid<User>(availableItems,"")
//		        .addSortableColumn(User::getUsername, Comparator.comparing(User::getUsername), "Username")
				.addFilterableColumn(User::getUsername, "Username", "Search...", true)
		        .withAvailableGridCaption(instanceTranslate("nep.user.admin.group.avialable.members"))
		        .withSelectionGridCaption(instanceTranslate("nep.user.admin.group.group.members"))
		        .withoutAddAllButton()
		        .withDragAndDropSupport()
		        .withSelectionGridReordering()
		        .selectRowOnClick();
		
		twinColGrid.setValue(preselected);
		
		setCancelable(true);
		setConfirmText(instanceTranslate("nep.user.admin.user.done"));
		addConfirmListener(listener -> {
			saveChanges(twinColGrid);
			HasMainApplication.getCurrent().fireEvent(UARightBottomChanged.class,
			        new NEPEventObject(NEPEventID.USER_ADMIN_RIGHT_BOTTOM_CHANGED.name(), NEPEventParameter.ToolBarEventType.name(), ToolBarEvent.Group));
		});
		
		twinColGrid.setHeight("470px");
		twinColGrid.setWidth("620px");
		setWidth("660px");
		setHeightFull();
		add(twinColGrid);
	}
	
	private void buildSelect() {
		
		List<User> groupUsers = null;
		List<User> nonGroupUsers = null;
		
		try
		{
			groupUsers = HasMainApplication.getCurrent().getUserAdminManager().getGroupUsers(group.getId());
			nonGroupUsers = HasMainApplication.getCurrent().getUserAdminManager().getNonGroupUsers(group.getId());
		}
		catch(UserAdminException e)
		{
			e.printStackTrace();
		}
		
		if(nonGroupUsers != null)
		{ // add non group users to list
			for (User u : nonGroupUsers)
			{
				availableItems.add(u);
			}
		}
		if(groupUsers != null)
		{
			// Preselect a few items
			for (User u : groupUsers)
			{
				selectedItems.add(u.getUsername());
				if(!u.isDeduced())
					preselected.add(u);
			}
		}
		
	}
	
	protected void saveChanges(TwinColGrid<User> select) {
		Set<User> values = Collections.unmodifiableSet(select.getValue());
		String changedBy = SecurityUtils.getUsername();
		if(values != null)
		{
			
			try
			{
				if(!values.containsAll(preselected))
				{ //  remove members that are de-selected
					List<User> toBeDeleted = getDifference(preselected, values);
					for (User u : toBeDeleted)
					{
						HasMainApplication.getCurrent().getUserAdminManager().removeUserFromGroup(u.getId(), group.getId(), changedBy);
					}
				}
				
				List<User> list = new ArrayList<User>(values);
				if(list != null)
					for (User u : list)
					{ // add new members
						HasMainApplication.getCurrent().getUserAdminManager().addUserToGroup(u.getId(), group.getId(), changedBy);
					}
				
				this.close();
			}
			catch(UserAdminException e)
			{
				Notification.show(e.getMessage()).addThemeVariants(NotificationVariant.LUMO_ERROR);
			}
		}
		
	}
	
	private List<User> getDifference(Set<User> preselected2, Set<User> values) {
		List<User> res = new ArrayList<User>();
		for (User i : preselected2)
			if(!values.contains(i))
				res.add(i);
		return res;
	}
	
}