package com.mobinets.nep.ua.ui.admin.feature;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;

import com.mobinets.nep.ua.ui.MainApplication.UALeftSideContentChanged;
import com.mobinets.nep.ua.ui.admin.AdminPageDetails;
import com.mobinets.nep.ua.ui.admin.events.EventMainPanel.EventFilterResultHeader;
import com.mobinets.nep.ua.ui.event.NEPEventID;
import com.mobinets.nep.ua.ui.event.NEPEventParameter;
import com.mobinets.nep.ua.ui.event.ToolBarEvent;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.nep.ua.ui.util.ConfirmDialogBuilder;
import com.mobinets.nep.vaadin.custom.ui.common.components.ComponentsUtil.BlockListLayout;
import com.mobinets.nep.vaadin.custom.ui.common.components.ComponentsUtil.CellAlignment;
import com.mobinets.nep.vaadin.custom.ui.common.components.ComponentsUtil.RowLayout;
import com.mobinets.nep.vaadin.custom.ui.common.components.layout.Panel;
import com.mobinets.nep.vaadin.custom.ui.filters.input.FilterInputFactory;
import com.mobinets.nep.vaadin.custom.ui.filters.input.text.StringFilterInput;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.mobinets.toolbox.ua.FPackage;
import com.mobinets.toolbox.ua.Feature;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.renderer.ComponentRenderer;




public class TechnicalDocumentationPanel extends AdminPageDetails implements HasI18nMessages {
	private static final long serialVersionUID = -1115388798297850026L;
	
	static final String INSERT_TECHNICAL_DOCUMENTATION_TITLE = HasI18nMessages.translate("nep.user.admin.feature.technical.documentation");
	static final String INSERT_NEWACTION_TITLE = HasI18nMessages.translate("nep.user.admin.feature.newaction");
	static final String DELETE_FEATURE_TITLE = HasI18nMessages.translate("nep.user.admin.feature.delete.caption");
	static final String ADD_FEATURE_DEPENDENCY = HasI18nMessages.translate("nep.user.admin.feature.dependency.caption");
	static final String ADD_PACKAGE_DEPENDENCY = HasI18nMessages.translate("nep.user.admin.package.editdependency.caption");
	protected static final String REMOVE_CONFIRM_MESSAGE = HasI18nMessages.translate("nep.user.admin.feature.delete.confirm"); //$NON-NLS-1$
	private static final String FEATURE_NAME_TITLE = HasI18nMessages.translate("nep.user.admin.feature.name"); //$NON-NLS-1$
	private static final String ACTION_NAME_TITLE = HasI18nMessages.translate("nep.user.admin.feature.action.name"); //$NON-NLS-1$
	private static final String FEATURE_DEPENDENCY = HasI18nMessages.translate("nep.user.admin.feature.dependency"); //$NON-NLS-1$
	private static final String PACKAGE_DEPENDENCY = HasI18nMessages.translate("nep.user.admin.package.dependency"); //$NON-NLS-1$
	protected final static String DELETE_CAPTION = HasI18nMessages.translate("nep.user.admin.package.delete.caption"); //$NON-NLS-1$
	protected final static String DELETE_CONFIRM = HasI18nMessages.translate("nep.user.admin.package.delete.confirm"); //$NON-NLS-1$
	protected final static String SAVE_FEATURE_DEPENDENCY = HasI18nMessages.translate("nep.user.admin.feature.edit.dependency"); //$NON-NLS-1$
	protected final static String SAVE_PACKAGE_DEPENDENCY = HasI18nMessages.translate("nep.user.admin.package.edit.dependency"); //$NON-NLS-1$
	
	static final String DATA_TABLE_ID = "tableId";
	
	Panel packageDependencies;
	final FPackage m_FeaturePackage;
	Grid<Feature> m_featuresTable;
	
	public TechnicalDocumentationPanel(FPackage FPackageArg) {
		super();
		this.m_FeaturePackage = FPackageArg;
		init();
	}

