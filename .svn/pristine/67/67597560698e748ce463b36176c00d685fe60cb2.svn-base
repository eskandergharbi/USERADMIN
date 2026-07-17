package com.mobinets.nep.ua.ui.admin.users;

import java.util.HashMap;
import java.util.List;

import com.mobinets.nep.ua.ui.Images;
import com.mobinets.nep.ua.ui.MainApplication.UALeftSideContentChanged;
import com.mobinets.nep.ua.ui.event.NEPEventID;
import com.mobinets.nep.ua.ui.event.NEPEventParameter;
import com.mobinets.nep.ua.ui.event.ToolBarEvent;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserAdditionalInfo;
import com.mobinets.toolbox.ua.UserAdditionalInfoField;
import com.mobinets.toolbox.ua.UserInformation;
import com.mobinets.toolbox.ua.UserTypeEnum;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.Result;
import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.data.binder.Validator;
import com.vaadin.flow.data.binder.ValueContext;
import com.vaadin.flow.data.converter.Converter;
import com.vaadin.flow.data.validator.EmailValidator;

public class EditUserWindow extends ConfirmDialog implements HasI18nMessages {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8216410857551452420L;

	User bean;
	List<UserAdditionalInfo> additionalInfo;
	Button save;
	boolean isCustomer = false;

	public EditUserWindow() {
		super();
		bean = new User(null, "", "", 0, null, null, null, new HashMap<UserAdditionalInfoField, UserAdditionalInfo>()); //$NON-NLS-1$ //$NON-NLS-2$
		bean.setUserInformation(new UserInformation(null, "", "", "", "", "")); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
		init();
		
		// to get a clear dialog
		setWidth("500px");
	}

	public EditUserWindow(boolean isCustomer) {
		super();
		this.isCustomer = isCustomer;
		bean = new User(null, "", "", 0, null, null, null, new HashMap<UserAdditionalInfoField, UserAdditionalInfo>()); //$NON-NLS-1$ //$NON-NLS-2$
		bean.setUserInformation(new UserInformation(null, "", "", "", "", "")); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
		bean.setUserType(UserTypeEnum.CUSTOMER_ADMIN);
		init();
		
		// to get a clear dialog
		setWidth("500px");
	}

	public EditUserWindow(User user) {
		super();
		bean = user;
		if (user.getUserInformation() == null)
			bean.setUserInformation(new UserInformation(null, "", "", "", "", "")); //$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$ //$NON-NLS-4$ //$NON-NLS-5$
		init();

		// to get a clear dialog
		setWidth("500px");
	}

