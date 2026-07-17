package com.mobinets.nep.ua.ui.admin.actions;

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
import com.mobinets.toolbox.ua.ActionGroup;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.data.validator.StringLengthValidator;

@SuppressWarnings("serial")
public class NewActionCategoryDialog extends ConfirmDialog implements HasI18nMessages{
	
	private final static String EMPTY = ""; //$NON-NLS-1$
	private final static String WIND_CAPTION = HasI18nMessages.translate("nep.user.admin.actionCategory"); //$NON-NLS-1$
	private final static String NAME_TITLE = HasI18nMessages.translate("nep.user.admin.actionCategory.name"); //$NON-NLS-1$
	private final static String NAME_MANDATORY = HasI18nMessages.translate("nep.user.admin.actionCategory.name.required"); //$NON-NLS-1$
	private final static String NEW_BUTTON_TITLE = HasI18nMessages.translate("nep.user.admin.user.submit.create"); //$NON-NLS-1$
	private final static String SUCCESS_MESSAGE = HasI18nMessages.translate("nep.user.admin.actionCategory.new.success"); //$NON-NLS-1$
	
	protected ActionGroup m_actionCategory;
	protected Binder<ActionGroup> m_actionCategoryBeanFieldGroup;
	
	public NewActionCategoryDialog() {
		super();
		init();
	}
	
	private void init() {
		HorizontalLayout header = new HorizontalLayout(Images.GROUP_16.create() , new H4(WIND_CAPTION));
		header.setAlignItems(Alignment.CENTER);
		setHeader(header); //$NON-NLS-1$
		
		m_actionCategoryBeanFieldGroup = new Binder<>(ActionGroup.class);
		m_actionCategoryBeanFieldGroup.setBean(m_actionCategory);
		m_actionCategory = new ActionGroup(null, EMPTY, 1, null, null);
		
		TextField newActionCategory = new TextField(NAME_TITLE);
		newActionCategory.setRequired(true);
		m_actionCategoryBeanFieldGroup.forField(newActionCategory).asRequired(NAME_MANDATORY)
		        .withValidator(new StringLengthValidator("Action Group is required.", Integer.valueOf(1), Integer.valueOf(Integer.MAX_VALUE)))
		        .bind(ActionGroup::getGroupActionName, ActionGroup::setGroupActionName);
		
		setCancelable(true);
		setConfirmText(NEW_BUTTON_TITLE);
		addConfirmListener(listener -> {
			if(m_actionCategoryBeanFieldGroup.isValid())
			{
				try
				{
					m_actionCategoryBeanFieldGroup.writeBean(m_actionCategory);
					String changedBy = SecurityUtils.getUsername();
					m_actionCategory = HasMainApplication.getCurrent().getUserAdminManager().addActionCategory(m_actionCategory.getGroupActionName(), changedBy);
					close();
					HasMainApplication.getCurrent().fireEvent(UALeftSideContentChanged.class, new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(),
					        NEPEventParameter.ToolBarEventType, ToolBarEvent.AddNewActionCategory, NEPEventParameter.ObjectToSelect, m_actionCategory));
					Notification.show(SUCCESS_MESSAGE , 2600 , Position.BOTTOM_END).addThemeVariants(NotificationVariant.LUMO_SUCCESS); //$NON-NLS-1$
				}
				catch(UserAdminException | ValidationException e)
				{
					Notification.show("Error: " + e.getMessage());
				}
			}
		});
		
		setSizeFull();
		add(newActionCategory);
	}
}
