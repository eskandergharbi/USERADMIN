package com.mobinets.nep.ua.ui.admin.sessions;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.apache.commons.io.IOUtils;
import org.vaadin.olli.FileDownloadWrapper;

import com.mobinets.nep.ua.ui.Images;
import com.mobinets.nep.ua.ui.MainApplication.UARightBottomChanged;
import com.mobinets.nep.ua.ui.admin.AdminPageLayout;
import com.mobinets.nep.ua.ui.admin.AdminPageToolBar;
import com.mobinets.nep.ua.ui.event.NEPEventID;
import com.mobinets.nep.ua.ui.event.NEPEventParameter;
import com.mobinets.nep.ua.ui.event.ToolBarEvent;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.nep.ua.ui.util.CustomExcelExporter;
import com.mobinets.nep.vaadin.custom.ui.common.components.layout.Panel;
import com.mobinets.nep.vaadin.custom.ui.explorer.ExplorerPage;
import com.mobinets.toolbox.client.event.NEPEventObject;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.StreamResource;

@Route(value = AdminPageToolBar.ENTRY_ACTIVESESSIONS, layout = AdminPageLayout.class)
public class ActiveSessionPanel extends ExplorerPage implements HasMainApplication,HasDynamicTitle,HasI18nMessages {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ACTIVE_DATA_KEY = "ACTIVE_DATA_KEY";
	VerticalLayout fullLayout = new VerticalLayout();
	Grid<String> table;
	private Button exportBtn;
	private FileDownloadWrapper xlsWrapper;
	private Collection<String> result = null;
	
	public ActiveSessionPanel() {
		init();
	}
	
	private void init() {
		
		//set header
		
		Span resultSpan = new Span(instanceTranslate("nep.user.admin.event.result"));
    	resultSpan.getStyle().set("font-weight", "bold");
    	
		Panel headerPanel = Panel.buildHorizontal().withCaptionContent(resultSpan).withContent(initTable());
		headerPanel.setWidthFull();
		headerPanel.setHeight("7%");
		
		//set export button
		HorizontalLayout footerLayout = initFooterLayout();
		
		fullLayout.add(headerPanel);
		fullLayout.add(table);
		fullLayout.add(footerLayout);
		
		getContent().add(fullLayout);
	}
	
	private HorizontalLayout initFooterLayout() {
		
		HorizontalLayout footerLayout = new HorizontalLayout();
		CustomExcelExporter<String> xlsExporter = new CustomExcelExporter<String>(table, "ActiveSessions", "ActiveSessions");
		List<String> data = xlsExporter.getAllGridRows(table);
		List<Object[]> fragmentedData = new ArrayList<>();
		for (int k = 0; k < data.size(); k++)
		{
			String point = data.get(k);
			fragmentedData.add(new Object[] { point.toString() });
		}
		String[] headers = new String[] { "User Name" };
		InputStream is = xlsExporter.export(headers, fragmentedData);
		ByteArrayInputStream bais;
		try
		{
			bais = new ByteArrayInputStream(IOUtils.toByteArray(is));
			StreamResource sr = new StreamResource("ActiveSessions".replaceAll(" ", "") + ".xlsx", () -> {
				return bais;
			});
			exportBtn = new Button(instanceTranslate("nep.user.admin.event.export"), Images.EXCEL_16x16.create());
			xlsWrapper = new FileDownloadWrapper(sr);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		
		xlsWrapper.wrapComponent(exportBtn);
		//Refresh Button:
		 Button refreshBtn = new Button(instanceTranslate("nep.user.admin.activeSessions.refresh")); //$NON-NLS-1$
	     refreshBtn.setIcon(VaadinIcon.REFRESH.create());
	     refreshBtn.addClickListener(listener -> {
	    	 initTable();
	     });
	     
		footerLayout.add(refreshBtn , xlsWrapper);
//		footerLayout.setSpacing(true);
		footerLayout.setSizeFull();
		footerLayout.setAlignItems(Alignment.START);
		return footerLayout;
	}
	
	private Grid<String> initTable() {
		table = new Grid<String>();
		table.setWidthFull();
		table.setHeight("851px");
		
		try
		{
			result = HasMainApplication.getCurrent().getAuthenticationHandler().getConnnectedUsers();
		}
		catch(Exception e)
		{
			Notification.show(e.getMessage(), 2300, Position.BOTTOM_END).addThemeVariants(NotificationVariant.LUMO_ERROR);
		}
		
		if(result != null && !result.isEmpty())
			table.setItems(result);
		else if(result == null || result.isEmpty()) {
			Notification.show("No Results!" , 2300 , Position.BOTTOM_END).addThemeVariants(NotificationVariant.LUMO_CONTRAST);
		}
		
		// To get a bold Header Row
		table.addColumn(user -> user.toString()).setHeader(new Span(instanceTranslate("nep.user.admin.user.username")) {{
	        getStyle().set("font-weight", "bold");
	    }});
		
		// to move the icon to the center
        // To get a bold Header Row
		table.addComponentColumn(componentProvider -> {
			return buildRemoveImage(componentProvider.toString());
		}).setHeader(new Span(instanceTranslate("nep.user.admin.group.member.remove")) {{
	        getStyle().set("font-weight", "bold");
	    }}).setTextAlign(ColumnTextAlign.CENTER).setKey("remove");
		//        table.addColumn(new ComponentRenderer<>(this::buildRemoveImage)).setHeader("Remove");
		return table;
	}
	
	private Image buildRemoveImage(String active) {
		final Image removeImage = new Image("img/delete.png", "Remove"); //$NON-NLS-1$
		removeImage.setText("Remove");
		ComponentUtil.setData(removeImage, ACTIVE_DATA_KEY, active);
		removeImage.addClickListener(event -> removeActiveClickListener(event));
		return removeImage;
	}
	
	private void removeActiveClickListener(ClickEvent<Image> event) {
		com.vaadin.flow.component.confirmdialog.ConfirmDialog deleteDialog = new com.vaadin.flow.component.confirmdialog.ConfirmDialog();
		HorizontalLayout header = new HorizontalLayout(new H3("Remove"), VaadinIcon.QUESTION_CIRCLE_O.create());
		header.setAlignItems(Alignment.CENTER);
		deleteDialog.setHeader(header);
		Div info = new Div(new Text(instanceTranslate("nep.user.admin.activeSessions.killSession.confirm")));
		deleteDialog.add(info);
		deleteDialog.setCancelable(true);
		
		deleteDialog.addConfirmListener(listener -> {
			String itemId = (String) ComponentUtil.getData(event.getSource(), ACTIVE_DATA_KEY);
			HasMainApplication.getCurrent().getAuthenticationHandler().killSession((String) itemId);
			result.remove(itemId);
			HasMainApplication.getCurrent().getAuthenticationHandler().removeUserFromCache(itemId);
			table.getDataProvider().refreshAll();
			HasMainApplication.getCurrent().fireEvent(UARightBottomChanged.class,
			        new NEPEventObject(NEPEventID.USER_ADMIN_RIGHT_BOTTOM_CHANGED.name(), NEPEventParameter.ToolBarEventType.name(), ToolBarEvent.ActiveSession));
			deleteDialog.close();
		});
		deleteDialog.open();
	}
	
	@Override
	public String getPageTitle() {
		return instanceTranslate("nep.user.admin.toolbar.activeSessions");
	}
	
	@Override
	public void afterNavigation(AfterNavigationEvent event) {
	}
	
	@Override
	public void setParameter(List<String> parameters, QueryParameters queryParamerters) {
	}
}