	@Override
	protected void init() {
		addComponent(RowLayout.build(true, true)
				.withTitle(String.valueOf(m_FeaturePackage))
				.withInput(buildDeletePackageButton(), CellAlignment.MIDDLE_RIGHT)
				, "7%");
		
		
		packageDependencies = Panel.buildHorizontal()
									.withCaption(PACKAGE_DEPENDENCY)
									.withCaptionContent(buildEditPackageDependenciesButton(), CellAlignment.MIDDLE_RIGHT)
									.withContent(buildDependenciesContent());
		
		addComponent(packageDependencies, "20%");
		
		
        Panel content = Panel.buildVertical()
				.withCaption(HasI18nMessages.translate("nep.user.admin.feature.list") +": "+ m_FeaturePackage)
				.withContent(buildFeaturesToolbar(), "12%")
				.withContent(buildFeaturesTable(), "80%");

        addComponent(content, "70%");

	}
	
	private Component buildFeaturesToolbar(){
		return RowLayout.build(true, false)
		.withInput(buildTableFilterComponent())
		.withInput(buildAddFeatureImage(), CellAlignment.MIDDLE_RIGHT);
	}
	
	private Component buildFeaturesTable(){
		m_featuresTable = new Grid<>();
		
		// To get a bold Header Row
		m_featuresTable.addColumn(Feature::getFeatureName).setHeader(new Span(FEATURE_NAME_TITLE) {{
	        getStyle().set("font-weight", "bold");
	    }});
		m_featuresTable.addColumn(feature -> feature.getActions() == null ? "" : feature.getActions().toString()).setHeader(new Span(ACTION_NAME_TITLE) {{
	        getStyle().set("font-weight", "bold");
	    }});
		m_featuresTable.addColumn(new ComponentRenderer<>(this::prepareAddNewActionImage)).setHeader(new Span(INSERT_NEWACTION_TITLE) {{
	        getStyle().set("font-weight", "bold");
	    }});
		m_featuresTable.addColumn(new ComponentRenderer<>(this::prepareTDImage)).setHeader(new Span(INSERT_TECHNICAL_DOCUMENTATION_TITLE) {{
	        getStyle().set("font-weight", "bold");
	    }});
		m_featuresTable.addColumn(new ComponentRenderer<>(this::prepareDependencyImage)).setHeader(new Span(SAVE_FEATURE_DEPENDENCY) {{
	        getStyle().set("font-weight", "bold");
	    }});
		m_featuresTable.addColumn(feature -> feature.getDependencies() == null ? "" : feature.getDependencies().toString()).setHeader(new Span(FEATURE_DEPENDENCY) {{
	        getStyle().set("font-weight", "bold");
	    }});
		m_featuresTable.addColumn(new ComponentRenderer<>(this::prepareRemoveImage)).setHeader(new Span(DELETE_FEATURE_TITLE) {{
	        getStyle().set("font-weight", "bold");
	    }});
		
		m_featuresTable.setDataProvider(buildDataSource());
		m_featuresTable.setSizeFull();
		return m_featuresTable;

	}
	
	private Image prepareAddNewActionImage(Feature feature) {
		final Image AddNewActionImage = new Image("img/addAction.png", INSERT_TECHNICAL_DOCUMENTATION_TITLE); //$NON-NLS-1$
		AddNewActionImage.setText(INSERT_TECHNICAL_DOCUMENTATION_TITLE);		
		ComponentUtil.setData(AddNewActionImage, DATA_TABLE_ID, feature.getId());
		AddNewActionImage.addClickListener(this::addNewActionClickListener);
		return AddNewActionImage;
	}
	
	private void addNewActionClickListener(ClickEvent<Image> event){
		String featureId = (String) ComponentUtil.getData(event.getSource(), DATA_TABLE_ID);
		AddActionToFeatureDialog addActionToFeatureDialog = new AddActionToFeatureDialog(featureId);
		addActionToFeatureDialog.open();
	}
	
	private Image prepareTDImage(Feature feature) {
		final Image TDImage = new Image("img/AddTechnicalDoc.png", INSERT_TECHNICAL_DOCUMENTATION_TITLE); //$NON-NLS-1$
		TDImage.setText(INSERT_TECHNICAL_DOCUMENTATION_TITLE);
		ComponentUtil.setData(TDImage, DATA_TABLE_ID, feature.getId());
		TDImage.addClickListener(this::addTDClickListener);
		return TDImage;
	}
	
