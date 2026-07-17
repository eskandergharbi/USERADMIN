package com.mobinets.nep.ua.ui.util;

import java.util.Optional;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;

public class ConfirmDialogBuilder {
	
	String content;
	Component componentContent;
	Optional<String> headerTitle = Optional.empty();
	Optional<String> cancelText = Optional.empty();
	Optional<String> confirmText = Optional.empty();
	Optional<String> rejectText = Optional.empty();
	
	boolean rejectable = false;
	boolean cancelable = true;
	Optional<Runnable> acceptRunnable = Optional.empty();
	Optional<Runnable> cancelRunnable = Optional.empty();
	Optional<Runnable> rejectRunnable = Optional.empty();
	
	public ConfirmDialogBuilder(String content) {
		this.content = content;
	}
	
	public ConfirmDialogBuilder(Component content) {
		this.componentContent = content;
	}
	
	public static ConfirmDialogBuilder build(String content) {
		return new ConfirmDialogBuilder(content);
	}
	
	public static ConfirmDialogBuilder build(Component content) {
		return new ConfirmDialogBuilder(content);
	}
	
	
	public ConfirmDialogBuilder ifConfirm(Runnable acceptRunnable) {
		this.acceptRunnable = Optional.ofNullable(acceptRunnable);
		return this;
	}
	
	public ConfirmDialogBuilder confirmText(String text) {
		this.confirmText = Optional.ofNullable(text);
		return this;
	}
	
	public ConfirmDialogBuilder ifCancel(Runnable acceptRunnable) {
		this.acceptRunnable = Optional.ofNullable(acceptRunnable);
		return this;
	}
	
	public ConfirmDialogBuilder header(String headerTitle){
		this.headerTitle = Optional.ofNullable(headerTitle);
		return this;
	}
	
	public ConfirmDialogBuilder cancelText(String text){
		this.cancelText = Optional.ofNullable(text);
		return this;
	}
	
	public ConfirmDialogBuilder cancelable(boolean cancelable) {
		this.cancelable = cancelable;
		return this;
	}
	
	public ConfirmDialogBuilder rejectable(boolean rejectable) {
		this.rejectable = rejectable;
		return this;
	}
	
	public ConfirmDialogBuilder rejectText(String text){
		this.rejectText = Optional.ofNullable(text);
		return this;
	}
	
	
	public void show() {
		ConfirmDialog  dialog = new ConfirmDialog();

		dialog.setHeader(headerTitle.orElse("Action Confirmation"));
		if(content != null)
			dialog.setText(content);
		else
			dialog.setText(componentContent);

		if(this.cancelable) {
			dialog.setCancelable(true);
			dialog.setCancelText(cancelText.orElse("Cancel"));
			dialog.addCancelListener(event -> {
				cancelRunnable.ifPresent(r -> r.run());
			});
		}
		
		if(this.rejectable) {
			dialog.setRejectable(true);
			dialog.setRejectText(rejectText.orElse("Discard"));
			dialog.addRejectListener(event -> {
				rejectRunnable.ifPresent(r -> r.run());
			});
		}

		
		dialog.setConfirmText(confirmText.orElse("Confirm"));
		dialog.addConfirmListener(event -> {
			acceptRunnable.ifPresent(r -> r.run());
		});

		
		dialog.open();

	}

}
