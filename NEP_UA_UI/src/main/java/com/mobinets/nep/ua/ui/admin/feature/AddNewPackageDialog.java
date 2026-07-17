package com.mobinets.nep.ua.ui.admin.feature;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.ui.Images;
import com.mobinets.nep.ua.ui.MainApplication.UALeftSideContentChanged;
import com.mobinets.nep.ua.ui.event.NEPEventID;
import com.mobinets.nep.ua.ui.event.NEPEventParameter;
import com.mobinets.nep.ua.ui.event.ToolBarEvent;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.mobinets.toolbox.ua.FPackage;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

@SuppressWarnings("serial")
public final class AddNewPackageDialog extends ConfirmDialog implements HasLogger ,HasI18nMessages{
	private final static String EMPTY = ""; //$NON-NLS-1$
	private int ORDER_INDEX;
	private final static String WIND_CAPTION = HasI18nMessages.translate("nep.user.admin.package.create"); //$NON-NLS-1$
	private final static String NAME_TITLE = HasI18nMessages.translate("nep.user.admin.package.name"); //$NON-NLS-1$
	private final static String NAME_MANDATORY = HasI18nMessages.translate("nep.user.admin.package.name.required"); //$NON-NLS-1$
	private final static String NEW_BUTTON_TITLE = HasI18nMessages.translate("nep.user.admin.user.submit.create"); //$NON-NLS-1$
	private final static String SUCCESS_MESSAGE = HasI18nMessages.translate("nep.user.admin.package.new.success"); //$NON-NLS-1$
	
	protected FPackage m_package;
	protected Binder<FPackage> m_packageBeanFieldGroup;
	
	public AddNewPackageDialog() {
		super();
		init();
	}
	
	protected void init() {
		prepareInputUIFields();
		HorizontalLayout header = new HorizontalLayout(Images.GROUP_16.create() , new H4(WIND_CAPTION));
		header.setAlignItems(Alignment.CENTER);
		setHeader(header);
		setConfirmText(NEW_BUTTON_TITLE);
		setCancelable(true);
		addConfirmListener(listener -> {
			if(m_packageBeanFieldGroup.isValid())
			{
				try
				{
					m_packageBeanFieldGroup.writeBean(m_package);
					invokeRelevantModelAPI();
					close();
					HasMainApplication.getCurrent().fireEvent(UALeftSideContentChanged.class, new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(),
					        NEPEventParameter.ToolBarEventType, ToolBarEvent.TechnicalDocumentation, NEPEventParameter.ObjectToSelect, m_package));
					Notification.show(SUCCESS_MESSAGE, 2600, Position.BOTTOM_END).addThemeVariants(NotificationVariant.LUMO_SUCCESS);
				}
				catch(UserAdminException e)
				{
					System.out.println(e);
				}
				catch(Exception e)
				{
					getLogger().info(e.getMessage()); //prepareExceptionMessage(e);
				}
			}
		});
	}
	
	protected void invokeRelevantModelAPI() throws UserAdminException {
		m_package = HasMainApplication.getCurrent().getUserAdminManager().createPackage(m_package);
	}
	
	protected void prepareInputUIFields() {
		m_packageBeanFieldGroup = new Binder<FPackage>(FPackage.class);
		m_package = new FPackage(null, EMPTY, null, null, 1, ORDER_INDEX, null, null);
		m_packageBeanFieldGroup.setBean(m_package);
		final TextField featurePackageNameField = new TextField(NAME_TITLE);//m_packageBeanFieldGroup.buildAndBind(NAME_TITLE, PACKAGE_NAME_PROPERTY);
		featurePackageNameField.setRequired(true);
		m_packageBeanFieldGroup.forField(featurePackageNameField).asRequired(NAME_MANDATORY).bind(FPackage::getPackageName, FPackage::setPackageName);
		add(featurePackageNameField);
	}
}
