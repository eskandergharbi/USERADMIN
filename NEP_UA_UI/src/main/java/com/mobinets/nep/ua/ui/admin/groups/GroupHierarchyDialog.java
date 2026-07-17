

package com.mobinets.nep.ua.ui.admin.groups;

import org.vaadin.tabs.PagedTabs;

import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class GroupHierarchyDialog extends Dialog implements HasI18nMessages{

	/**
	 * 
	 */
	private static final long serialVersionUID = -651141480854486518L;
	
	VerticalLayout container = new VerticalLayout();
	PagedTabs tabs = new PagedTabs(container);
	
	public GroupHierarchyDialog() {
		
		Div titleBar = new Div();
        titleBar.getStyle().set("margin-left", "-24px");
        titleBar.getStyle().set("margin-bottom", "18px");
        titleBar.getStyle().set("width", "calc(100% + 48px)");
        titleBar.getStyle().set("margin-top", "-24px");
        titleBar.getStyle().set("color", "grey");

        Icon i = new Icon(VaadinIcon.CLOSE_CIRCLE);
        i.getElement().getStyle().set("float", "right");
        i.getElement().getStyle().set("width", "15px");
        i.getElement().getStyle().set("margin-right", "10px");
        i.getElement().getStyle().set("margin-top", "7px");
        i.getElement().getStyle().set("cursor", "pointer");
        
        titleBar.add(i);
        i.addClickListener(listener -> {
                close();
        });

        add(titleBar);
		init();
	}

	private void init() {
		ImportGroupHierarchyLayout importPart = new ImportGroupHierarchyLayout();
		ViewGroupHierarchyLayout viewpart = new ViewGroupHierarchyLayout();

		tabs.add(instanceTranslate("nep.user.admin.panel.import.group.hierarchy") , importPart , false);
		tabs.add(instanceTranslate("nep.user.admin.panel.view.group.hierarchy"), viewpart , false);
		
		setHeight("505px");
		setWidth("770px"); 
		setResizable(true);
		setDraggable(true);
		
		add(tabs , container);
	}
	
	
	
}
