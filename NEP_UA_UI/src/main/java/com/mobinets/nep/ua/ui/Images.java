package com.mobinets.nep.ua.ui;

import com.vaadin.flow.component.html.Image;

/**
 * Contains statically created {@link Image} instances for all the images.
 */
public enum Images {

	USER_16("img/user-16.png", ""),
	GROUP_16("img/group-16.png", ""),
	PAPER_ICON("img/Paper_icon.png", ""),
	EXCEL_16x16("icons/excel-16x16.png", "");
	
	
	String src;
	String alt;

	Images(String src, String alt) {
		this.src = src;
		this.alt = alt;
	}

	public Image create() {
		return new Image(src, alt);
	}
}
