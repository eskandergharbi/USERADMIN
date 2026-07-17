package com.mobinets.nep.ua.ui.admin.feature;

import org.apache.log4j.Logger;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.ui.Images;
import com.mobinets.nep.ua.ui.MainApplication.UALeftSideContentChanged;
import com.mobinets.nep.ua.ui.event.NEPEventID;
import com.mobinets.nep.ua.ui.event.NEPEventParameter;
import com.mobinets.nep.ua.ui.event.ToolBarEvent;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.mobinets.toolbox.ua.Feature;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

@SuppressWarnings("serial")
public final class AddFeatureToPackageDialog extends ConfirmDialog implements HasI18nMessages{
	
	protected final static Logger log = Logger.getLogger(AddFeatureToPackageDialog.class);
	private final static String EMPTY = ""; //$NON-NLS-1$
	private int ORDER_INDEX;
	private static final String WIND_CAPTION = HasI18nMessages.translate("nep.user.admin.feature.create.caption");//$NON-NLS-1$					  
	private static final String ADD_BUTTON_TITLE = HasI18nMessages.translate("nep.user.admin.feature.add"); //$NON-NLS-1$                     		
	private final static String SUCCESS_MESSAGE = HasI18nMessages.translate("nep.user.admin.feature.addToPackage.success"); //$NON-NLS-1$			
	private final static String FEATURE_NAME_TITLE = HasI18nMessages.translate("nep.user.admin.feature.name"); //$NON-NLS-1$   						
	private final static String FEATURE_NAME_REQUIRED = HasI18nMessages.translate("nep.user.admin.feature.name.required"); //$NON-NLS-1$   				
	
	private Feature m_feature;
	private String packageId;
	protected Binder<Feature> m_featureBeanFieldGroup;
	
	public AddFeatureToPackageDialog(String packageId) {
		super();
		this.packageId = packageId;
		init();
	}
	
	protected void init() {
		prepareInputUIFields();
		setHeader(new Div(Images.GROUP_16.create(), new H3(WIND_CAPTION)));
		setCancelable(true);
		setConfirmText(ADD_BUTTON_TITLE);
		addConfirmListener(listener -> {
			if(m_featureBeanFieldGroup.isValid())
				invokeRelevantModelAPI();
		});
	}
	
	protected void invokeRelevantModelAPI() throws UserAdminException {
		HasMainApplication.getCurrent().getUserAdminManager().createFeature(m_feature, packageId);
		HasMainApplication.getCurrent().fireEvent(UALeftSideContentChanged.class,
		        new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(), NEPEventParameter.ToolBarEventType, ToolBarEvent.TechnicalDocumentation));
		Notification.show(SUCCESS_MESSAGE, 2600, Position.BOTTOM_END).addThemeVariants(NotificationVariant.LUMO_PRIMARY);
	}
	
	protected void prepareInputUIFields() {
		m_featureBeanFieldGroup = new Binder<Feature>(Feature.class);
		m_feature = new Feature(null, EMPTY, null, null, null, null, 1, ORDER_INDEX, null, null);
		
		m_featureBeanFieldGroup.setBean(m_feature);
		final TextField featureNameField = new TextField(FEATURE_NAME_TITLE);// m_featureBeanFieldGroup.buildAndBind(FEATURE_NAME_TITLE, FEATURE_NAME_PROPERTY);
		featureNameField.setRequired(true);
		m_featureBeanFieldGroup.forField(featureNameField).asRequired(FEATURE_NAME_REQUIRED).bind(Feature::getFeatureName, Feature::setFeatureName);
		
		add(featureNameField);
	}
}
