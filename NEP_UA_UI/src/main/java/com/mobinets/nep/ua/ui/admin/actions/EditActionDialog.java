package com.mobinets.nep.ua.ui.admin.actions;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.ui.Images;
import com.mobinets.nep.ua.ui.MainApplication.UARightBottomChanged;
import com.mobinets.nep.ua.ui.event.NEPEventID;
import com.mobinets.nep.ua.ui.event.NEPEventParameter;
import com.mobinets.nep.ua.ui.event.ToolBarEvent;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.mobinets.toolbox.ua.Action;
import com.mobinets.toolbox.ua.ActionGroup;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

@SuppressWarnings("serial")
public final class EditActionDialog extends ConfirmDialog implements HasLogger , HasI18nMessages{
	private final static String WIND_CAPTION = HasI18nMessages.translate("nep.user.admin.action.edit.caption"); //$NON-NLS-1$
	private static final String ID_TITLE = HasI18nMessages.translate("nep.user.admin.action.id"); //$NON-NLS-1$
	private final static String NAME_TITLE = HasI18nMessages.translate("nep.user.admin.action.name"); //$NON-NLS-1$
	private final static String NAME_MANDATORY = HasI18nMessages.translate("nep.user.admin.action.name.required"); //$NON-NLS-1$
	private final static String EDIT_BUTTON_TITLE = HasI18nMessages.translate("nep.user.admin.action.edit");//$NON-NLS-1$
	private static final String SUCCESS_MESSAGE = HasI18nMessages.translate("nep.user.admin.action.edit.success");//$NON-NLS-1$
	
	private Action m_action;
	private Binder<Action> m_actionBeanFieldGroup;
	private VerticalLayout mainlayout;
	
	public EditActionDialog(final Action action, final ActionGroup actionCategory) {
		HorizontalLayout header = new HorizontalLayout(Images.GROUP_16.create(), new H3(WIND_CAPTION));
		header.setAlignItems(Alignment.CENTER);
		setHeader(header);
		this.m_action = action;
		init();
	}
	
	protected void init() {
		mainlayout = new VerticalLayout();
		setWidth("690px"); //$NON-NLS-1$
		setHeightFull();
		mainlayout.setSizeFull();
		prepareInputUIFields();
		setCancelable(true);
		setConfirmText(EDIT_BUTTON_TITLE);
		addConfirmListener(event -> {
			try
			{
				if(null != m_actionBeanFieldGroup)
				{
					m_actionBeanFieldGroup.writeBean(m_action);
				}
				invokeRelevantModelAPI();
				close();
				HasMainApplication.getCurrent().fireEvent(UARightBottomChanged.class,
				        new NEPEventObject(NEPEventID.USER_ADMIN_RIGHT_BOTTOM_CHANGED.name(), NEPEventParameter.ToolBarEventType.name(), ToolBarEvent.Action));
				Notification.show(SUCCESS_MESSAGE, 2500, Position.BOTTOM_END).addThemeVariants(NotificationVariant.LUMO_SUCCESS);
			}
			catch(UserAdminException e)
			{
				getLogger().info(e.getMessage());
			}
			catch(Exception e)
			{
				getLogger().info(e.getMessage());
			}
		});
	}
	
	protected void prepareInputUIFields() {
		this.m_actionBeanFieldGroup = new Binder<Action>(Action.class);
		this.m_actionBeanFieldGroup.setBean(this.m_action);
		final TextField actionIdField = new TextField(ID_TITLE);
		m_actionBeanFieldGroup.forField(actionIdField).bind(Action::getId, Action::setId);
		actionIdField.setReadOnly(true);
		final TextField actionNameField = new TextField(NAME_TITLE);
		actionNameField.setRequired(true);
		m_actionBeanFieldGroup.forField(actionNameField).asRequired(NAME_MANDATORY).bind(Action::getActionName, Action::setActionName);
		ActionFilterPermissionAndModuleOptionsLayout oop = new ActionFilterPermissionAndModuleOptionsLayout();
		m_action = oop.build(m_action);
		mainlayout.add(actionIdField, actionNameField, oop);
		add(mainlayout);
	}
	
	protected void invokeRelevantModelAPI() throws UserAdminException {
		String changedBy = SecurityUtils.getUsername();
		HasMainApplication.getCurrent().getUserAdminManager().editAction(this.m_action, changedBy);
	}
}