	private void addTDClickListener(ClickEvent<Image> event){
		String feautureID = (String) ComponentUtil.getData(event.getSource(), DATA_TABLE_ID);
		Feature feature = HasMainApplication.getCurrent().getUserAdminManager().getFeaturById(feautureID);
		FeatureTechnicalDocumentationDialog featureTechnicalDocumentationDialog = new FeatureTechnicalDocumentationDialog(feature);
		featureTechnicalDocumentationDialog.open();
	}

	
	private Image prepareDependencyImage(Feature feature) {
		final Image AddDependencyImage = new Image("img/addDepend.png", ADD_FEATURE_DEPENDENCY); //$NON-NLS-1$
		AddDependencyImage.setText(ADD_FEATURE_DEPENDENCY);
		ComponentUtil.setData(AddDependencyImage, DATA_TABLE_ID, feature.getId());
		AddDependencyImage.addClickListener(this::addDependencyClickListener);
		return AddDependencyImage;
	}
	
	private void addDependencyClickListener(ClickEvent<Image> event){
		String featureId = (String) ComponentUtil.getData(event.getSource(), DATA_TABLE_ID);
		AddFeatureDependenciesDialog addFeatureDependenciesDialog = new AddFeatureDependenciesDialog(featureId);
		addFeatureDependenciesDialog.open();
	}


	private Image prepareRemoveImage(Feature feature) {
		final Image DeleteFeatureImage = new Image("img/delete.png", DELETE_FEATURE_TITLE); //$NON-NLS-1$
		DeleteFeatureImage.setText(DELETE_FEATURE_TITLE);
		ComponentUtil.setData(DeleteFeatureImage, DATA_TABLE_ID, feature.getId());
		DeleteFeatureImage.addClickListener(this::deleteFeatureClickListener);
		return DeleteFeatureImage;
	}
	
