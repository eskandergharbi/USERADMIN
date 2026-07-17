package com.mobinets.nep.ua.ui.admin.users;

import java.io.File;
import java.io.InputStream;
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
import com.mobinets.nep.vaadin.custom.ui.common.components.layout.DetailsDrawer;
import com.mobinets.nep.vaadin.custom.ui.common.components.layout.Panel;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserTypeEnum;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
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
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.server.StreamResource;

public class UserPanel extends AdminPageDetails implements HasI18nMessages {
	private static final long serialVersionUID = -1115388798297850026L;
	private static final Logger LOG = LoggerFactory.getLogger(UserPanel.class);

	private static final String DATA_TABLE_ID = "tableId";

	final User user;
	Image profileImage;
	DetailsDrawer detailsDrawer;

	Checkbox setAsCustomerAdmin = new Checkbox(instanceTranslate("nep.user.admin.user.set.as.customer.admin"));
	Grid<Group> groupTable;

	public UserPanel(User selectedUser) {
		super();
		this.user = selectedUser;
		init();
	}

	@Override
	protected void init() {

		addComponent(RowLayout.build(true, true).withCaption("img/user-32.png", user.getUsername()), "30px");

		addComponent(initDetails());

		addComponent(initGroups());

		addMainListener(this, UARightBottomChanged.class, e -> {
			NEPEventObject evt = e.getEventObject();
			ToolBarEvent tEvent = (ToolBarEvent) evt.getProperty(NEPEventParameter.ToolBarEventType.name());
			if (ToolBarEvent.User.equals(tEvent)) {
				groupTable.setDataProvider(buildDataSource());
			}
		});
	}

	private Component initDetails() {

		ButtonLayout buttonLayout = ButtonLayout.build().withButton(buildDeleteUserButton())
				.withButton(buildPermissionUserButton()).withButton(buildEditUserButton())
				.withCheckbox(this::buildSetAsCustomerAdmin, isGlobalAdminOrAdminManagerLoggedIn());

		Span userNameSpan = new Span(instanceTranslate("nep.user.admin.user.username") + ":  ");
		userNameSpan.getStyle().set("font-weight", "bold");

		Span firstNameSpan = new Span(instanceTranslate("nep.user.admin.user.first.name") + ":  ");
		firstNameSpan.getStyle().set("font-weight", "bold");

		Span lastNameSpan = new Span(instanceTranslate("nep.user.admin.user.last.name") + ":  ");
		lastNameSpan.getStyle().set("font-weight", "bold");

		Span emailSpan = new Span(instanceTranslate("nep.user.admin.user.email") + ":  ");
		emailSpan.getStyle().set("font-weight", "bold");

		VerticalLayout spanVl = new VerticalLayout(userNameSpan, firstNameSpan, lastNameSpan, emailSpan);
		spanVl.setWidth("194px");
		spanVl.getStyle().set("padding-right", "0px");
		
		Span userName = new Span(user.getUsername());

		Span firstName = new Span(user.getUserInformation() != null ? user.getUserInformation().getFirstName() : "");

		Span lastName = new Span(user.getUserInformation() != null ? user.getUserInformation().getLastName() : "");

		Span email = new Span(user.getUserInformation() != null ? user.getUserInformation().getEmail() : "");

		VerticalLayout verticalLayout = new VerticalLayout(userName, firstName, lastName, email);
		verticalLayout.getStyle().set("padding-left", "0px");
		verticalLayout.getStyle().set("margin-left", "0px");
		
		HorizontalLayout layout = new HorizontalLayout(spanVl, verticalLayout);
		
		Span details = new Span(instanceTranslate("nep.user.admin.user.details"));
		details.getStyle().set("font-weight", "bold");

		HorizontalLayout horizontalButton = new HorizontalLayout(buttonLayout);
		horizontalButton.getStyle().set("margin-inline-start", "auto");
		
		Panel content = Panel.buildHorizontal().withCaptionContent(details).withContent(buildUserProfileImage())
				.withContent(layout).withContent(horizontalButton);

		Div div = new Div();
		div.add(content);
		div.setWidthFull();
		
		return div;
	}

