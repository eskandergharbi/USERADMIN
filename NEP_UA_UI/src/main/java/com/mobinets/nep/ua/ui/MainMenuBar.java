/**
 * 
 */
package com.mobinets.nep.ua.ui;

import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.mixins.HasViewManager;
import com.mobinets.nep.vaadin.custom.ui.common.utils.BrandUtil;
import com.mobinets.nep.vaadin.custom.ui.explorer.HasMainNavigation;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.page.Page;
import com.vaadin.flow.component.page.PendingJavaScriptResult;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.PageTitle;

/**
 * @author majouz
 *
 */
public class MainMenuBar extends HorizontalLayout implements HasViewManager, HasMainNavigation {

	private H3 viewTitle;
	
	
	public MainMenuBar() {
//		menu.setOpenOnHover(true);
		Button logout = new Button(new Icon(VaadinIcon.SIGN_OUT), e -> {
			showLogoutPage();
		});
		logout.getElement().setAttribute("title", "Logout");
		logout.setIconAfterText(true);
		logout.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		logout.setHeight("43px");
		Button home = new Button(new Icon(VaadinIcon.HOME), e -> showHomePage());
		home.getElement().setAttribute("title", "Home");
		home.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		home.setHeight("43px");
		
		Span userLabel = new Span(SecurityUtils.getUserDispayName() + " | ");
		userLabel.setHeightFull();
		userLabel.setClassName("srd-logged-user");
		
		this.viewTitle = new H3();
		
		
		getStyle().set("background-color", "var(--lumo-primary-color)");
		getStyle().set("padding-left", "1em");
		
		
		
		HorizontalLayout buttons = new HorizontalLayout(userLabel, home, logout);
		buttons.setJustifyContentMode(JustifyContentMode.END);
		buttons.setHeightFull();
		setSpacing(false);
		add(buildLogoAndViewTitleComponent());
		addAndExpand(buttons);
		buttons.getStyle().set("margin-left", "auto");
		buttons.setSpacing(false);
		setWidthFull();
		setHeight("50px");
		getStyle().set("padding-left", "0.2em");
		
		
	}
	
	public Component buildLogoAndViewTitleComponent() {
		// Set up the viewTitle styling
		viewTitle.getStyle().set("margin-bottom", "auto");
		viewTitle.getStyle().set("margin-top", "auto");
		viewTitle.getStyle().set("margin-right", "auto");
		viewTitle.getStyle().set("margin-left", "1em");
		viewTitle.getStyle().set("color", "white");

		FlexLayout wrapper = new FlexLayout();

		Page page = UI.getCurrent().getPage();
		Component nuivaBrand = buildMobinetsMenuLogo("images/nuiva-without-background.png", "ACE User<br>Administration");
		nuivaBrand.getElement().getStyle().set("margin-top", "auto");
		nuivaBrand.getElement().getStyle().set("margin-bottom", "auto");
		wrapper.add(nuivaBrand, viewTitle);
		return wrapper;
	}
	public static Component buildMobinetsMenuLogo(String imageSrc, String prodTitle) {
		Paragraph viewTitle = new Paragraph();
		viewTitle.getElement().setProperty("innerHTML", prodTitle);
		viewTitle.getStyle().set("margin-bottom", "0.3em");
		viewTitle.getStyle().set("margin-top", "auto");
		viewTitle.getStyle().set("margin-right", "0.5em");
		viewTitle.getStyle().set("text-align", "justify");
		viewTitle.getStyle().set("text-align-last", "center");
		viewTitle.getStyle().set("color", "white");
		viewTitle.getStyle().set("font-weight", "bold");
		viewTitle.getStyle().set("font-size", "var(--lumo-font-size-xs)"); 
		viewTitle.getStyle().set("font-style", "italic");
		viewTitle.getStyle().set("line-height", "1.2");
		viewTitle.getStyle().set("padding-left", "0.5em");

		FlexLayout wrapper = new FlexLayout();

		Image image = new Image();
		image.setId("app_logo_image");
		image.setSrc(imageSrc);
		image.getStyle().set("margin-top", "auto");
		image.getStyle().set("margin-bottom", "auto");
		image.setWidth("120px");

		wrapper.add(image, viewTitle);
		wrapper.setHeight("45px");

		return wrapper;
	}
	
	@Override
	public void setMainNavigation(Component component) {
		if(component instanceof HasDynamicTitle) {
			viewTitle.setText(((HasDynamicTitle)component).getPageTitle());
		}
		else if(component.getClass().getAnnotation(PageTitle.class) != null) {
			viewTitle.setText(component.getClass().getAnnotation(PageTitle.class).value());
		}
		else {
			viewTitle.setText("UNDEFINED_TITLE");
		}
		
	}
}
