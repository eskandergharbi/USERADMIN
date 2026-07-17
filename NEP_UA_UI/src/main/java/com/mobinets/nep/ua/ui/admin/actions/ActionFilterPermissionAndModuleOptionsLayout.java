package com.mobinets.nep.ua.ui.admin.actions;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.toolbox.ua.Action;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.PermissionItemType;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

@SuppressWarnings("serial")
public final class ActionFilterPermissionAndModuleOptionsLayout extends VerticalLayout implements HasI18nMessages{
	
	private List<PermissionItemType> permissionTypeList;
	private List<ModuleEnum> moduleEnumList;
	private final Text LINE = new Text("________________________________________________________________________________________________________");
	private Action m_action;
	private CheckboxGroup<PermissionItemType> checkboxGroup;
	private CheckboxGroup<ModuleEnum> checkboxGroup2;
	
	public ActionFilterPermissionAndModuleOptionsLayout() {
	}
	
	public Action build(Action action) {
		this.m_action = action;
		prepareMapperModelData();
		init();
		return m_action;
	}
	
	private void prepareMapperModelData() {
		moduleEnumList = this.m_action.getModuleEnums();
		permissionTypeList = this.m_action.getPermissionItemTypes();
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	private void init() {
		final String labelCaption = instanceTranslate("nep.user.admin.action.on"); //$NON-NLS-1$
		final HorizontalLayout hLayoutSupportedIn = prepareHLayout(labelCaption);
		final PermissionItemType[] permissionTypes = PermissionItemType.values();
		checkboxGroup = new CheckboxGroup<>();
		checkboxGroup.setItems(permissionTypes);
		checkboxGroup.addSelectionListener(event -> {
			final Object source = event.getValue();
			HashSet<?> objectsSet = new HashSet<>((Collection) source);
			Iterator<?> it = objectsSet.iterator();
			permissionTypeList.clear();
			while (it.hasNext())
			{
				Object current = it.next();
				if(current instanceof PermissionItemType && !permissionTypeList.contains(current))
					permissionTypeList.add((PermissionItemType) current);
			}
			consumeSelectionForModelData();
		});
		final String labelCaption2 = instanceTranslate("nep.user.admin.action.for"); //$NON-NLS-1$
		final HorizontalLayout hLayoutModules = prepareHLayout(labelCaption2);
		hLayoutSupportedIn.add(checkboxGroup);
		
		final ModuleEnum[] moduleEnums = ModuleEnum.values();
		checkboxGroup2 = new CheckboxGroup<>();
		checkboxGroup2.setItems(moduleEnums);
		checkboxGroup2.addSelectionListener(event -> {
			final Object source = event.getValue();
			HashSet<?> objectsSet = new HashSet<>((Collection) source);
			Iterator<?> it = objectsSet.iterator();
			moduleEnumList.clear();
			while (it.hasNext())
			{
				Object current = it.next();
				if(current instanceof ModuleEnum && !moduleEnumList.contains(current))
					moduleEnumList.add((ModuleEnum) current);
			}
			consumeSelectionForModelData();
		});
		hLayoutModules.add(checkboxGroup2);
		prepareCheckBoxes();
		add(hLayoutSupportedIn, LINE, hLayoutModules);
	}
	
	private void prepareCheckBoxes() {
		if(permissionTypeList != null) checkboxGroup.select(permissionTypeList);
		if(moduleEnumList != null) checkboxGroup2.select(moduleEnumList);
	}
	
	private static HorizontalLayout prepareHLayout(final String labelCaption) {
		final HorizontalLayout hLayout = new HorizontalLayout();
		hLayout.setMargin(true);
		hLayout.setSpacing(true);
		hLayout.add(new H4(labelCaption)); //$NON-NLS-1$ //$NON-NLS-2$
		return hLayout;
	}
	
	protected void consumeSelectionForModelData() {
		m_action.setModuleEnums(moduleEnumList);
		m_action.setPermissionItemTypes(permissionTypeList);
	}
}