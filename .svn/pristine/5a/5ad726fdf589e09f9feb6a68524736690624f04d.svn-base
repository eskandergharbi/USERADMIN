package com.mobinets.nep.ua.ui.admin.users;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.ua.backend.UserAdminManager;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserMembership;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;



public class ImportUserMembershipDialog extends ConfirmDialog implements HasI18nMessages{
	
	private static final long serialVersionUID = -6189153763695960968L;
	private Upload upload;
	private MemoryBuffer memoryBuffer = new MemoryBuffer();
	private UserAdminManager userAdminManager;
	private Label userResult;
	private Label groupResult;
	private final String newLine = System.lineSeparator();// System.getProperty("line.separator");
	private final List<String> allowedMimeTypesNames = Arrays.asList(instanceTranslate("nepw.config.import.allowedmimetypesnames").split(";"));
	
	public ImportUserMembershipDialog() {
		userAdminManager = HasMainApplication.getCurrent().getUserAdminManager();
		initUi();
	}
	
	private void initUi() {
		
		setHeader(instanceTranslate("nep.user.admin.toolbar.import.user.membership"));
		
		// upload window layout
		VerticalLayout layout = new VerticalLayout();
		layout.setSizeFull();
		layout.setMargin(true);
		layout.setSpacing(true);
		
		upload = new Upload(memoryBuffer);
		upload.setDropLabel(new Label(instanceTranslate("nep.user.admin.toolbar.import.user.membership")));
		userResult = new Label();
		groupResult = new Label();
		
		userResult.setVisible(false);
		groupResult.setVisible(false);
		
		layout.add(upload);
		layout.add(userResult);
		layout.add(groupResult);
		
		initUploadSuccessfulListener();
		setCancelable(false);
		setConfirmButton(new Button("Close", listener -> {
			this.close();
		}));
		
		add(layout);
	}
	
	private void initUploadSuccessfulListener() {
		
		upload.setAcceptedFileTypes(instanceTranslate("nepw.config.import.allowedmimetypes").split(";"));
		upload.addFileRejectedListener(listener -> {
			StringBuffer alledAsString = new StringBuffer();
			for (String mimeType : allowedMimeTypesNames)
				alledAsString.append(mimeType + " - " + System.lineSeparator());
			String description = "The specified file type is not allowed!" + newLine + "Allowed File Types are: " + alledAsString.toString();
			HasMainApplication.getCurrent().getNotificationManager().showErrorNotification("File Import", description);
		});
		
		upload.addSucceededListener(event -> {
			
			InputStream inputStream = memoryBuffer.getInputStream();
			userResult.setVisible(true);
			groupResult.setVisible(false);
			List<UserMembership> userMembership = new ArrayList<UserMembership>();
			int countUserNotFound = 0;
			StringBuilder userNotFound = new StringBuilder();
			int countGroupCreated = 0;
			StringBuilder newGroupCreated = new StringBuilder();
			
			try
			{
				Reader inputStreamReader = new InputStreamReader(inputStream);
				@SuppressWarnings("resource")
				CSVReader reader = new CSVReader(inputStreamReader);
				// Ignore header of CSV
				reader.readNext();
				String[] line;
				
				userNotFound.append(" users not found: ");
				newGroupCreated.append(" Groups created: ");
				
				// File Format : username, group name
				try
				{
					while ((line = reader.readNext()) != null)
					{
						if(line.length != 2)
						{
							Notification.show(instanceTranslate("nep.user.admin.window.import.user.membership.file.error.format")).addThemeVariants(NotificationVariant.LUMO_ERROR);
							return;
						}
						String username = line[0];
						String groupName = line[1];
						User user;
						Group group;
						
						user = userAdminManager.getUserByName(username);
						group = userAdminManager.getGroupByName(groupName);
						if(user == null)
						{
							userNotFound.append(username).append(", ");
							countUserNotFound++;
						}
						else
						{
							if(group == null)
							{
								countGroupCreated++;
								newGroupCreated.append(groupName).append(", ");
								group = createGroup(groupName);
							}
						}
						if(user != null && group != null)
						{
							UserMembership um = new UserMembership();
							um.setUser(user);
							um.setGroup(group);
							userMembership.add(um);
						}
					}
					int counter = 0;
					for (UserMembership um : userMembership)
					{
						Group group = userAdminManager.getGroupByName(um.getGroup().getGroupName());
						if(!userAdminManager.getUserGroups(um.getUser().getId()).contains(group))
						{
							HasMainApplication.getCurrent();
							String changedBy = SecurityUtils.getUsername();
							userAdminManager.addUserToGroup(um.getUser().getId(), group.getId(), changedBy);
							counter++;
						}
					}
					if(counter > 0)
					{
						Notification.show(instanceTranslate("nep.user.admin.window.import.user.membership.notification.imported", counter)).addThemeVariants(NotificationVariant.LUMO_CONTRAST);
					}
				}
				catch(UserAdminException e)
				{
					e.printStackTrace();
				} catch (CsvValidationException e) {
					e.printStackTrace();
				}
				inputStreamReader.close();
				reader.close();
			}
			catch(FileNotFoundException e)
			{
				e.printStackTrace();
			}
			catch(IOException e)
			{
				e.printStackTrace();
			} catch (CsvValidationException e1) {
				e1.printStackTrace();
			}
			
			if(countUserNotFound > 0)
			{
				userResult.setText(userNotFound.toString().substring(0, userNotFound.toString().length() - 2));
				userResult.setVisible(true);
			}
			if(countGroupCreated > 0)
			{
				groupResult.setText(newGroupCreated.toString().substring(0, newGroupCreated.toString().length() - 2));
				groupResult.setVisible(true);
			}
		});
	}
	
	private Group createGroup(String groupName) throws UserAdminException {
		Group group = new Group(null, groupName, 1, new Date(), null);
		HasMainApplication.getCurrent();
		String changedBy = SecurityUtils.getUsername();
		userAdminManager.createGroup(group, changedBy);
		return group;
	}
}