	private void deleteFeatureClickListener(ClickEvent<Image> event){
		com.vaadin.flow.component.confirmdialog.ConfirmDialog deleteDialog = new com.vaadin.flow.component.confirmdialog.ConfirmDialog();
		HorizontalLayout head = new HorizontalLayout(new H3(DELETE_FEATURE_TITLE) , VaadinIcon.QUESTION_CIRCLE_O.create());
		head.setAlignItems(Alignment.CENTER);
		deleteDialog.setHeader(head);
		Object featureId = ComponentUtil.getData(event.getSource(), DATA_TABLE_ID);
		Feature feature = HasMainApplication.getCurrent().getUserAdminManager().getFeaturById((String) featureId);
		Div info = new Div(new Text(REMOVE_CONFIRM_MESSAGE + feature.getFeatureName() + "' ?"));
		deleteDialog.add(info);
		deleteDialog.setCancelable(true);
		deleteDialog.addConfirmListener(listener -> {
			HasMainApplication.getCurrent().getUserAdminManager().deleteFeature((String) featureId);
			m_featuresTable.getDataProvider().refreshAll();
			HasMainApplication.getCurrent().fireEvent(UALeftSideContentChanged.class, new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(),NEPEventParameter.ToolBarEventType,ToolBarEvent.TechnicalDocumentation));
//			HasMainApplication.getCurrent().fireEvent(UARightBottomChanged.class , new NEPEventObject(NEPEventID.USER_ADMIN_RIGHT_BOTTOM_CHANGED.name(), NEPEventParameter.ToolBarEventType.name(), ToolBarEvent.TechnicalDocumentation));
			Notification.show("Deleted Successfully", 2400, Position.BOTTOM_END).addThemeVariants(NotificationVariant.LUMO_CONTRAST);
			deleteDialog.close();
		});
		deleteDialog.open();
	}

	private ListDataProvider<Feature> buildDataSource() {
		
		List<Feature> featureList = null;
		try {
			featureList = getUserAdminManager().getFeatures(m_FeaturePackage.getId());
		} catch (Exception e) {
			Notification.show(e.getMessage(), 2000, Position.MIDDLE);
		}
		
		
		if(featureList == null)
			featureList = new ArrayList<>();
	
		return new ListDataProvider<>(featureList);
	}

	
	private Component buildAddFeatureImage(){
		// add button
		Image add = new Image("img/add.png", HasI18nMessages.translate("nep.user.admin.group.member.add"));
		add.setText(HasI18nMessages.translate("nep.user.admin.group.member.add"));
		add.addClickListener(this::addClickListener);
		return add;
	}
	
	private void addClickListener(ClickEvent<Image> event){
		String id = m_FeaturePackage.getId();
		AddFeatureToPackageDialog addFeatureToPackageDialog = new AddFeatureToPackageDialog(id);
		addFeatureToPackageDialog.open();
	}


	
	
	private Component buildTableFilterComponent(){
        StringFilterInput searchBar = FilterInputFactory.newStringFilterInput();
        searchBar.setPlaceholder("Search For Feature");
        searchBar.addValueChangeListener(e -> applyFilter(searchBar.getValue()));
        searchBar.setWidth("30%");
    	return RowLayout.build(true, false)
    			.withInput(searchBar);

//    	columnField = new TextField();
//    	columnField.addValueChangeListener(evt ->{
//			applyFilter();
//		});
//    	columnField.setValueChangeMode(ValueChangeMode.EAGER);
//    	columnField.setWidth("30%");
//    	columnField.setPlaceholder("Search For Feature");
//    	
//    	return columnField;
    }
	
	@SuppressWarnings("unchecked")
	private void applyFilter(String valueToSearch){
		ListDataProvider<Feature> dataProvider = (ListDataProvider<Feature>)m_featuresTable.getDataProvider();
		dataProvider.clearFilters();
		
		if(valueToSearch != null)
			dataProvider.addFilter(
			        feature -> StringUtils.containsIgnoreCase(feature.getFeatureName(),
			        		valueToSearch));
		
	}
	
	private Component buildEditPackageDependenciesButton(){
		Button button = new Button(SAVE_PACKAGE_DEPENDENCY, evt -> {
			AddPackageDependenciesDialog addPackageDependenciesDialog = new AddPackageDependenciesDialog(m_FeaturePackage.getId());
			addPackageDependenciesDialog.open();
		});
		button.setIcon(new Image("img/addDepend.png", ""));
		return button;
	}
	
	private Component buildDependenciesContent(){
		List<Component> dependenciesLabels = new ArrayList<>();
		Optional.ofNullable(m_FeaturePackage.getDependencies()).ifPresent((deps) ->{
			deps.forEach(fp -> {
				dependenciesLabels.add(new Label(fp.toString()));
			});
		});
		return BlockListLayout.build().withComponents(dependenciesLabels);
	}
	
    private Component buildDeletePackageButton()
    {
        Button deleteBtn = new Button(DELETE_CAPTION, evt ->
        {
        	ConfirmDialogBuilder
			.build(DELETE_CONFIRM)
			.header(DELETE_CAPTION)
			.ifConfirm(() -> {
				invokeDeletePackageAPI(m_FeaturePackage.getId());
			})
			.show();
        	
//			ConfirmDialog.createQuestion()
//			.withCaption(DELETE_CAPTION)
//			.withIcon(VaadinIcon.QUESTION.create())
//			.withMessage(DELETE_CONFIRM)
//			.withOkButton(new Runnable() {
//				@Override
//				public void run() {
//					invokeDeletePackageAPI(m_FeaturePackage.getId());
//				}
//			}, ButtonOption.closeOnClick(true))
//			.withCancelButton(ButtonOption.closeOnClick(true))
//			.open();
        });
        deleteBtn.setIcon(new Image("img/delete.png","")); //$NON-NLS-1$
        return deleteBtn;
    }

	protected static void invokeDeletePackageAPI(final String FeauturePackagId) {
		HasMainApplication.getCurrent().getUserAdminManager().deleteFeaturePackage(FeauturePackagId);
		HasMainApplication.getCurrent().fireEvent(UALeftSideContentChanged.class, new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(),NEPEventParameter.ToolBarEventType,ToolBarEvent.TechnicalDocumentation));
	}
}
