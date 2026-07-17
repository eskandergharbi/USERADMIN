package com.mobinets.nep.ua.ui.admin.groups;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.ui.Images;
import com.mobinets.nep.ua.ui.MainApplication.UALeftSideContentChanged;
import com.mobinets.nep.ua.ui.event.NEPEventID;
import com.mobinets.nep.ua.ui.event.NEPEventParameter;
import com.mobinets.nep.ua.ui.event.ToolBarEvent;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.mobinets.toolbox.ua.Group;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.data.validator.StringLengthValidator;

@SuppressWarnings("serial")
public class NewGroupDialog extends ConfirmDialog implements HasI18nMessages{
	Group bean = new Group(null, "", 1, null, null); //$NON-NLS-1$
	
	public NewGroupDialog() {
		super();
		init();
	}
	
	private void init() {
		HorizontalLayout header = new HorizontalLayout(Images.GROUP_16.create() , new H4(instanceTranslate("nep.user.admin.group.create")));
		header.setAlignItems(Alignment.CENTER);
		setHeader(header);
		
		final Binder<Group> form = new Binder<>(Group.class);
		form.setBean(bean);
		TextField groupName = new TextField(instanceTranslate("nep.user.admin.group.groupname"));
		groupName.setRequired(true);
		form.forField(groupName).asRequired(instanceTranslate("nep.user.admin.group.groupname.required"))
		        .withValidator(new StringLengthValidator("Username is required.", Integer.valueOf(1), Integer.valueOf(Integer.MAX_VALUE))).bind(Group::getGroupName, Group::setGroupName);
		
		setCancelable(true);
		setConfirmText(instanceTranslate("nep.user.admin.user.submit.create"));
		addConfirmListener(listener -> {
			if(form.isValid())
			{
				try
				{
					form.writeBean(bean);
					String changedBy = SecurityUtils.getUsername();
					if(!HasMainApplication.getCurrent().getUserAdminManager().getisGroupExist(bean.getGroupName()))
					{
						HasMainApplication.getCurrent().getUserAdminManager().createGroup(bean, changedBy);
						close();
						HasMainApplication.getCurrent().fireEvent(UALeftSideContentChanged.class, new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(),
						        NEPEventParameter.ToolBarEventType, ToolBarEvent.Group, NEPEventParameter.ObjectToSelect, bean));
						Notification.show(instanceTranslate("nep.user.admin.group.created.successfully")).addThemeVariants(NotificationVariant.LUMO_SUCCESS); //$NON-NLS-1$
					}
					else
						Notification.show("Group with name " + bean.getGroupName() + " already exist").addThemeVariants(NotificationVariant.LUMO_ERROR);;
				}
				catch(UserAdminException | ValidationException e)
				{
					Notification.show("Error: " + e.getMessage());
				}
			}
		});
		
		setSizeFull();
		add(groupName);
	}
}