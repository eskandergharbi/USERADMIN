package com.mobinets.nep.ua.ui;

import javax.annotation.PostConstruct;

import com.mobinets.nep.vaadin.custom.ui.explorer.HasMainNavigation;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.page.LoadingIndicatorConfiguration;
import com.vaadin.flow.component.page.Viewport;
import com.vaadin.flow.server.InitialPageSettings;
import com.vaadin.flow.server.PWA;
import com.vaadin.flow.server.PageConfigurator;

@Viewport(AppConst.VIEWPORT)
@PWA(name = "NEP User Administration", shortName = "NEP UA", iconPath = "icons/nuiva-32x32px favicon.png", startPath = "login", backgroundColor = "#227aef", themeColor = "#227aef", offlinePath = "offline-page.html", offlineResources = {
		"images/offline-login-banner.jpg" })
@JsModule("./styles/shared-styles.js")
@JsModule("./styles/nep-vaadin-custom-theme.js")
public class MainLayout extends AppLayout implements PageConfigurator, HasMainNavigation {

	/** generated serialVersionUID */
	private static final long serialVersionUID = 3941374185809704206L;

	private MainMenuBar mainMenuBar;

	public MainLayout() {
	}

	@PostConstruct
	public void init() {
		setPrimarySection(Section.DRAWER);
		this.mainMenuBar = new MainMenuBar();
		addToNavbar(true, mainMenuBar);
		this.setDrawerOpened(false);
	}

//	public synchronized <T extends Component> void setMainNavigation(T component) {
//		mainMenuBar.setMainNavigation(component);
//	}
	
	@Override
	public void setMainNavigation(Component component) {
		mainMenuBar.setMainNavigation(component);
	}

	@Override
	public void configurePage(InitialPageSettings settings) {

		LoadingIndicatorConfiguration conf = settings.getLoadingIndicatorConfiguration();
		conf.setApplyDefaultTheme(false);
		conf.setFirstDelay(300); // 300ms is the default

		/* Delay for setting the 'second' class name */
		conf.setSecondDelay(1500); // 1500ms is the default

		/* Delay for setting the 'third' class name */
		conf.setThirdDelay(5000);
	}

}
