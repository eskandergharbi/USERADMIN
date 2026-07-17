package com.mobinets.nep.ua.ui.admin.groups;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.ui.MainApplication.UALeftSideContentChanged;
import com.mobinets.nep.ua.ui.MainApplication.UARightBottomChanged;
import com.mobinets.nep.ua.ui.admin.AdminPageDetails;
import com.mobinets.nep.ua.ui.admin.permission.PermissionRuleWindow;
import com.mobinets.nep.ua.ui.event.NEPEventID;
import com.mobinets.nep.ua.ui.event.NEPEventParameter;
import com.mobinets.nep.ua.ui.event.ToolBarEvent;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.nep.ua.ui.util.ConfirmDialogBuilder;
import com.mobinets.nep.vaadin.custom.ui.common.components.ComponentsUtil.ButtonLayout;
import com.mobinets.nep.vaadin.custom.ui.common.components.ComponentsUtil.CellAlignment;
import com.mobinets.nep.vaadin.custom.ui.common.components.ComponentsUtil.RowLayout;
import com.mobinets.nep.vaadin.custom.ui.common.components.layout.Panel;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.User;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.renderer.ComponentRenderer;

public class GroupPanel extends AdminPageDetails implements HasI18nMessages {
	private static final long serialVersionUID = -1115388798297850026L;
	private static final Logger log = LoggerFactory.getLogger(GroupPanel.class);
	private static final String DATA_TABLE_ID = "tableId";
	final Group group;
	Grid<User> membersTable;

	public GroupPanel(Group groupArg) {
		super();
		this.group = groupArg;
		init();
	}

	@Override
	protected void init() {

		addComponent(RowLayout.build(true, true).withCaption("img/group-32.png", group.getGroupName()), "30px");

		addComponent(initDetails());

		addComponent(initMembers());

		addMainListener(this, UARightBottomChanged.class, e -> {
			NEPEventObject evt = e.getEventObject();
			ToolBarEvent tEvent = (ToolBarEvent) evt.getProperty(NEPEventParameter.ToolBarEventType.name());
			if (ToolBarEvent.Group.equals(tEvent))
				membersTable.setDataProvider(buildDataSource());
		});
	}

	private Component initDetails() {

		ButtonLayout buttonLayout = ButtonLayout.build().withButton(buildDetailsDeleteButton())
				.withButton(buildDetailsPermissionButton());
		
		Span groupNameSpan = new Span(instanceTranslate("nep.user.admin.group.name") + ": ");
		groupNameSpan.getStyle().set("font-weight", "bold");
		
		Span contentName = new Span(group.getGroupName());
		
		HorizontalLayout groupNameLayout = new HorizontalLayout();
		groupNameLayout.add(groupNameSpan, contentName);
		groupNameLayout.getStyle().set("margin-inline-end", "auto");
		
		HorizontalLayout horizontalLayout = new HorizontalLayout(buttonLayout);
		horizontalLayout.getStyle().set("margin-inline-start", "auto");
		
		Span details = new Span(instanceTranslate("nep.user.admin.user.details"));
		details.getStyle().set("font-weight", "bold");

		Panel content = Panel.buildHorizontal().withCaptionContent(details).withContent(groupNameLayout)
				.withContent(horizontalLayout);

		Div div = new Div();
		div.add(content);
		div.setWidthFull();
		
		return div;
	}

	private Button buildDetailsDeleteButton() {

		Button deleteBtn = new Button(instanceTranslate("nep.user.admin.group.delete"), evt -> //$NON-NLS-1$
		{

			ConfirmDialogBuilder.build(instanceTranslate("nep.user.admin.group.delete.confirm") + group.getGroupName())
					.header("Delete").ifConfirm(() -> {
						delete();
						fireMainEvent(UALeftSideContentChanged.class,
								new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(),
										NEPEventParameter.ToolBarEventType, ToolBarEvent.Group));
					}).show();

//			ConfirmDialog.createQuestion()
//			.withCaption("Delete")
//			.withIcon(VaadinIcon.QUESTION.create())
//			.withMessage(instanceTranslate("nep.user.admin.group.delete.confirm") + group.getGroupName())
//			.withOkButton(new Runnable() {
//				public void run() {
//					delete();
//					fireMainEvent(UALeftSideContentChanged.class , new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(), NEPEventParameter.ToolBarEventType, ToolBarEvent.Group));
//				}
//			} , ButtonOption.closeOnClick(true))
//			.withCancelButton(ButtonOption.closeOnClick(true))
//			.open();
		});
		deleteBtn.setIcon(new Image("img/delete.png", "")); //$NON-NLS-1$

		if (isActionButtonEnabled()) {
			deleteBtn.setEnabled(false);
		}

