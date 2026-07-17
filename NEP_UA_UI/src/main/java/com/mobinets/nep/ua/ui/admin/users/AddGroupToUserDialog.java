package com.mobinets.nep.ua.ui.admin.users;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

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
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.Grid.SelectionMode;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;

public class AddGroupToUserDialog extends ConfirmDialog implements HasI18nMessages{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5149701529924337921L;
	
	private User user;
	private Grid<Group> table;
	
	public AddGroupToUserDialog(User user) {
		super();
		this.user = user;
		init();
	}
	
	private void init() {
		setHeader(instanceTranslate("nep.user.admin.user.add.group") + "(" + user.getUsername() + ")");
		initTable();
		add(table);
		
		setConfirmText(instanceTranslate("nep.user.admin.user.done"));
		addConfirmListener(listener -> {
			saveChanges();
			HasMainApplication.getCurrent().fireEvent(UARightBottomChanged.class,
			        new NEPEventObject(NEPEventID.USER_ADMIN_RIGHT_BOTTOM_CHANGED.name(), NEPEventParameter.ToolBarEventType.name(), ToolBarEvent.User));
		});
		setCancelable(true);
		
		setSizeFull();
		setHeight("550px");
		setWidth("560px");
	}
	
	private void initTable() {
		table = new Grid<Group>();
		table.setSelectionMode(SelectionMode.MULTI);
		table.setSizeFull();
		table.setHeight("450px");
		table.setWidth("520px");
		buildDataSource();
	}
	
	protected void saveChanges() {
		List<String> list = new ArrayList<String>();
		
		Set<Group> values = table.getSelectedItems();
		for (Group group : values)
			list.add(group.getId());
		
		if(list != null)
		{
			try
			{
				String changedBy = SecurityUtils.getUsername();
				HasMainApplication.getCurrent().getUserAdminManager().addUserToGroups(user.getId(), list, changedBy);
				this.close();
			}
			catch(UserAdminException e)
			{
				Notification.show(e.getMessage()).addThemeVariants(NotificationVariant.LUMO_ERROR);
			}
		}
		
	}
	
	private void buildDataSource() {
		
		List<Group> groupList = null;
		try
		{
			groupList = HasMainApplication.getCurrent().getUserAdminManager().getNonUserGroups(user.getId());
		}
		catch(UserAdminException e)
		{
			Notification.show(e.getMessage()).addThemeVariants(NotificationVariant.LUMO_ERROR);
		}
		
		if(groupList != null)
		{
			table.setItems(groupList);
		}
		
		// To get a bold Header Row
		table.addColumn(Group::getId).setHeader(new Span("Name") {{
	        getStyle().set("font-weight", "bold");
	    }}).setAutoWidth(true);
		
		table.addColumn(Group::getGroupName).setHeader(new Span("Type") {{
	        getStyle().set("font-weight", "bold");
	    }}).setAutoWidth(true);
	}
	
}
