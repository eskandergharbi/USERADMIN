/**
 * 
 */
package com.mobinets.nep.ua.ui.errors;


import com.mobinets.nep.ua.ui.AppConst;
import com.mobinets.nep.ua.ui.MainLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ErrorParameter;
import com.vaadin.flow.router.InternalServerError;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(MainLayout.class)
@PageTitle(AppConst.INTERNAL_ERROR)
public class InternalErrorView extends InternalServerError {
	
	/** default serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	@Override
	public int setErrorParameter(BeforeEnterEvent event, ErrorParameter<Exception> parameter) {
		return super.setErrorParameter(event, parameter);
	}
}