		return deleteBtn;
	}

	private Button buildDetailsPermissionButton() {
		Button permission = new Button(instanceTranslate("nep.user.admin.user.permissions"), evt -> //$NON-NLS-1$
		{
			if (isActionButtonEnabled()) {
				Group g = getUserAdminManager().getGroupByName(group.getGroupName());
				if (g != null) {
					(new PermissionRuleWindow(g)).show();
				} else {
					if (!getUserAdminManager().getisGroupExist(group.getGroupName())) {
						try {
							String changedBy = SecurityUtils.getUsername();
							getUserAdminManager().createGroup(group, changedBy);
							log.info(instanceTranslate("nep.user.admin.group.created.successfully"));
						} catch (UserAdminException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						(new PermissionRuleWindow(getUserAdminManager().getGroupByName(group.getGroupName()))).show();
					} else {
						Notification.show("Group with name " + group.getGroupName() + " already exist");
					}
				}
			} else {
				(new PermissionRuleWindow(group)).show();
			}

		});
		permission.setIcon(new Image("img/permisison_16x16.png", "")); //$NON-NLS-1$
		return permission;
	}

	private Component initMembers() {
		
		Span members = new Span(instanceTranslate("nep.user.admin.group.members"));
		members.getStyle().set("font-weight", "bold");
		
		Panel content = Panel.buildVertical().withCaptionContent(members)
				.withContent(buildMemberTableToolbar(), "30px").withContent(buildMembersTable());

		return content;
	}

	private Component buildMemberTableToolbar() {

		// add button
		Image add = new Image("img/add.png", instanceTranslate("nep.user.admin.group.member.add"));
		add.setText(instanceTranslate("nep.user.admin.group.member.add"));
		if (isActionButtonEnabled()) {
			add.setEnabled(false);
		}
		add.addClickListener(this::addAddMembersClickListener);

//		return TableToolbarLayout.build().withInput(add);
		return RowLayout.build().withInput(add, CellAlignment.MIDDLE_RIGHT);

	}

	private Component buildMembersTable() {
		membersTable = new Grid<User>();
		membersTable.addColumn(User::getUsername).setHeader(new Span(instanceTranslate("nep.user.admin.group.username")) {{
	        getStyle().set("font-weight", "bold");
	    }});
		
		// add the Column Text Align to move the content to the right
        // To get a bold Header Row
		membersTable.addColumn(new ComponentRenderer<>/*(this::buildRemoveGroupRow)*/(this::buildRemoveIcon))
				.setHeader(new Span(instanceTranslate("nep.user.admin.group.member.remove")) {{
			        getStyle().set("font-weight", "bold");
			    }}).setTextAlign(ColumnTextAlign.CENTER);

		membersTable.setDataProvider(buildDataSource());
		membersTable.setSizeFull();
		return membersTable;

	}

	private Image buildRemoveGroupRow(User user) {
		Image removeB = new Image("img/delete.png", "nep.user.admin.group.member.remove"); //$NON-NLS-1$
		removeB.setText(instanceTranslate("nep.user.admin.group.member.remove")); //$NON-NLS-1$
		ComponentUtil.setData(removeB, DATA_TABLE_ID, user.getId());
		if (user.isDeduced()) {
			removeB.setEnabled(false);
		}
		if (isActionButtonEnabled()) {
			removeB.setEnabled(false);
		}
		removeB.addClickListener(this::addRemoveMembersClickListener); // 0 to remove row
		return removeB;
	}
	
	private Button buildRemoveIcon() {
		Button close = new Button(VaadinIcon.CLOSE.create());
		close.setEnabled(false);
		close.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		return close;
	}
	
	private Image buildNewImage(User user) {
		return new Image();
	}

	private ListDataProvider<User> buildDataSource() {

		List<User> userList = null;
		try {
			userList = getUserAdminManager().getGroupUsers(group.getId());
		} catch (UserAdminException e) {
			Notification.show(e.getMessage(), 2000, Position.MIDDLE);
		}

		if (userList == null)
			userList = new ArrayList<User>();

		return new ListDataProvider<>(userList);
	}

	private void addAddMembersClickListener(ClickEvent<Image> event) {
		AssingUsersToGroupDialog assingUsersToGroupDialog = new AssingUsersToGroupDialog(group);
		assingUsersToGroupDialog.open();
	}

	private void addRemoveMembersClickListener(ClickEvent<Image> event) {
		com.vaadin.flow.component.confirmdialog.ConfirmDialog deleteDialog = new com.vaadin.flow.component.confirmdialog.ConfirmDialog();

		HorizontalLayout header = new HorizontalLayout(new H3("Remove "), VaadinIcon.QUESTION_CIRCLE_O.create());
		header.setAlignItems(Alignment.CENTER);
		deleteDialog.setHeader(header);
		Div info = new Div(new Text(instanceTranslate("nep.user.admin.group.remove.user.confirm")));
		deleteDialog.add(info);
		deleteDialog.setCancelable(true);

		deleteDialog.addConfirmListener(listener -> {
			String changedBy = SecurityUtils.getUsername();
			String itemId = (String) ComponentUtil.getData(event.getSource(), DATA_TABLE_ID);
			HasMainApplication.getCurrent().getUserAdminManager().removeUserFromGroup(itemId, group.getId(), changedBy);
			membersTable.getDataProvider().refreshAll();
			HasMainApplication.getCurrent().fireEvent(UARightBottomChanged.class,
					new NEPEventObject(NEPEventID.USER_ADMIN_RIGHT_BOTTOM_CHANGED.name(),
							NEPEventParameter.ToolBarEventType.name(), ToolBarEvent.Group));

			deleteDialog.close();
		});

		deleteDialog.open();
	}

	protected void delete() {
		String changedBy = SecurityUtils.getUsername();
		HasMainApplication.getCurrent().getUserAdminManager().deleteGroup(group, changedBy);
		Notification.show("Group : " + group.getId() + " Succefully deleted.", 3000, Position.BOTTOM_END)
				.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
	}

}
