package com.mobinets.nep.ua.ui.admin.users;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.slf4j.LoggerFactory;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.model.util.IdGenerator;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserAdditionalInfo;
import com.mobinets.toolbox.ua.UserAdditionalInfoField;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.DataCommunicator;
import com.vaadin.flow.data.provider.Query;

public class UserAdditionalInformationDialog extends ConfirmDialog implements HasI18nMessages{

	private static final long serialVersionUID = -427871149006354628L;

	private Grid<UserAdditionalInfoField> table;
	private VerticalLayout layout = new VerticalLayout();
	private HashMap<String, String> values = new HashMap<String, String>();
	private NumberField integerField = null;
	private TextField txtField = null;
	private TextField txtUserNameField = null;
	private ComboBox<String> timeZoneField = null;

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public UserAdditionalInformationDialog(List<UserAdditionalInfoField> listOfFields, String userId,
			EditUserWindow editUserWindow) {

		final User user;
		try {
			user = HasMainApplication.getCurrent().getUserAdminManager().getUserById(userId);
		} catch (UserAdminException e1) {
			Notification.show("Error while fetching user information").addThemeVariants(NotificationVariant.LUMO_ERROR);
			e1.printStackTrace();
			return;
		}
		
		H2 h2 = new H2(instanceTranslate("nep.user.admin.user.showadditionalinfo"));
		h2.getStyle().set("height", "0px");
		
		table = new Grid<UserAdditionalInfoField>();
		table.setItems(listOfFields);
		table.setWidth("490px");
		setSizeFull();
		setWidth("499px");
		table.asSingleSelect();

		// To get a bold Header Row
		table.addColumn(UserAdditionalInfoField::getFieldName).setHeader(new Span("Field Name") {{
	        getStyle().set("font-weight", "bold");
	    }}).setAutoWidth(true);
		table.addColumn(UserAdditionalInfoField::getFieldType).setHeader(new Span("Field Type") {{
	        getStyle().set("font-weight", "bold");
	    }}).setAutoWidth(true);
		table.addColumn(UserAdditionalInfoField::getClass).setKey("BEAN").setHeader(new Span("Bean") {{
	        getStyle().set("font-weight", "bold");
	    }}).setVisible(false);
		table.addComponentColumn(item -> addCustomColumn(item, user)).setHeader(new Span("Value") {{
	        getStyle().set("font-weight", "bold");
	    }}).setAutoWidth(true)
				.setKey("component");
		
		// Allocate the grid by row to ensure consistent row heights based on content
		table.setHeightByRows(true);

		setCancelable(true);
		setCancelText(instanceTranslate("nep.user.admin.user.cancel"));
		addCancelListener(event -> close());

		setConfirmText(instanceTranslate("nep.user.admin.user.submit.create"));
		addConfirmListener(event -> {

			Object filter = null;
			try {
				Method method = DataCommunicator.class.getDeclaredMethod("getFilter");
				method.setAccessible(true);
				filter = method.invoke(table.getDataCommunicator());
			} catch (Exception e) {
				LoggerFactory.getLogger(this.getClass()).error("Unable to get filter from DataCommunicator");
			}

			Query streamQuery = new Query(0, table.getDataProvider().size(new Query(filter)),
					table.getDataCommunicator().getBackEndSorting(), table.getDataCommunicator().getInMemorySorting(),
					null);
			Stream<?> a = table.getDataProvider().fetch(streamQuery);
			List<UserAdditionalInfoField> result = (List<UserAdditionalInfoField>) a.collect(Collectors.toList());
			List<UserAdditionalInfo> listAdditionalInfo = new ArrayList<UserAdditionalInfo>();

			for (UserAdditionalInfoField itemid : result) {
				for (Map.Entry m : values.entrySet()) {
					UserAdditionalInfo useradditionalInfo = new UserAdditionalInfo();
					table.select((UserAdditionalInfoField) itemid);
					UserAdditionalInfoField item = table.getSelectedItems().stream().findFirst().get();
					useradditionalInfo.setField(item);
					useradditionalInfo.setId(IdGenerator.generateGUID());
					useradditionalInfo.setUserId(user == null ? null : user.getId());
					if (itemid.getId() == m.getKey()) {
						useradditionalInfo.setValue(m.getValue().toString());
						listAdditionalInfo.add(useradditionalInfo);
					}
				}
			}
			editUserWindow.setAdditionalInfo(listAdditionalInfo);
			close();
		});

		layout.add(h2);
		layout.add(table);
		add(layout);
	}

