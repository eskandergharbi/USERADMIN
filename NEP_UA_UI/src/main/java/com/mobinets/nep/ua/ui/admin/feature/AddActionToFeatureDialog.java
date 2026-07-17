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
import com.mobinets.toolbox.ua.Action;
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
public final class AddActionToFeatureDialog extends ConfirmDialog implements HasI18nMessages
{
    private static final String WIND_CAPTION = HasI18nMessages.translate("nep.user.admin.action.addToFeature.caption");//$NON-NLS-1$
    private static final String COMBO_CAPTION = HasI18nMessages.translate("nep.user.admin.action.combo.caption"); //$NON-NLS-1$
    private static final String ADD_BUTTON_TITLE = HasI18nMessages.translate("nep.user.admin.feature.save"); //$NON-NLS-1$
    private final static String SUCCESS_MESSAGE = HasI18nMessages.translate("nep.user.admin.action.addToFeature.success"); //$NON-NLS-1$
    
    private String featureId;
    private CheckboxGroup<Action> m_comboBox;

    public AddActionToFeatureDialog(final String featureId)
    {
        super();
        this.featureId = featureId;
        setWidth("50%");
        setHeight("50%");
		init();
    }

    protected void init()
    {
    	setHeader(new Div(Images.GROUP_16.create() , new H3(WIND_CAPTION)));
        final TextField search = new TextField("Search");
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
		});
    }

    protected void prepareInputUIFields()
    {
       Label comboCaption = new Label(COMBO_CAPTION);
       m_comboBox = new CheckboxGroup<Action>();
       VerticalLayout vLayout = new VerticalLayout();   
       vLayout.add(comboCaption , m_comboBox);
       vLayout.setMargin(true);
       vLayout.setSpacing(true);
       vLayout.setSizeFull();     
       add(vLayout);
       presentComboBoxItems("");
    }

	private void presentComboBoxItems(String filter) {
        try
        {
        	m_comboBox.clear();
        	
        	List<Action> filteredActionsList = new ArrayList<>();
            final List<Action> existingActionsList = HasMainApplication.getCurrent().getUserAdminManager().getActionFeature(featureId);
            if(null != existingActionsList && !existingActionsList.isEmpty())
            {
            	for(final Action existingAction : existingActionsList)
            	{
            		if(!existingAction.getActionName().toLowerCase().startsWith(filter.toLowerCase()))
            			continue;
            		filteredActionsList.add(existingAction);
            	}
            }
            final List<Action> uncategorisedActionList = HasMainApplication.getCurrent().getUserAdminManager().getNotFeatureAction();
            if (null != uncategorisedActionList && !uncategorisedActionList.isEmpty())
            {
                for (final Action action : uncategorisedActionList)
                {
            		if(!action.getActionName().toLowerCase().startsWith(filter.toLowerCase()))
            			continue;
            		filteredActionsList.add(action);
                }
            }
            m_comboBox.setItems(filteredActionsList);
            m_comboBox.select(existingActionsList);
        }
        catch (UserAdminException e)
        {
            System.out.println(e);//prepareExceptionMessage(e);
        }
        catch (Exception e)
        {
            System.out.println(e);//prepareExceptionMessage(e);
        }
		
	}
	
    protected void invokeRelevantModelAPI() throws UserAdminException
    {	
		Set<Action> actions = (Set<Action>)this.m_comboBox.getValue();
    	List<String> actionIds = new ArrayList<String>();
    	for(Action action : actions)
    	{
    		actionIds.add(action.getId()) ;
    	}
    	HasMainApplication.getCurrent().getUserAdminManager().saveFeatureActions(featureId, actionIds);
    	HasMainApplication.getCurrent().fireEvent(UALeftSideContentChanged.class , new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(),NEPEventParameter.ToolBarEventType,ToolBarEvent.TechnicalDocumentation));
    	Notification.show(SUCCESS_MESSAGE, 2600, Position.BOTTOM_END).addThemeVariants(NotificationVariant.LUMO_PRIMARY);
    }
}
