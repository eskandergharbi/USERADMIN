/* Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.mobinets.nep.ua.ui;

import java.io.Serializable;
import java.text.MessageFormat;

import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.spring.annotation.SpringComponent;

@SpringComponent
public class NotificationManager implements Serializable ,HasI18nMessages{

	private static final long serialVersionUID = 7520422915233716977L;

	public void showErrorNotification(String captionKey, String description) {
//		new Notification(I18nProviderImpl.getText(captionKey), "<br/>" + description, Type.ERROR_MESSAGE, true)
//		.show(MainApplication.getCurrent().getPage());
		createCustomNotication(instanceTranslate(captionKey), description, NotificationVariant.LUMO_ERROR, VaadinIcon.WARNING.create());
	}

	public void showErrorNotification(String captionKey, Exception exception) {
//		new Notification(I18nProviderImpl.getText(captionKey), "<br/>" + exception.getMessage(), Type.ERROR_MESSAGE, true)
//		.show(MainApplication.getCurrent().getPage());
		createCustomNotication(instanceTranslate(captionKey), exception.getMessage(), NotificationVariant.LUMO_ERROR, VaadinIcon.WARNING.create());

	}

	public void showWarningNotification(String captionKey, String descriptionKey) {
//		new Notification(I18nProviderImpl.getText(captionKey), "<br/>" + I18nProviderImpl.getText(descriptionKey), Type.WARNING_MESSAGE, true)
//		.show(MainApplication.getCurrent().getPage());
		createCustomNotication(instanceTranslate(captionKey), instanceTranslate(descriptionKey), NotificationVariant.LUMO_ERROR, VaadinIcon.EXCLAMATION.create());
	}

	public void showWarningNotification(String captionKey, String descriptionKey, Object... params) {
		Notification
				.show(instanceTranslate(captionKey) + "<br/>"
						+ MessageFormat.format(instanceTranslate(descriptionKey), params))
				.addThemeVariants(NotificationVariant.LUMO_ERROR);
//		new Notification(I18nProviderImpl.getText(captionKey), "<br/>" + MessageFormat.format(I18nProviderImpl.getText(descriptionKey), params)
//				, Type.WARNING_MESSAGE, true).show(MainApplication.getCurrent().getPage());
	}

	public void showInformationNotification(String i18nKey) {
//		Notification.show(I18nProviderImpl.getText(i18nKey), Type.TRAY_NOTIFICATION);
		createCustomNotication(instanceTranslate(i18nKey), "", NotificationVariant.LUMO_CONTRAST, VaadinIcon.INFO_CIRCLE.create());
	}

	public void showInformationNotification(String captionKey, String descriptionKey) {
//		new Notification(I18nProviderImpl.getText(captionKey), "<br/>" + I18nProviderImpl.getText(descriptionKey)
//				, Type.TRAY_NOTIFICATION, true).show(MainApplication.getCurrent().getPage());
		createCustomNotication(instanceTranslate(captionKey), instanceTranslate(descriptionKey), NotificationVariant.LUMO_CONTRAST, VaadinIcon.INFO_CIRCLE.create());
	}

	public void showInformationNotification(String i18nKey, Object... params) {
		Notification.show(MessageFormat.format(instanceTranslate(i18nKey), params), 30000, Position.BOTTOM_CENTER);
//		Notification.show(MessageFormat.format(I18nProviderImpl.getText(i18nKey), params), Type.TRAY_NOTIFICATION);
	}

	public static void createCustomNotication(String caption, String desc, NotificationVariant variant,
			Icon icon) {
		Notification notification = new Notification();

		Div header = new Div(new Text(caption));
		header.getStyle().set("font-weight", "600");

		Div info = new Div(header, new Div(new Text(desc)));
		info.getStyle().set("font-size", "var(--lumo-font-size-s)").set("color", "white");

		HorizontalLayout layout = new HorizontalLayout(icon, info, createCloseBtn(notification));
		layout.setAlignItems(Alignment.CENTER);

		notification.add(layout);
		notification.setPosition(Position.TOP_CENTER);
		notification.addThemeVariants(variant);
		notification.open();
	}

	public static Button createCloseBtn(Notification notification) {
		Button closeBtn = new Button(VaadinIcon.CLOSE_SMALL.create(), clickEvent -> notification.close());
		closeBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		return closeBtn;
	}
}
