package com.mobinets.nep.ua.ui.admin.actions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.ui.MainApplication.UALeftSideContentChanged;
import com.mobinets.nep.ua.ui.MainApplication.UARightBottomChanged;
import com.mobinets.nep.ua.ui.admin.AdminPageDetails;
import com.mobinets.nep.ua.ui.event.NEPEventID;
import com.mobinets.nep.ua.ui.event.NEPEventParameter;
import com.mobinets.nep.ua.ui.event.ToolBarEvent;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.nep.ua.ui.util.ConfirmDialogBuilder;
import com.mobinets.nep.vaadin.custom.ui.common.components.ComponentsUtil.BlockListLayout;
import com.mobinets.nep.vaadin.custom.ui.common.components.ComponentsUtil.CellAlignment;
import com.mobinets.nep.vaadin.custom.ui.common.components.ComponentsUtil.RowLayout;
import com.mobinets.nep.vaadin.custom.ui.common.components.layout.Panel;
import com.mobinets.nep.vaadin.custom.ui.filters.input.FilterInputFactory;
import com.mobinets.nep.vaadin.custom.ui.filters.input.text.StringFilterInput;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.mobinets.toolbox.ua.Action;
import com.mobinets.toolbox.ua.ActionFilter;
import com.mobinets.toolbox.ua.ActionGroup;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.PermissionItemType;
import com.mobinets.toolbox.ua.UaConstants;
import com.vaadin.flow.component.AbstractField.ComponentValueChangeEvent;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.board.Board;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.renderer.ComponentRenderer;

public class ActionFilterPanel extends AdminPageDetails implements HasI18nMessages{
	private static final long serialVersionUID = -1115388798297850026L;
	
	private final static String REMOVE_ACTION_TITLE = HasI18nMessages.translate("nep.user.admin.action.remove"); //$NON-NLS-1$
	static final String EDIT_ACTION_TITLE = HasI18nMessages.translate("nep.user.admin.action.edit"); //$NON-NLS-1$
	protected static final String REMOVE_CONFIRM_MESSAGE = HasI18nMessages.translate("nep.user.admin.action.remove.confirm"); //$NON-NLS-1$
	protected static final String REMOVE_SEL_CONFIRM_MESSAGE = HasI18nMessages.translate("nep.user.admin.action.remove.confirmRemove");
	protected static final String ENABLE_TITLE = HasI18nMessages.translate("nep.user.admin.action.enabled");
	private static final String ACTION_NAME_TITLE = HasI18nMessages.translate("nep.user.admin.action.name"); //$NON-NLS-1$
	private static final String WIDTH_PERC = "100%"; //$NON-NLS-1$
	private static final String HEIGHT_PERC = "99%";//$NON-NLS-1$
	protected final static String DELETE_CAPTION = HasI18nMessages.translate("nep.user.admin.actionCategory.delete.caption"); //$NON-NLS-1$
	protected final static String DELETE_CONFIRM = HasI18nMessages.translate("nep.user.admin.actionCategory.delete.confirm"); //$NON-NLS-1$
	protected final static String Search_CAPTION = HasI18nMessages.translate("nep.user.admin.action.search.caption");
	
	private static final String CHECKBOX_DATA_KEY = "CHECKBOX_DATA_KEY";
	private static final String ACTION_DATA_KEY = "ACTION_DATA_KEY";
	
	final ActionGroup m_actionCategory;
	Grid<Action> m_actionsTable;
	StringFilterInput searchBar;
	final Set<Object> filterParams = Collections.synchronizedSet(new HashSet<>());
	
	private Board board;
	
	public ActionFilterPanel(ActionGroup aGroupArg) {
		super();
		this.m_actionCategory = aGroupArg;
		board = new Board();
		init();
	}
	
