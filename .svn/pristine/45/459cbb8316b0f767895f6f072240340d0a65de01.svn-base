package com.mobinets.nep.ua.ui.admin.permission;


import java.util.Optional;
import java.util.function.Supplier;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.page.ExtendedClientDetails;


public class PopupNormalWindow {
	private static final long serialVersionUID = -1785030729863334404L;
	
	 private static final String CLASS_NAME = "details-panel";
	
	private boolean modal = true;
	private boolean center = true;
	private boolean resizable = false;
	private boolean closeOnEsc = true;
	private Optional<Boolean> sizeUndefined = Optional.empty();
	private Optional<String> caption = Optional.empty();
	private Optional<String> width = Optional.empty();
	private Optional<String> height = Optional.empty();
	
	VerticalLayout contentArea = new VerticalLayout();
	Supplier<ExtendedClientDetails> clientDetailsSupplier;
	
	public PopupNormalWindow(String title, Supplier<ExtendedClientDetails> clientDetailsSupplier) {
		this(title, null, null, clientDetailsSupplier); 
		sizeUndefined = Optional.of(true);
	}
	
	public PopupNormalWindow(String title, Component content, Supplier<ExtendedClientDetails> clientDetailsSupplier) {
		this(title, clientDetailsSupplier);
		contentArea.add(content);
	}
	
	public PopupNormalWindow(String title, String width, String height, Supplier<ExtendedClientDetails> clientDetailsSupplier) {
		this(title, width, height, true, clientDetailsSupplier); 
	}
	
	public PopupNormalWindow(String title, String width, String height, boolean resizable, Supplier<ExtendedClientDetails> clientDetailsSupplier) {
		this.clientDetailsSupplier = clientDetailsSupplier;
		setCaption(title);
		setModal(false);
		setWidth(width);
		setHeight(height);
		center(); 		
		setResizable(resizable);		
		setCloseOnEsc(true);
		
		contentArea.setSizeFull();
		contentArea.setSpacing(false);
		contentArea.setPadding(false);
	}
	
	public void setWidth(String width) {
		this.width = Optional.ofNullable(width);
	}
	
	public void setHeight(String height) {
		this.height = Optional.ofNullable(height);
	}
	
	public void setContent(Component content){
		contentArea.removeAll();
		contentArea.add(content);
	}
	
	
	
	public void setCloseOnEsc(boolean closeOnEsc) {
		this.closeOnEsc = closeOnEsc;
	}
	
	public void setCaption(String title){
		this.caption = Optional.ofNullable(title);
	}
	
	public void setModal(boolean modal){
		this.modal = modal;
	}
	
	public void center(){
		this.center = true;
	}
	
	public void setResizable(boolean resizable) {
		this.resizable = resizable;
	}
		
	public final void show() {
//		if (getElement().getNode().getParent() == null != null) {
//            // window is already showing
//			Notification.show(
//                    "Window is already open");
//        } else {
            // Open the sub window by adding it to the parent
            // window
        	open();
//        }	
	}
	
	

	
//	private void open(){
//		
//		ConfirmDialog dialog = ConfirmDialog.create();
//		
//		
//		caption.ifPresent(dialog::withCaption);		
//		dialog.withCloseButton();
//		dialog.withMessage(contentArea);
//		
//		getSizeValue(width,  clientDetailsSupplier.get().getScreenWidth()).ifPresent(contentArea::setWidth);
//		getSizeValue(height,  clientDetailsSupplier.get().getScreenHeight()).ifPresent(contentArea::setHeight);
//	    
//		dialog.getElement().setAttribute("theme", "custom-dialog");		
//		
//		
//		
//		
//		
//		if(modal)
//			dialog.setCloseOnOutsideClick(false);
//		else
//			dialog.setCloseOnOutsideClick(true);
//		
//		dialog.setCloseOnEsc(closeOnEsc);
//
//		dialog.open();
//	}
	
	
	private VerticalLayout createDialogLayout(Dialog dialog) {

        getSizeValue(width,  clientDetailsSupplier.get().getScreenWidth()).ifPresent(contentArea::setWidth);
		getSizeValue(height,  clientDetailsSupplier.get().getScreenHeight()).ifPresent(contentArea::setHeight);
		
		Button closeButton = new Button("Close");
		
        closeButton.addClickListener(e -> dialog.close());
        
        VerticalLayout dialogLayout = new VerticalLayout();
        caption.ifPresent(h -> {
        	 H4 headline = new H4(h);
             headline.getStyle().set("margin", "var(--lumo-space-m) 0 0 0")
                     .set("font-size", "1.5em").set("font-weight", "bold");
             dialogLayout.add(headline);
        });
        
        
        // add this line to move the button to the left
        closeButton.getStyle().set("margin-inline-end", "auto");
        dialogLayout.add(contentArea, closeButton);
        
        
        dialogLayout.setPadding(false);
        dialogLayout.setAlignItems(FlexComponent.Alignment.STRETCH);
        dialogLayout.getStyle().set("min-width", "300px").set("width", "100%")
        .set("max-width", "100%").set("height", "100%");
        dialogLayout.setAlignSelf(FlexComponent.Alignment.CENTER, closeButton);
        
        

        return dialogLayout;
    }
	
	private void open() {
		Dialog dialog = new Dialog();
        dialog.getElement().setAttribute("theme", "custom-dialog");
        
        // set a default dialog size with access to resize it
        dialog.setResizable(true);
        dialog.setWidth("500px");
        dialog.setHeight("500px");
        
        VerticalLayout dialogLayout = createDialogLayout(dialog);
        
        dialog.add(dialogLayout);
                
        if(modal)
			dialog.setCloseOnOutsideClick(false);
		else
			dialog.setCloseOnOutsideClick(true);
        dialog.setCloseOnEsc(closeOnEsc);
        dialog.open();
		
	}
	
	
	

	
	
	
	/**
	 * convert percentage size to pixel size according to px int value (e.g screen width or height int value in px)
	 * 
	 * @param size in percentage
	 * @param value in pixel
	 * @return 
	 */
	private Optional<String> getSizeValue(Optional<String> size, int value){ 		
		String result = size.filter(s -> s.endsWith("%")).map(s ->{			
			try{
				String v = s.substring(0, s.length() -1);
				Integer i = Integer.valueOf(v);
				if(i > 0 && i < 100 && value >=0){					
					int r = (i * value) / 100;
										
					return  r + "px";
				}
			}
			catch(Exception e){
				e.printStackTrace();
			}
			return null;
		}).orElseGet(() -> size.filter(s -> s.endsWith("%")).map(s -> (String)null).orElse(null));
		
		System.out.println("size percentage result:"+result+" of size"+size+" and screenvalue:"+value);
		return Optional.ofNullable(result);
	}
	
	
}
