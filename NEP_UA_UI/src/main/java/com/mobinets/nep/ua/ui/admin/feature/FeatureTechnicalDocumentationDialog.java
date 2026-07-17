package com.mobinets.nep.ua.ui.admin.feature;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.apache.commons.io.IOUtils;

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
import com.mobinets.toolbox.ua.Topic;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H5;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.page.Page;
import com.vaadin.flow.component.richtexteditor.RichTextEditor;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.server.StreamResource;

@SuppressWarnings("serial")
public final class FeatureTechnicalDocumentationDialog extends ConfirmDialog implements HasI18nMessages
{
	private final static String WIND_CAPTION = HasI18nMessages.translate("nep.user.admin.feature.TD.caption"); //$NON-NLS-1$
	private static final String ID_TITLE = HasI18nMessages.translate("nep.user.admin.feature.id"); //$NON-NLS-1$
	private final static String NAME_TITLE = HasI18nMessages.translate("nep.user.admin.feature.name"); //$NON-NLS-1$
	private final static String NAME_MANDATORY = HasI18nMessages.translate("nep.user.admin.feature.name.required"); //$NON-NLS-1$
	private final static String TD_BUTTON_TITLE = HasI18nMessages.translate("nep.user.admin.feature.save");//$NON-NLS-1$
	private static final String SUCCESS_MESSAGE = HasI18nMessages.translate("nep.user.admin.feature.TD.success");//$NON-NLS-1$

	Feature m_feature;
	private Binder<Feature> m_FeatureBeanFieldGroup;
	
	private RichTextEditor featureDesc = null;
	private RichTextEditor featureUG = null;
	private RichTextEditor featureVTP = null;
	
	private ConfirmDialog uploadDialog;

	public FeatureTechnicalDocumentationDialog(final Feature m_feature)
	{
		super();
		this.m_feature = m_feature;
		featureDesc = new RichTextEditor();
		featureUG = new RichTextEditor();
		featureVTP = new RichTextEditor();
		init();
	}

	protected void init()
	{
		setWidth("750px"); //$NON-NLS-1$
//		setHeight("350px"); //$NON-NLS-1$
		setHeightFull();
		setHeader(new Div(Images.GROUP_16.create() , new H3(WIND_CAPTION)));
		prepareInputUIFields();
		prepareFeatureDescriptionLayout();
		prepareFeatureUserGuideLayout();
		prepareFeatureVTPLayout();
		
		setCancelable(true);
		setConfirmText(TD_BUTTON_TITLE);
		addConfirmListener( confirm -> {
			//final Button TDFeatureButton = prepareMainButton(this.m_FeatureBeanFieldGroup,m_feature.getId());
			invokeRelevantModelAPI();
		});
	}

	private void prepareFeatureDescriptionLayout()
	{
		add(new H5(instanceTranslate("nep.user.admin.feature.description")));
		String description = m_feature.getTopic() == null ? "" : m_feature.getTopic().getFeatureDescription();
		if(description !=null && !description.isEmpty()) featureDesc.setValue(description);
		add(featureDesc);
	}

	private void prepareFeatureUserGuideLayout()
	{
		add(new H5(instanceTranslate("nep.user.admin.feature.UserGuide")));
		String userGuide =  m_feature.getTopic() == null? "" : m_feature.getTopic().getFeatureUserGuide();	     
		if(userGuide !=null && !userGuide.isEmpty()) featureUG.setValue(userGuide);	
		add(featureUG);
	}

	private void prepareFeatureVTPLayout()
	{
		add(new H5(instanceTranslate("nep.user.admin.feature.VTP")));
		String vtp =m_feature.getTopic() == null? "" : m_feature.getTopic().getFeatureVTP();
		if(vtp !=null && !vtp.isEmpty()) featureVTP.setValue(vtp);
		add(featureVTP);
	}

	private  Image prepareUploadImage(){
		final Image uploadImage = new Image("img/Camera-icon.png" , "Upload_Image"); //$NON-NLS-1$
		return uploadImage;
	}