	@Override
	protected void init() {
		addComponent(
		        RowLayout.build(true, true).withCaption("img/filter-24x24.png", instanceTranslate("nep.user.admin.action.filter")).withInput(buildDeleteCategoryButton(), CellAlignment.MIDDLE_RIGHT),
		        "7%");
		
		Div actionOnDiv = createTextComponent(instanceTranslate("nep.user.admin.action.on"),true);
		Div actionOfDiv = createTextComponent(instanceTranslate("nep.user.admin.action.for"),true);
		Div contentOnDiv = createComponent(buildPermissionItemsContent(), false);
		Div forOnDiv = createComponent(buildModuleItemsContent(), false);
		
		board.addRow(actionOnDiv, actionOfDiv);
		board.addRow(contentOnDiv, forOnDiv);
		
		addComponent(board);

		addComponent(Panel.buildVertical().withContent(buildTableFilterComponent(), "17%").withContent(buildMembersTable(), "83%"), "60%");
		
		//		bottomListChanged = new NEPEventListener() {
		//			@Override
		//			public void invoke(Object sender, NEPEventObject evt) {
		//				ToolBarEvent tEvent = (ToolBarEvent) evt.getProperty(NEPEventParameter.ToolBarEventType.name());
		//				if (ToolBarEvent.Action.equals(tEvent)) {
		//					m_actionsTable.setDataProvider(buildDataProvider());
		//				}
		//			}
		//		};
		//        addNepListener();
		addMainListener(this, UARightBottomChanged.class, e -> {
			NEPEventObject evt = e.getEventObject();
			ToolBarEvent tEvent = (ToolBarEvent) evt.getProperty(NEPEventParameter.ToolBarEventType.name());
			if(ToolBarEvent.Action.equals(tEvent))
			{
				m_actionsTable.setDataProvider(buildDataProvider());
			}
		});
		
	}
	
