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
import com.mobinets.toolbox.ua.Feature;
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.checkbox.CheckboxGroupVariant;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;

@SuppressWarnings("serial")
public final class AddFeatureDependenciesDialog extends ConfirmDialog implements HasI18nMessages
{
    private static final String WIND_CAPTION = HasI18nMessages.translate("nep.user.admin.feature.dependency.caption");//$NON-NLS-1$
    private static final String COMBO_CAPTION = HasI18nMessages.translate("nep.user.admin.feature.combo.caption"); //$NON-NLS-1$
    private static final String ADD_BUTTON_TITLE = HasI18nMessages.translate("nep.user.admin.feature.save"); //$NON-NLS-1$
    private final static String SUCCESS_MESSAGE = HasI18nMessages.translate("nep.user.admin.featute.addDependency.success"); //$NON-NLS-1$

    private String featureId;
    private CheckboxGroup<Feature> m_comboBox;

    public AddFeatureDependenciesDialog(final String featureId)
    {
        super();
        this.featureId = featureId;
		HorizontalLayout header = new HorizontalLayout();
		header.setSizeFull();
		header.add(Images.GROUP_16.create() , new H3(WIND_CAPTION)); 
		header.setAlignItems(Alignment.CENTER);
		setHeader(header);
        setWidth("50%");
        setHeight("50%");
		init();
    }

    protected void init()
    {
        final TextField search = new TextField("search");
        search.focus();
        search.addValueChangeListener(event -> {
				String filter = event.getValue();
				presentComboBoxItems(filter);
		});
//        search.setValueChangeTimeout(200);
        add(search);
        prepareInputUIFields();
        setCancelable(true);
        setConfirmText(ADD_BUTTON_TITLE);
        addConfirmListener(listener -> {
        	invokeRelevantModelAPI();
        	Notification.show(SUCCESS_MESSAGE, 2600 , Position.BOTTOM_END).addThemeVariants(NotificationVariant.LUMO_SUCCESS);
        });
    }

    protected void prepareInputUIFields()
    {
       Label label = new Label(COMBO_CAPTION);
       m_comboBox = new CheckboxGroup<Feature>();
       m_comboBox.addThemeVariants(CheckboxGroupVariant.MATERIAL_VERTICAL);
       VerticalLayout vLayout = new VerticalLayout();
       vLayout.add(label , m_comboBox);
       vLayout.setMargin(true);
       vLayout.setSpacing(true);
       vLayout.setSizeFull();     
       add(vLayout);
       presentComboBoxItems("");
    }

    private void presentComboBoxItems(String filter){
    	 try
         {
    		m_comboBox.clear();
    		 
    		List<Feature> filteredFeatures = new ArrayList<>();
         	final List<Feature> otherFeatures = HasMainApplication.getCurrent().getUserAdminManager().getOtherFeatures(featureId);
         	if (null != otherFeatures && !otherFeatures.isEmpty())
         	{
         		for (final Feature feature : otherFeatures)
         		{
         			if(!feature.getFeatureName().toLowerCase().startsWith(filter.toLowerCase()))
         				continue;
         			filteredFeatures.add(feature);
         		}
         		m_comboBox.setItems(filteredFeatures);
         	}

         	final List<Feature> DestIdFeature = HasMainApplication.getCurrent().getUserAdminManager().getFeatureDepends(featureId);
         	if(null != DestIdFeature && ! DestIdFeature.isEmpty())
         	{
         		for(final Feature uafeatureDep :DestIdFeature)
         		{
         			m_comboBox.select(uafeatureDep);
         		}
         	}
         }
         catch (Exception e)
         {
             System.out.println(e); //prepareExceptionMessage(e);
         }
    }

    protected void invokeRelevantModelAPI() throws UserAdminException
    {
		Set<Feature> features = (Set<Feature>)this.m_comboBox.getValue();
    	List<String> featureDestIds = new ArrayList<String>();
    	for(Feature feature : features)
    	{
    		featureDestIds.add(feature.getId()) ;
    	}
    	HasMainApplication.getCurrent().getUserAdminManager().saveFeatureDependencies(featureId, featureDestIds);
    	HasMainApplication.getCurrent().fireEvent(UALeftSideContentChanged.class , new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(),NEPEventParameter.ToolBarEventType,ToolBarEvent.TechnicalDocumentation));
    }
}