	protected void prepareInputUIFields()
	{
		VerticalLayout headLayout = new VerticalLayout();
		this.m_FeatureBeanFieldGroup = new Binder<Feature>(Feature.class);
		this.m_FeatureBeanFieldGroup.setBean(this.m_feature);
		final TextField featureIdField = new TextField(ID_TITLE);
		featureIdField.setReadOnly(true);
		m_FeatureBeanFieldGroup.forField(featureIdField).bind(Feature::getId, Feature::setId);
		headLayout.add(featureIdField);
		final TextField featureNameField = new TextField(NAME_TITLE);
		featureNameField.setRequired(true);
		m_FeatureBeanFieldGroup.forField(featureNameField).asRequired(NAME_MANDATORY).bind(Feature::getFeatureName, Feature::setFeatureName);
		headLayout.add(featureNameField);
		final Image uploadImage = prepareUploadImage();
		uploadImage.addClickListener(e-> {
			uploadDialog = new ConfirmDialog();
			MemoryBuffer uploadBuffer = new MemoryBuffer();
			Upload uploadComp = new  Upload(uploadBuffer);
			uploadComp.setMaxFileSize(2 * 1024 * 1024); // 2MB
			uploadComp.setDropAllowed(true);
			uploadComp.setDropLabel(new Span("Drop image files here to upload or update them"));
			uploadDialog.add(uploadComp);
			uploadComp.addFinishedListener(listener -> {
				try
				{
					String fileName = listener.getFileName();
					InputStream inputStream = uploadBuffer.getInputStream();
					byte[] byteArray = IOUtils.toByteArray(inputStream);
					com.mobinets.toolbox.ua.Image image;
					image = new com.mobinets.toolbox.ua.Image(null, fileName, byteArray);
					//String imageId =
					HasMainApplication.getCurrent().getUserAdminManager().saveImage(image);
					StreamResource sr = new StreamResource("RequestsDashboard.jpeg", () -> {
						return new ByteArrayInputStream(byteArray);
					});
					Image previewImg = new Image(sr, "uploaded image");
					showUploadedImage(previewImg);
				}
				catch(IOException e1)
				{
					e1.printStackTrace();
				}
			});
			uploadDialog.setConfirmText("Close");
			uploadDialog.setCancelable(false);
			uploadDialog.open();
		});
		headLayout.add(uploadImage);
		add(headLayout);
	}

	private void showUploadedImage(Image previewImage) {
		Dialog previewDialog = new  Dialog();
		previewDialog.setWidth("699px");
		previewDialog.setHeight("500px");
		previewDialog.add(previewImage);
		previewDialog.open();
	}
	
	protected void invokeRelevantModelAPI() throws UserAdminException {
		//				??????????
		Page currentPage = UI.getCurrent().getPage();
		currentPage.executeJs("return window.location.href;").then(String.class, url -> { 	//String url = UI.getCurrent().getPage().getLocation().toString();  
			
			String Description = featureDesc.getValue();
			String UserGuide = featureUG.getValue();
			String VTP = featureVTP.getValue();
			
			if(url.endsWith("/"))
				url = url.substring(0, url.length() - 1);
			
			if(Description != null && !Description.isEmpty())
				Description = Description.replace(url, "$${server}");
			
			if(UserGuide != null && !UserGuide.isEmpty())
				UserGuide = UserGuide.replace(url, "$${server}");
			
			if(VTP != null && !VTP.isEmpty())
				VTP = VTP.replace(url, "$${server}");
			
			Topic topic = new Topic(null, Description, UserGuide, VTP);
			
			HasMainApplication.getCurrent().getUserAdminManager().saveFeatureTechnicalDocs(m_feature.getId(), topic);
			HasMainApplication.getCurrent().fireEvent(UALeftSideContentChanged.class,
			        new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(), NEPEventParameter.ToolBarEventType, ToolBarEvent.TechnicalDocumentation));
			Notification.show(SUCCESS_MESSAGE, 2600, Position.BOTTOM_END).addThemeVariants(NotificationVariant.LUMO_CONTRAST);
		});
	}
}
