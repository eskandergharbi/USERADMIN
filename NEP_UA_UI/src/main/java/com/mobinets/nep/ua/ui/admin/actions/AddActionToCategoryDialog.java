package com.mobinets.nep.ua.ui.admin.actions;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.checkbox.CheckboxGroupVariant;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

@SuppressWarnings("serial")
public final class AddActionToCategoryDialog extends ConfirmDialog implements HasI18nMessages{
	private static final String WIND_CAPTION = HasI18nMessages.translate("nep.user.admin.action.addToCategory.caption");//$NON-NLS-1$
	private static final String COMBO_CAPTION = HasI18nMessages.translate("nep.user.admin.action.combo.caption"); //$NON-NLS-1$
	private static final String ADD_BUTTON_TITLE = HasI18nMessages.translate("nep.user.admin.action.add"); //$NON-NLS-1$
	private final static String SUCCESS_MESSAGE = HasI18nMessages.translate("nep.user.admin.action.add.success"); //$NON-NLS-1$
	private final static String ERROR_IN_TITLE = HasI18nMessages.translate("nep.user.admin.errorIn.title"); //$NON-NLS-1$
	
	private final ActionGroup m_actionCategory;
	private CheckboxGroup<Action> m_comboBox;
	
	public AddActionToCategoryDialog(final ActionGroup actionCategory) {
		VerticalLayout header = new VerticalLayout(Images.GROUP_16.create() , new H3(WIND_CAPTION));
		header.setAlignItems(Alignment.START);
		setHeader(header);
		this.m_actionCategory = actionCategory;
		init();
	}
	
	protected void init() {
		prepareInputUIFields();
		setConfirmText(ADD_BUTTON_TITLE);
		setCancelable(true);
		addConfirmListener(listener -> {
			invokeRelevantModelAPI();
			close();
			HasMainApplication.getCurrent().fireEvent(UARightBottomChanged.class,
			        new NEPEventObject(NEPEventID.USER_ADMIN_RIGHT_BOTTOM_CHANGED.name(), NEPEventParameter.ToolBarEventType.name(), ToolBarEvent.Action));
			Notification.show(SUCCESS_MESSAGE, 2500, Position.BOTTOM_END).addThemeVariants(NotificationVariant.LUMO_SUCCESS);;
		});
	}
	
	protected void prepareInputUIFields() {
		Label comboCaption = new Label(COMBO_CAPTION);
		m_comboBox = new CheckboxGroup<Action>();
		m_comboBox.addThemeVariants(CheckboxGroupVariant.LUMO_VERTICAL);
		VerticalLayout vLayout = new VerticalLayout();
		vLayout.setMargin(true);
		vLayout.setSpacing(true);
		vLayout.setSizeFull();
		try
		{
			final List<Action> uncategorisedActionList = HasMainApplication.getCurrent().getUserAdminManager().getUncategorizedActions();
			if(null != uncategorisedActionList && !uncategorisedActionList.isEmpty())
			{
				m_comboBox.setItems(uncategorisedActionList);
			}
		}
		catch(UserAdminException e)
		{
			prepareExceptionMessage(e);
		}
		catch(Exception e)
		{
			prepareExceptionMessage(e);
		}
		vLayout.add(comboCaption, m_comboBox);
		add(vLayout);
	}
	
	protected void invokeRelevantModelAPI() throws UserAdminException {
		Set<Action> actions = (Set<Action>) this.m_comboBox.getValue();
		Set<String> ids = new HashSet<String>();
		for (Action action : actions)
		{
			ids.add(action.getId());
		}
		String changedBy = SecurityUtils.getUsername();
		HasMainApplication.getCurrent().getUserAdminManager().addActionToActionCategory(ids, this.m_actionCategory.getId(), changedBy);
	}
	
	protected final static String composeString(final String... args) {
		final StringBuilder strBldr = new StringBuilder();
		for (final String s : args)
		{
			strBldr.append(s);
		}
		strBldr.trimToSize();
		return strBldr.toString();
	}
	
	protected final void prepareExceptionMessageVisibility(final String message) {
		Notification.show(message, 3000, Position.BOTTOM_CENTER).addThemeVariants(NotificationVariant.LUMO_ERROR);
	}
	
	protected void prepareExceptionMessage(final Throwable e) {
		if(null != e)
		{
			if(e instanceof NullPointerException)
			{
				prepareExceptionMessageVisibility("Internal failure"); //$NON-NLS-1$
			}
			prepareExceptionMessageVisibility(composeString(ERROR_IN_TITLE, null == e.getCause() ? e.getMessage() : e.getCause().toString()));
		}
	}
}
