package com.mobinets.nep.ua.ui.admin.feature;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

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
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;

@SuppressWarnings("serial")
public final class AddPackageDependenciesDialog extends ConfirmDialog implements HasI18nMessages {
	private static final String WIND_CAPTION = HasI18nMessages.translate("nep.user.admin.package.editdependency.caption");//$NON-NLS-1$
	private static final String COMBO_CAPTION = HasI18nMessages.translate("nep.user.admin.package.combo.caption"); //$NON-NLS-1$
	private static final String ADD_BUTTON_TITLE = HasI18nMessages.translate("nep.user.admin.package.save"); //$NON-NLS-1$
	private final static String SUCCESS_MESSAGE = HasI18nMessages.translate("nep.user.admin.package.editDependency.success"); //$NON-NLS-1$
	
	private String packageId;
	private CheckboxGroup<FPackage> m_comboBox;
	
	public AddPackageDependenciesDialog(final String packageId) {
		super();
		H3 head = new H3("	" + WIND_CAPTION);
		head.setWidth("340px");
		Div container =new Div(Images.GROUP_16.create(), head);
		container.setWidth("350px");
		setHeader(container);
		this.packageId = packageId;
		setWidth("50%");
		setHeight("50%");
		init();
	}
	
	protected void init() {
		final TextField search = new TextField("Search");
		search.setPlaceholder("Press ENTER to apply...");
		search.setClearButtonVisible(true);
		search.focus();
		search.addValueChangeListener(event -> {
			String filter = event.getValue();
			presentComboBoxItems(filter);
		});
		add(search);
		prepareInputUIFields();
		setCancelable(true);
		setConfirmText(ADD_BUTTON_TITLE);
		addConfirmListener(listener -> {
			invokeRelevantModelAPI();
			close();
		});
	}
	
	protected void prepareInputUIFields() {
		m_comboBox = new CheckboxGroup<>();
		VerticalLayout vLayout = new VerticalLayout();
		vLayout.setSizeFull();
		vLayout.add(new Label(COMBO_CAPTION), m_comboBox);
		vLayout.setMargin(true);
		vLayout.setSpacing(true);
		vLayout.setSizeFull();
		add(vLayout);
		presentComboBoxItems("");
	}
	
	private void presentComboBoxItems(String filter) {
		m_comboBox.clear();
		try
		{
			List<FPackage> fPackageList = new ArrayList<>();
			final List<FPackage> otherPackages = HasMainApplication.getCurrent().getUserAdminManager().getOtherPackages(packageId);
			if(null != otherPackages && !otherPackages.isEmpty())
			{
				for (final FPackage fPackage : otherPackages)
				{
					if(!fPackage.getPackageName().toLowerCase().startsWith(filter.toLowerCase()))
						continue;
					fPackageList.add(fPackage);
				}
				m_comboBox.setItems(fPackageList);
			}
			
			final List<FPackage> DestIdFPackage = HasMainApplication.getCurrent().getUserAdminManager().getFPackageDepends(packageId);
			if(null != DestIdFPackage && !DestIdFPackage.isEmpty())
				m_comboBox.select(DestIdFPackage);
		}
		catch(Exception e)
		{
			System.out.println(e); //prepareExceptionMessage(e);
		}
	}
	
	protected void invokeRelevantModelAPI() throws UserAdminException {
		Set<FPackage> fPackages = (Set<FPackage>) this.m_comboBox.getValue();
		List<String> packageDestIds = new ArrayList<String>();
		for (FPackage fPackage : fPackages)
		{
			packageDestIds.add(fPackage.getId());
		}
		HasMainApplication.getCurrent().getUserAdminManager().savePackageDependencies(packageId, packageDestIds);
		HasMainApplication.getCurrent().fireEvent(UALeftSideContentChanged.class, new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(), NEPEventParameter.ToolBarEventType, ToolBarEvent.TechnicalDocumentation));
		Notification.show(SUCCESS_MESSAGE, 2600, Position.BOTTOM_END).addThemeVariants(NotificationVariant.LUMO_PRIMARY);
	}
}