	private Checkbox buildSetAsCustomerAdmin() {
		try {
			User usr = getUserAdminManager().getUserByName(user.getUsername());
			if (usr != null) {
				if (usr.getUserType() == UserTypeEnum.CUSTOMER_ADMIN) {
					setAsCustomerAdmin.setValue(true);
				} else {
					setAsCustomerAdmin.setValue(false);
				}
			}
		} catch (UserAdminException e) {
			e.printStackTrace();
		}

		setAsCustomerAdmin.addValueChangeListener(event -> check());
		return setAsCustomerAdmin;
	}

	private Button buildDeleteUserButton() {
		Button deleteBtn = new Button(instanceTranslate("nep.user.admin.user.delete"), evt -> {

			ConfirmDialogBuilder.build(instanceTranslate("nep.user.admin.user.delete.confirm") + user.getUsername())
					.header("Delete").ifConfirm(() -> {
						delete();
						fireMainEvent(UALeftSideContentChanged.class,
								new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(),
										NEPEventParameter.ToolBarEventType, ToolBarEvent.User));
					}).show();

//			ConfirmDialog.createQuestion()
//				.withCaption("Delete")
//				.withIcon(VaadinIcon.QUESTION.create())
//				.withMessage(instanceTranslate("nep.user.admin.user.delete.confirm") + user.getUsername())
//				.withOkButton(new Runnable() {
//					public void run() {
//						delete();
//						fireMainEvent(UALeftSideContentChanged.class , new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(), NEPEventParameter.ToolBarEventType, ToolBarEvent.User));
//					}
//				} , ButtonOption.closeOnClick(true))
//				.withCancelButton(ButtonOption.closeOnClick(true))
//				.open();

			// MessageBox.showPlain(Icon.QUESTION, "Delete",
			// instanceTranslate("nep.user.admin.user.delete.confirm") +
			// user.getUsername(),new MessageBoxListener() {
			// @Override
			// public void buttonClicked(ButtonId buttonId) {
			// if(ButtonId.YES.equals(buttonId))
			// {
			// delete();
			// fireEvent(new
			// NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(),
			// NEPEventParameter.ToolBarEventType, ToolBarEvent.User));
			// }
			// }
			// }, ButtonId.YES, ButtonId.NO);
		});
		deleteBtn.setIcon(new Image("img/delete.png", ""));
		// deleteBtn.setWidth("125px");
		if (isActionButtonEnabled()) {
			deleteBtn.setEnabled(false);
		}