	private Component addCustomColumn(UserAdditionalInfoField item, User user) {

		HorizontalLayout container = new HorizontalLayout();
		Button confirm = new Button(new Icon(VaadinIcon.CHECK));
		confirm.setDisableOnClick(true);
		container.setSpacing(false);
		container.setAlignItems(com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment.BASELINE);
		container.setJustifyContentMode(JustifyContentMode.START);

		if (item.getFieldType().equalsIgnoreCase("integer")) {
			integerField = new NumberField(item.getFieldName());
			if (user != null) {
				if (user.getAdditionalInfo().get(item) != null) {
					integerField.setValue(Double.parseDouble(user.getAdditionalInfo().get(item).getValue()));
				}
			}
			integerField.setWidth("110px");
			container.add(integerField, confirm);
			confirm.addClickListener(listener -> {
				values.put(item.getId(),
						String.valueOf(integerField.getValue() == null ? "" : integerField.getValue()));
			});
			integerField.addValueChangeListener(listener -> confirm.setEnabled(true));
			return container;
		} else if (item.getFieldType().equalsIgnoreCase("text")) {
			txtField = new TextField(item.getFieldName());
			if (user != null) {
				if (user.getAdditionalInfo().get(item) != null) {
					txtField.setValue(user.getAdditionalInfo().get(item).getValue());
				}
			}
			container.add(txtField, confirm);
			confirm.addClickListener(listener -> {
				values.put(item.getId(), txtField.getValue() == null ? "" : txtField.getValue());
			});
			return container;
		} else if (item.getFieldType().equalsIgnoreCase("username")) {
			txtUserNameField = new TextField(item.getFieldName());
			txtUserNameField.addValueChangeListener(event -> {
				String oldValue;

				String username = event.getValue();
				if (!username.isEmpty()) {
					User innerUser = HasMainApplication.getCurrent().getUserAdminManager().getUserByName(username);
					if (innerUser == null) {
						throw new UserAdminException("User not found.");
					}
					if (username.equals(SecurityUtils.getLoggedInUser().getUser().getId())) {
						throw new IllegalArgumentException("Reported to user cannot be the same user");
					}
					oldValue = username;
					txtUserNameField.setValue(oldValue == null ? "" : oldValue);
				}

			});
			if (user != null) {
				if (user.getAdditionalInfo().get(item) != null) {
					txtUserNameField.setValue(user.getAdditionalInfo().get(item).getValue());
				}
			}
			container.add(txtUserNameField, confirm);
			confirm.addClickListener(listener -> {
				values.put(item.getId(), txtUserNameField.getValue() == null ? "" : txtUserNameField.getValue());
			});
			return container;
		} else if (item.getFieldType().equalsIgnoreCase("timezone")) {
			timeZoneField = new ComboBox<String>(item.getFieldName(),
					(List<String>) Arrays.asList(TimeZone.getAvailableIDs()));
			if (user != null) {
				if (user.getAdditionalInfo().get(item) != null) {
					timeZoneField.setClearButtonVisible(true);
					String tz = user.getAdditionalInfo().get(item).getValue();
					timeZoneField.setValue(tz);
				}
			}
			timeZoneField.setWidth("110px");
			container.add(timeZoneField, confirm);
			confirm.addClickListener(listener -> {
				values.put(item.getId(), timeZoneField.getValue() == null ? "" : timeZoneField.getValue());
			});
			timeZoneField.addValueChangeListener(listener -> confirm.setEnabled(true));
			return container;
		}
		return null;
	}
}