	@SuppressWarnings({ "serial", "unused" })
	private void init() {
		Button additionalInfoButton = new Button(instanceTranslate("nep.user.admin.user.showadditionalinfo"));
		
		// Changing the Vertical Layout to Horizontal layout
		// Vertically center image and text elements within the header to improve visual consistency.
		
		HorizontalLayout headLayout = new HorizontalLayout();
		H4 header = new H4(bean.getId() == null ? instanceTranslate("nep.user.admin.user.create")
				: instanceTranslate("nep.user.admin.user.update"));
		Image userIcon = Images.GROUP_16.create();
		headLayout.getStyle().set("height", "0px");
		headLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		headLayout.add(userIcon, header);
		
		FormLayout formLayout = new FormLayout();

		final Binder<User> binder = new Binder<User>(User.class);
		binder.setBean(bean);
		TextField username = new TextField(instanceTranslate("nep.user.admin.user.username"));
		PasswordField password = new PasswordField(instanceTranslate("nep.user.admin.user.password"));
		PasswordField password1 = new PasswordField(instanceTranslate("nep.user.admin.user.confirm.password"));

		binder.forField(username).bind(User::getUsername, User::setUsername);
		if (bean.getId() == null) { // new user
			username.setRequired(true);
			username.setRequiredIndicatorVisible(true);
			password.setRequired(true);
			password.setRequiredIndicatorVisible(true);
			password1.setRequired(true);
			password1.setRequiredIndicatorVisible(true);

			binder.forField(username).withValidator((Validator<String>) (value, context) -> {
				if ((value.isEmpty() && password.getValue().isEmpty())
						|| (value == null && password.getValue() == null))
					return ValidationResult.ok();
				if (value.length() < 2) {
					return ValidationResult.error(instanceTranslate("nep.user.admin.user.username.required"));
				}
				return ValidationResult.ok();
			}).bind(User::getUsername, User::setUsername);
		} else {
			// old user (update action)
			username.setReadOnly(true);
			password.setRequired(false);
			password1.setRequired(false);
		}
		
		username.getStyle().set("padding-top", "8px");
		formLayout.add(username);

		Binder.Binding<User, String> passBinding = binder.forField(password)
				.withValidator((Validator<String>) (value, context) -> {
					if ((value.isEmpty() && password.getValue().isEmpty())
							|| (value == null && password.getValue() == null))
						return ValidationResult.ok();
					if (value.length() < 6 || !value.matches("(.)*(\\d)(.)*")) {
						return ValidationResult
								.error("Password must be at least 6 characters long and contain at least one number");
					}
					return ValidationResult.ok();
				}).bind(User::getPassword, User::setPassword);

		password.setValue("");

		password.addValueChangeListener(listener -> {
			password1.clear();
			Binder.Binding<User, String> confirmPassBinding = binder.forField(password1)
					.withValidator((Validator<String>) (value, context) -> {
						if ((value.isEmpty() && password.getValue().isEmpty())
								|| (value == null && password.getValue() == null))
							return ValidationResult.ok();
						if (value.compareTo(password.getValue()) != 0) {
							return ValidationResult.error(instanceTranslate("nep.user.admin.user.password.mismatch"));
						}
						return ValidationResult.ok();
					}).bind(User::getPassword, User::setPassword);
		});

		password1.setValue("");

		// Set password field top padding to 0px to align it flush with the element above.
		password.getStyle().set("padding-top", "0px");
		
		// Set password field top padding to 0px to align it flush with the element above.
		password1.getStyle().set("padding-top", "0px");
		
		formLayout.add(password);
		formLayout.add(password1);

		Checkbox enable = new Checkbox(instanceTranslate("nep.user.admin.user.enabled"));
		binder.forField(enable).withConverter(new Converter<Boolean, Integer>() {
			@Override
			public Result<Integer> convertToModel(Boolean value, ValueContext context) {
				if (value.booleanValue()) {
					return Result.ok(1);
				}
				return Result.ok(0);
			}

			@Override
			public Boolean convertToPresentation(Integer value, ValueContext context) {
				if (value.intValue() == 1) {
					return Boolean.TRUE;
				}
				return Boolean.FALSE;
			}
		}).bind(User::getEnable, User::setEnable);
		formLayout.add(enable);

		// User Information
		final Binder<UserInformation> userInformationBinder = new Binder<UserInformation>(UserInformation.class);
		UserInformation currentUserInfo = bean.getUserInformation();
		userInformationBinder.setBean(currentUserInfo);

		TextField firstName = new TextField(instanceTranslate("nep.user.admin.user.firstName"));
		userInformationBinder.forField(firstName).bind(UserInformation::getFirstName, UserInformation::setFirstName);
		
		// Set password field top padding to 0px to align it flush with the element above.
		firstName.getStyle().set("padding-top", "0px");
		formLayout.add(firstName);

		TextField lastName = new TextField(instanceTranslate("nep.user.admin.user.lastName"));
		userInformationBinder.forField(lastName).bind(UserInformation::getLastName, UserInformation::setLastName);
		
		lastName.getStyle().set("padding-top", "0px");
		formLayout.add(lastName);

		EmailField email = new EmailField(instanceTranslate("nep.user.admin.user.email"));
		userInformationBinder.forField(email)
				.withValidator(new EmailValidator(instanceTranslate("nep.user.admin.user.wrong.email")))
				.bind(UserInformation::getEmail, UserInformation::setEmail);
		
		// Set password field top padding to 0px to align it flush with the element above.
		email.getStyle().set("padding-top", "0px");
		formLayout.add(email);

		TextField tel = new TextField(instanceTranslate("nep.user.admin.user.tel"));
		userInformationBinder.forField(tel).bind(UserInformation::getTel, UserInformation::setTel);
		
		// Set password field top padding to 0px to align it flush with the element above.
		tel.getStyle().set("padding-top", "0px");
		formLayout.add(tel);

		TextField address = new TextField(instanceTranslate("nep.user.admin.user.address"));
		userInformationBinder.forField(address).bind(UserInformation::getAddress, UserInformation::setAddress);
		
		// Set password field top padding to 0px to align it flush with the element above.
		address.getStyle().set("padding-top", "0px");
		formLayout.add(address);

		final List<UserAdditionalInfoField> listOfFields = HasMainApplication.getCurrent().getUserAdminManager()
				.getAllAdditionalInfoFields();
		if (listOfFields != null && !listOfFields.isEmpty()) {
			additionalInfoButton.setVisible(true);
			additionalInfoButton.addClickListener(listener -> {
				UserAdditionalInformationDialog additionalInfoFieldDialog = new UserAdditionalInformationDialog(
						listOfFields, bean.getId(), this);
				additionalInfoFieldDialog.open();
			});
		}
		setCancelable(true);
		setCancelText(instanceTranslate("nep.user.admin.user.cancel"));
		addCancelListener(event -> this.close());

		save = new Button(bean.getId() == null ? instanceTranslate("nep.user.admin.user.submit.create")
				: instanceTranslate("nep.user.admin.user.submit.update"));
		save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		setConfirmButton(save);
		save.setEnabled(bean.getId() == null ? false : true);

		save.addClickListener(event -> {
			if (binder.isValid()) {
				try {
					binder.writeBean(bean);
					String changedBy = SecurityUtils.getUsername();
					if (!HasMainApplication.getCurrent().getUserAdminManager().getisUserExist(bean.getUsername())
							&& bean.getId() == null) {

						if (!password1.isInvalid()) {
							if (bean.getId() == null) {
								if (isCustomer) {
									HasMainApplication.getCurrent().getUserAdminManager().createCustomerAdminUser(bean,
											changedBy);
								} else {
									HasMainApplication.getCurrent().getUserAdminManager().createUser(bean, changedBy);
								}
							} else
								HasMainApplication.getCurrent().getUserAdminManager().editUser(bean, changedBy);

							if (additionalInfo != null && !additionalInfo.isEmpty()) {
								HasMainApplication.getCurrent().getUserAdminManager()
										.saveAdditionalInfos(additionalInfo, bean.getUsername(), changedBy);
							}

							HasMainApplication.getCurrent().fireEvent(UALeftSideContentChanged.class,
									new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(),
											NEPEventParameter.ToolBarEventType, ToolBarEvent.User,
											NEPEventParameter.ObjectToSelect, bean));
							Notification
									.show(bean.getId() == null
											? instanceTranslate("nep.user.admin.user.created.successfully")
											: instanceTranslate("nep.user.admin.user.updated.successfully"))
									.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
							EditUserWindow.this.close();
						} else {
							if (password1.getErrorMessage() != null) {
								Notification.show(password1.getErrorMessage());
							}
						}
					} else if (bean.getId() != null) {

						if (!password1.isInvalid()) {
							if (bean.getId() == null)
								HasMainApplication.getCurrent().getUserAdminManager().createUser(bean, changedBy);
							else
								HasMainApplication.getCurrent().getUserAdminManager().editUser(bean, changedBy);

							if (additionalInfo != null && !additionalInfo.isEmpty()) {
								HasMainApplication.getCurrent().getUserAdminManager()
										.saveAdditionalInfos(additionalInfo, bean.getUsername(), changedBy);
							}

							HasMainApplication.getCurrent().fireEvent(UALeftSideContentChanged.class,
									new NEPEventObject(NEPEventID.USER_ADMIN_LEFT_SIDE_CONTENT_CHANGED.name(),
											NEPEventParameter.ToolBarEventType, ToolBarEvent.User,
											NEPEventParameter.ObjectToSelect, bean));
							Notification
									.show(bean.getId() == null
											? instanceTranslate("nep.user.admin.user.created.successfully") //$NON-NLS-1$
											: instanceTranslate("nep.user.admin.user.updated.successfully")) //$NON-NLS-1$
									.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
							;
							EditUserWindow.this.close();
						} else if (password1.getErrorMessage() != null)
							Notification.show(password1.getErrorMessage())
									.addThemeVariants(NotificationVariant.LUMO_ERROR);
						;
					} else
						Notification.show("User name " + bean.getUsername() + " already exist");

				} catch (ValidationException e) {
					e.printStackTrace();
				}
			}
		});
		binder.addStatusChangeListener(evt -> {
			save.setEnabled(binder.isValid());

			if (bean.getId() == null) {
				if (password.getValue().isEmpty() || password.getValue() == null || password1.getValue().isEmpty()
						|| password1.getValue() == null) {
					save.setEnabled(false);
				}
			}
		});
		setHeader(headLayout);
		add(formLayout);
		
		// remove the additionalInfoButton from the fromLayout to get a good size by default
		add(additionalInfoButton);
	}

	public void setAdditionalInfo(List<UserAdditionalInfo> additionalInfo) {
		this.additionalInfo = additionalInfo;
	}
}