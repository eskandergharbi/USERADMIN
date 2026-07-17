package com.mobinets.nep.ua.ui.errors;


import com.mobinets.nep.ua.ui.AppConst;
import com.mobinets.nep.ua.ui.MainLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.ParentLayout;

@PageTitle(AppConst.TITLE_ACCESS_DENIED)
@ParentLayout(MainLayout.class)
public class PermissionDeniedView extends VerticalLayout {
	
	/** Generated SerialVersionUID */
	private static final long serialVersionUID = 5074056171396444167L;
	
	public PermissionDeniedView() {
		Image img = new Image("images/access.png", "access denied");
		H1 h1 = new H1("Sorry, you don't have Permission!");
		h1.getStyle().set("color", "#007dc3");
		add(img, h1);
		setSizeFull();
		setAlignItems(Alignment.CENTER);
		setJustifyContentMode(JustifyContentMode.CENTER);
	}
}
