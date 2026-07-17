package com.mobinets.nep.ua.ui.admin;

import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.HasComponents;
import com.vaadin.flow.component.HasSize;
import com.vaadin.flow.component.HasStyle;
import com.vaadin.flow.component.orderedlayout.ThemableLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.dom.ElementConstants;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 *
 * @author majouz
 */
public abstract class AdminPageDetails extends Composite<VerticalLayout> 
		implements HasMainApplication, ThemableLayout, HasSize, 
		HasComponents, HasStyle {

	private String caption;
	
	protected abstract void init();
	
	public AdminPageDetails() {
		super();
		setSizeFull();	
	}
	
	public String getCaption() {
		return caption;
	}
	
	public void setCaption(String caption) {
		this.caption = caption;
	}
		
	protected Component addComponent(Component component){
		getContent().add(component);
		return component;		
	}
	
	protected Component addComponent(Component component, String height){
		Component compo = addComponent(component);
        compo.getElement().getStyle().set(ElementConstants.STYLE_WIDTH, "100%");
        compo.getElement().getStyle().set(ElementConstants.STYLE_HEIGHT, height);
		return compo;		
	}
	
	

	
}