	private Component buildDeleteCategoryButton() {
		Button deleteBtn = new Button(DELETE_CAPTION, evt -> {
			
			ConfirmDialogBuilder
				.build(DELETE_CONFIRM)
				.header(DELETE_CAPTION)
				.ifConfirm(() -> {
					invokeDeleteActionCategoryAPI(m_actionCategory.getId());
					fireMainEvent(UALeftSideContentChanged.class, new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(), NEPEventParameter.ToolBarEventType, ToolBarEvent.Action));
				})
				.show();
				
//			ConfirmDialog.createQuestion().withCaption(DELETE_CAPTION).withIcon(VaadinIcon.QUESTION.create()).withMessage(DELETE_CONFIRM).withOkButton(new Runnable() {
//				@Override
//				public void run() {
//					invokeDeleteActionCategoryAPI(m_actionCategory.getId());
//					fireMainEvent(UALeftSideContentChanged.class, new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(), NEPEventParameter.ToolBarEventType, ToolBarEvent.Action));
//				}
//			}, ButtonOption.closeOnClick(true)).withCancelButton(ButtonOption.closeOnClick(true)).open();
		});
		deleteBtn.setEnabled(m_actionCategory.getGroupActionName().equalsIgnoreCase(UaConstants.NEW_RELEASE) ? false : true);
		deleteBtn.setIcon(new Image("img/delete.png", "")); //$NON-NLS-1$
		return deleteBtn;
	}
	
	private Component buildMembersTable() {
		m_actionsTable = new Grid<>();
		m_actionsTable.addColumn(Action::getActionName).setHeader(new Span(ACTION_NAME_TITLE) {{
	        getStyle().set("font-weight", "bold");
	    }}).setAutoWidth(true);
		
		// to move the icon to the center
        // To get a bold Header Row
		m_actionsTable.addColumn(new ComponentRenderer<>(this::buildEditImage)).setHeader(new Span(EDIT_ACTION_TITLE) {{
	        getStyle().set("font-weight", "bold");
	    }}).setAutoWidth(true).setTextAlign(ColumnTextAlign.CENTER);
		m_actionsTable.addColumn(new ComponentRenderer<>(this::buildRemoveImage)).setHeader(new Span(REMOVE_ACTION_TITLE) {{
	        getStyle().set("font-weight", "bold");
	    }}).setAutoWidth(true).setTextAlign(ColumnTextAlign.CENTER);
		m_actionsTable.addColumn(new ComponentRenderer<>(this::buildCheckBox)).setHeader(new Span(ENABLE_TITLE) {{
	        getStyle().set("font-weight", "bold");
	    }}).setAutoWidth(true).setTextAlign(ColumnTextAlign.CENTER);
		
		m_actionsTable.setDataProvider(buildDataProvider());
		m_actionsTable.setSizeFull();
		
		return m_actionsTable;
		
	}
	
	private Component buildTableFilterComponent() {
		final Image addImage = new Image("img/add.png", instanceTranslate("nep.user.admin.group.member.add")); //$NON-NLS-1$
		addImage.setEnabled(m_actionCategory.getGroupActionName().equalsIgnoreCase(UaConstants.NEW_RELEASE) ? false : true);
		addImage.addClickListener(e -> addMemberClickListener());
		searchBar = FilterInputFactory.newStringFilterInput();
		searchBar.setPlaceholder("Search For Action");
		searchBar.addValueChangeListener(e -> applyFilter(searchBar.getValue()));
		searchBar.setWidth("98%");
		return RowLayout.build(true, false).withInput(searchBar).withInput(addImage, CellAlignment.MIDDLE_RIGHT);
	}
	
	@SuppressWarnings("unchecked")
	private void applyFilter(String valueToSearch) {
		ListDataProvider<Action> dataProvider = (ListDataProvider<Action>) m_actionsTable.getDataProvider();
		dataProvider.clearFilters();
		
		if(valueToSearch != null)
			dataProvider.addFilter(action -> StringUtils.containsIgnoreCase(action.getActionName(), valueToSearch));
		
	}
	
	private Image buildEditImage(Action action) {
		final Image editImage = new Image("img/edit.png", instanceTranslate(EDIT_ACTION_TITLE)); //$NON-NLS-1$
		editImage.setText(instanceTranslate(EDIT_ACTION_TITLE));
		ComponentUtil.setData(editImage, ACTION_DATA_KEY, action.getId());
		editImage.addClickListener(e->editActionClickListener(e, action));
		return editImage;
	}
	
	private Image buildRemoveImage(Action action) {
		final Image removeImage = new Image("img/delete.png", REMOVE_ACTION_TITLE); //$NON-NLS-1$
		removeImage.setText(REMOVE_ACTION_TITLE);
		ComponentUtil.setData(removeImage, ACTION_DATA_KEY, action.getId());
		removeImage.addClickListener(event -> removeActionClickListener(event, m_actionCategory));
		return removeImage;
	}
	
	private Checkbox buildCheckBox(Action nextAction) {
		Checkbox chk = new Checkbox("", nextAction.isEnabled());
		chk.addValueChangeListener(evt -> {
			
			//	    		if(editMultiCheckBox)
			//	    			return;
			Boolean value = evt.getValue();
			try
			{
				String changedBy = SecurityUtils.getUsername();
				getUserAdminManager().editActionEnableStatus(nextAction.getId(), value, changedBy);
			}
			catch(UserAdminException e)
			{
				Notification.show(e.getMessage());
			}
			
		});
		return chk;
	}
	
	private void editActionClickListener(ClickEvent<Image> event ,Action action) {
		EditActionDialog editActionDialog  = new EditActionDialog(action, m_actionCategory);
		editActionDialog.open(); 
	}
	
	private void removeActionClickListener(ClickEvent<Image> event ,ActionGroup actionCategory) {
		com.vaadin.flow.component.confirmdialog.ConfirmDialog deleteDialog = new com.vaadin.flow.component.confirmdialog.ConfirmDialog();
		HorizontalLayout header = new HorizontalLayout(new H3(REMOVE_ACTION_TITLE) , VaadinIcon.QUESTION_CIRCLE_O.create());
		header.setAlignItems(Alignment.CENTER);
		deleteDialog.setHeader(header);
		Div info = new Div(new Text(REMOVE_SEL_CONFIRM_MESSAGE));
		deleteDialog.add(info);
		deleteDialog.setCancelable(true);
		
		deleteDialog.addConfirmListener(listener -> {
			String changedBy = SecurityUtils.getUsername();
			Set<String> actionIds = new HashSet<String> ();
			actionIds.add((String) ComponentUtil.getData(event.getSource(), ACTION_DATA_KEY));
			HasMainApplication.getCurrent().getUserAdminManager().removeActionsFromActionCategory(actionIds, actionCategory.getId(),changedBy);
			m_actionsTable.getDataProvider().refreshAll();
			HasMainApplication.getCurrent().fireEvent(UARightBottomChanged.class , new NEPEventObject(NEPEventID.USER_ADMIN_RIGHT_BOTTOM_CHANGED.name(), NEPEventParameter.ToolBarEventType.name(), ToolBarEvent.Action));
			deleteDialog.close();
		});
		deleteDialog.open();
	}
	
	private Component buildPermissionItemsContent() {
		List<Component> permissionItems = new ArrayList<>();
		for (PermissionItemType on : PermissionItemType.values())
		{
			Checkbox check = new Checkbox(on.toString());
			ComponentUtil.setData(check, CHECKBOX_DATA_KEY, on);
			check.addValueChangeListener(this::checkboxListener);
			permissionItems.add(check);
		}
		return BlockListLayout.build().withComponents(permissionItems);
	}
	
	private Component buildModuleItemsContent() {
		List<Component> moduleItems = new ArrayList<>();
		for (ModuleEnum m : ModuleEnum.values())
		{
			Checkbox check = new Checkbox(m.toString());
			ComponentUtil.setData(check, CHECKBOX_DATA_KEY, m);
			check.addValueChangeListener(this::checkboxListener);
			moduleItems.add(check);
		}
		return BlockListLayout.build().withComponents(moduleItems);
	}
	
	private void checkboxListener(ComponentValueChangeEvent<Checkbox, Boolean> evt) {
		Checkbox src = evt.getSource();
		Object data = ComponentUtil.getData(src, CHECKBOX_DATA_KEY);
		assert data != null;
		
		if(evt.getValue() == true)
		{
			filterParams.add(data);
		}
		else
		{
			filterParams.remove(data);
		}
		m_actionsTable.setDataProvider(buildDataProvider());
		applyFilter(searchBar.getValue());
		//    	String text = null;
		//    	if(data instanceof PermissionItemType){
		//    		PermissionItemType pit = (PermissionItemType)data;
		//    		text = pit.name();
		//    	}
		//    	else if(data instanceof ModuleEnum){
		//    		ModuleEnum me = (ModuleEnum)data;
		//    		text = me.name();
		//    	}
		//    	
		//    	
		//    	Notification.show(text + (evt.getValue() == false ? "unchecked" : "checked"), 2000, Position.MIDDLE);
	}
	
	private ListDataProvider<Action> buildDataProvider() {
		ActionFilter actionFilter = new ActionFilter(m_actionCategory);
		List<ModuleEnum> moduleEnums = new ArrayList<ModuleEnum>(7);
		List<PermissionItemType> pItems = new ArrayList<PermissionItemType>(4);
		filterParams.forEach(item -> {
			if(item instanceof ModuleEnum)
			{
				moduleEnums.add((ModuleEnum) item);
			}
			if(item instanceof PermissionItemType)
			{
				pItems.add((PermissionItemType) item);
			}
		});
		if(!moduleEnums.isEmpty())
		{
			actionFilter.setModuleEnum(moduleEnums);
		}
		if(!pItems.isEmpty())
		{
			actionFilter.setPermissionItemType(pItems);
		}
		
		return new ListDataProvider<>(getListOfActions(actionFilter));
	}
	
	private List<Action> getListOfActions(ActionFilter actionFilter) {
		
		List<Action> actionList = null;
		try
		{
			actionList = getUserAdminManager().getActions(actionFilter);
		}
		catch(UserAdminException e)
		{
			Notification.show(e.getMessage(), 2000, Position.MIDDLE);
		}
		
		if(actionList == null)
			actionList = new ArrayList<>();
		
		return actionList;
	}
	
	protected static void invokeDeleteActionCategoryAPI(final String actionCategoryId) {
		String changedBy = SecurityUtils.getUsername();
		HasMainApplication.getCurrent().getUserAdminManager().deleteActionCategory(actionCategoryId, changedBy);
	}
	
	private void addMemberClickListener() {
		AddActionToCategoryDialog addActionToCategoryDialog = new AddActionToCategoryDialog(m_actionCategory);
		addActionToCategoryDialog.open();
	}
	
	private Div createTextComponent(String text,Boolean withStyle) {
		Div div = new Div();
		if(withStyle)
			div.setClassName("my-Cell");
		else
			div.setClassName("my-Border");    	
		div.setText(text);
		div.getStyle().set("font-weight", "bold");
		div.getStyle().set("text-indent", "10px");
		return div;
	}
	
	private Div createComponent(Component component,Boolean withStyle) {
		Div div = new Div();
		if(withStyle)
			div.setClassName("my-Cell");
		else
			div.setClassName("my-Border");    	
		div.add(component);
		return div;
	}
}