		if (isActionButtonEnabled()) {
			deleteBtn.setEnabled(false);
		}
		return deleteBtn;
	}

	private Button buildPermissionUserButton() {
		Button permission = new Button(instanceTranslate("nep.user.admin.user.permissions"), evt -> {

			if (isActionButtonEnabled()) {
				try {
					User user2 = getUserAdminManager().getUserByName(user.getUsername());
					if (user2 == null) {
						user.setPassword("!@#$%^&*");
						user.setEnable(1);
						user.setUserType(UserTypeEnum.REGULAR_USER);
						getUserAdminManager().createUser(user, null);

					} else {
						user2.setUserInformation(user.getUserInformation());
						getUserAdminManager().editUser(user2, null);
					}

					(new PermissionRuleWindow(getUserAdminManager().getUserByName(user.getUsername()))).show();
				} catch (UserAdminException e) {
					e.printStackTrace();
				}

			} else {
				(new PermissionRuleWindow(user)).show();
			}
//		ConfirmDialog.createInfo()
//		.withCaption("Permission")
//		.withIcon(VaadinIcon.INFO.create())
//		.withMessage("Permission button")
//		.withOkButton(ButtonOption.closeOnClick(true))
//		.open();

		});
		permission.setIcon(new Image("img/permisison_16x16.png", ""));
		// permission.setWidth("125px");
		return permission;

	}

	private Button buildEditUserButton() {
		Button editUser = new Button(instanceTranslate("nep.user.admin.user.edit"), evt -> {

			// UI.getCurrent().addWindow(new EditUserWindow(user));
//			ConfirmDialog.createInfo()
//			.withCaption("Edit")
//			.withIcon(VaadinIcon.INFO.create())
//			.withMessage("Edit button")
//			.withOkButton(ButtonOption.closeOnClick(true))
//			.open();
			EditUserWindow editUserDialog = new EditUserWindow(user);
			editUserDialog.open();
		});
		editUser.setIcon(new Image("img/edit.jpg", ""));
//		editUser.setWidth("125px");
		if (isActionButtonEnabled()) {
			editUser.setEnabled(false);
		}

		return editUser;
	}

	private Image buildUserProfileImage() {
		File imageFile = readImageFile();

		if (imageFile != null)
			this.profileImage = new Image(getStreamResourceFile(imageFile), "");
		else
			this.profileImage = new Image("img/user-50.png", "");

		this.profileImage.setAlt(user.getUsername());
		this.profileImage.setText(null);
//		this.profileImage.setImmediate(true);
		this.profileImage.setWidth("175px");
		this.profileImage.setHeight("215px");
		return this.profileImage;
	}

	private Component initGroups() {
		Span groups = new Span(instanceTranslate("nep.user.admin.user.groups"));
		groups.getStyle().set("font-weight", "bold");

		Panel content = Panel.buildVertical().withCaptionContent(groups).withContent(buildGroupTableToolbar(), "30px")
				.withContent(buildGroupTable());
		return content;
	}

	private Component buildGroupTableToolbar() {

		// add button
		Image add = new Image("img/add.png", instanceTranslate("nep.user.admin.user.group.add"));
		add.setText(instanceTranslate("nep.user.admin.user.group.add"));
		if (isActionButtonEnabled()) {
			add.setEnabled(false);
		}
		add.addClickListener(this::addAddGroupClickListener);

		if (isActionButtonEnabled()) {
			add.setEnabled(false);
		}

//		return TableToolbarLayout.build().withInput(add);
		return RowLayout.build().withInput(add, CellAlignment.MIDDLE_RIGHT);
	}

	private Component buildGroupTable() {
		groupTable = new Grid<>();
		groupTable.addColumn(Group::getGroupName).setHeader(new Span(instanceTranslate("nep.user.admin.user.group.name")) {{
	        getStyle().set("font-weight", "bold");
	    }});

		groupTable.addColumn(new ComponentRenderer<>/*(this::buildRemoveGroupRow)*/(this::buildRemoveIcon))
				.setHeader(new Span(instanceTranslate("nep.user.admin.user.group.remove")) {{
			        getStyle().set("font-weight", "bold");
			    }}).setTextAlign(ColumnTextAlign.CENTER);

		groupTable.setDataProvider(buildDataSource());
		groupTable.setSizeFull();
		return groupTable;
	}

	private ListDataProvider<Group> buildDataSource() {

		List<Group> groupList = null;
		try {
			groupList = getUserAdminManager().getUserGroups(user.getId());
		} catch (UserAdminException e) {
			Notification.show(e.getMessage(), 2000, Position.MIDDLE);
		}

		if (groupList == null)
			groupList = new ArrayList<Group>();

		return new ListDataProvider<>(groupList);
	}

	private Image buildRemoveGroupRow(Group group) {
		Image removeB = new Image("img/delete.png", instanceTranslate("nep.user.admin.user.group.remove"));
		removeB.addClickListener(this::addRemoveGroupClickListener);
		ComponentUtil.setData(removeB, DATA_TABLE_ID, group.getId());
		if (group.isDeduced()) {
			removeB.setEnabled(false);
		}
		if (isActionButtonEnabled()) {
			removeB.setEnabled(false);
		}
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

	private File readImageFile() {
		File file = null;
		if (user.getUserInformation() != null && user.getUserInformation().getFilepath() != null) {
			file = new File(user.getUserInformation().getFilepath());
			if (file.exists())
				return file;
		}
		return null;
	}

	private InputStream readImageStream(File file) {
		try {
			if (user.getUserInformation() != null && user.getUserInformation().getFilepath() != null) {
				file = new File(user.getUserInformation().getFilepath());
				if (file.exists()) {
				}
			}
		} catch (Exception e) {
			LOG.error(e.getMessage(), e);
		}
		return null;
	}

	private StreamResource getStreamResourceFile(File file) {
		assert file != null;

		return new StreamResource(file.toString(), () -> readImageStream(file));
	}

	private void check() {
		String changedBy = SecurityUtils.getUsername();
		if (setAsCustomerAdmin.getValue() == true) {
			try {
				User us = getUserAdminManager().getUserByName(user.getUsername());
				if (isActionButtonEnabled()) {
					createOrEditUser(us);
				} else {
					us.setUserInformation(user.getUserInformation());
					us.setUserType(UserTypeEnum.CUSTOMER_ADMIN);
					us.setPassword(null);
					getUserAdminManager().editUser(us, null);
				}
				getUserAdminManager().saveAsCustomerAdmin(us, changedBy);
			} catch (UserAdminException e) {
				e.printStackTrace();
			}
			Notification.show("The user type changed to Customer-Admin", 2000, Position.MIDDLE)
					.addThemeVariants(NotificationVariant.LUMO_CONTRAST);

		} else {
			try {
				getUserAdminManager().saveAsRegularUser(user, changedBy);
			} catch (UserAdminException e) {
				e.printStackTrace();
			}

			Notification.show("The user type changed to Regular-User", 2000, Position.MIDDLE)
					.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
		}

	}

	private void createOrEditUser(User u) {
		try {
			u = getUserAdminManager().getUserByName(user.getUsername());
			if (u == null) {
				user.setPassword("!@#$%^&*");
				user.setEnable(1);
				user.setUserType(UserTypeEnum.CUSTOMER_ADMIN);
				getUserAdminManager().createUser(user, null);

			} else {
				u.setUserInformation(user.getUserInformation());
				u.setUserType(UserTypeEnum.CUSTOMER_ADMIN);
				u.setPassword(null);
				getUserAdminManager().editUser(u, null);
			}

		} catch (UserAdminException e) {
			e.printStackTrace();
		}
	}

	private void addRemoveGroupClickListener(ClickEvent<Image> event) {
		com.vaadin.flow.component.confirmdialog.ConfirmDialog deleteDialog = new com.vaadin.flow.component.confirmdialog.ConfirmDialog();
		HorizontalLayout header = new HorizontalLayout(new H3("Remove "), VaadinIcon.QUESTION_CIRCLE_O.create());
		header.setAlignItems(Alignment.CENTER);
		header.setPadding(false);
		deleteDialog.setHeader(header);
		Div info = new Div(new Text(instanceTranslate("nep.user.admin.user.remove.group.confirm")));
		deleteDialog.add(info);
		deleteDialog.setCancelable(true);

		deleteDialog.addConfirmListener(listener -> {
			String changedBy = SecurityUtils.getUsername();
			String itemId = (String) ComponentUtil.getData(event.getSource(), DATA_TABLE_ID);
			HasMainApplication.getCurrent().getUserAdminManager().removeUserFromGroup(user.getId(), itemId, changedBy);
			groupTable.getDataProvider().refreshAll();
			HasMainApplication.getCurrent().fireEvent(UARightBottomChanged.class,
					new NEPEventObject(NEPEventID.USER_ADMIN_RIGHT_BOTTOM_CHANGED.name(),
							NEPEventParameter.ToolBarEventType.name(), ToolBarEvent.User));

			deleteDialog.close();
		});

		deleteDialog.open();
	}

	private void addAddGroupClickListener(ClickEvent<Image> event) {
		AddGroupToUserDialog addGroupToUserDialog = new AddGroupToUserDialog(user);
		addGroupToUserDialog.open();
	}

	protected void delete() {
		String changedBy = SecurityUtils.getUsername();
		getUserAdminManager().deleteUser(user, changedBy);
		Notification.show("User : " + user.getId() + " Succefully deleted.", 3000, Position.BOTTOM_END)
				.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
	}

}