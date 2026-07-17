/**
 * 
 */
package com.mobinets.nep.ua.ui.admin.permission;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.HasSize;
import com.vaadin.flow.component.HasStyle;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.function.SerializableConsumer;
import com.vaadin.flow.function.SerializableSupplier;
import com.vaadin.flow.shared.Registration;


/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 *
 * @author majouz
 */
public class TabSheet extends Composite<VerticalLayout> implements HasSize, HasStyle{

	private final Tabs tabs;	
	private final VerticalLayout content;
	protected Component selected;
	protected final Map<Tab, SerializableSupplier<Component>> tabsToSuppliers = new HashMap<>();
	protected SerializableConsumer<Tab> tabCloseListener;
	
	
	private final Map<Tab, Component> tabsToPages = new HashMap<>();
	private final Div pages = new Div();
	private Set<Component> pagesShown = new HashSet<>();
	
	public TabSheet() {
        tabs = new Tabs();        
        content = new VerticalLayout();
		content.setSizeFull();
        
        tabs.addSelectedChangeListener(event -> {
            Tab selectedTab = tabs.getSelectedTab();            
            select(selectedTab);
        });
        
        getContent().setSpacing(false);
        getContent().setPadding(false);
        getContent().setSizeFull();
		getContent().add(tabs, content);

	}
	
	
	public Tab addTab(Component page, String caption) {
		return add(page, caption);
    }
	
	public Tab addTab(Component page, String caption, boolean closable) {
		return add(page, caption, closable);
    }

		
	public Registration addSelectedChangeListener(
            ComponentEventListener<SelectedTabChangeEvent> listener) {
        return addListener(SelectedTabChangeEvent.class, listener);
    }
	
	
	public Component getSelectedTab(){
		SerializableSupplier<Component> supplier = tabsToSuppliers.get(tabs.getSelectedTab());
		if (supplier != null) {
			return supplier.get();
		}
		return null;
	}
	
	public Optional<Tab> getTab(Class<? extends Component> compClass){
		return tabsToSuppliers.entrySet().stream()
				.filter(e -> e.getValue().getClass().equals(compClass))
				.findFirst()
				.map(e -> Optional.of(e.getKey()))
				.orElse(Optional.empty());
	}
	
	public Optional<Tab> getTab(Component c){
		return tabsToSuppliers.entrySet().stream()
				.filter(e -> e.getValue() == c)
				.findFirst()
				.map(e -> Optional.of(e.getKey()))
				.orElse(Optional.empty());
	}
	
    public static class SelectedTabChangeEvent extends ComponentEvent<TabSheet> {    	
		private static final long serialVersionUID = -2774547595812890514L;
		
		private final Component selectedTab;
        public SelectedTabChangeEvent(TabSheet source, Component selectedTab, boolean fromClient) {
            super(source, fromClient);
            this.selectedTab = selectedTab;
        }
        
        public Component getSelectedTab() {
			return selectedTab;
		}
        
        public TabSheet getTabSheet(){
        	return getSource();
        }
    }
    
    
    
    public void select(Tab tab) {
        SerializableSupplier<Component> supplier = tabsToSuppliers.get(tab);

        if (supplier != null) {
            Component component = supplier.get();

            VerticalLayout wrapper = new VerticalLayout(component);
            wrapper.setMargin(false);
            wrapper.setPadding(false);
            wrapper.setSizeFull();

            content.removeAll();
            content.add(wrapper);

            tabs.setSelectedTab(tab);
            selected = wrapper;
            fireEvent(new SelectedTabChangeEvent(this, component, false));
        } else {
            content.remove(selected);
        }
    }

    public Tab add(Component component, String caption) {
        return add(component, caption, false);
    }

    public Tab add(Component component, String caption, boolean closable) {
        return add(() -> component, caption, closable);
    }

    public void add(Component component, Tab tab) {
        add(() -> component, tab);
    }

    public Tab add(SerializableSupplier<Component> componentSupplier, String caption) {
        return add(componentSupplier, caption, false);
    }

    public Tab add(SerializableSupplier<Component> componentSupplier, String caption, boolean closable) {
        HorizontalLayout tabLayout = new HorizontalLayout(new Text(caption));
        tabLayout.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        tabLayout.setSpacing(false);
        Tab tab = new Tab(tabLayout);

        if (closable) {
            Span close = new Span(VaadinIcon.CLOSE_SMALL.create());
            tabLayout.add(close);
            close.addClickListener(e -> remove(tab));
        }

        add(componentSupplier, tab);
        return tab;
    }

    public void add(SerializableSupplier<Component> componentSupplier, Tab tab) {
        tabsToSuppliers.put(tab, componentSupplier);
        tabs.add(tab);

        if (tabsToSuppliers.size() == 1) {
            select(tab);
        }
    }

    public void remove(Tab tab) {
        tabs.remove(tab);
        tabsToSuppliers.remove(tab);
        select(tabs.getSelectedTab());

        if (tabCloseListener != null) {
            tabCloseListener.accept(tab);
        }
    }
    
    public void removeComponent(Component c){
    	getTab(c).ifPresent(t -> remove(t));
    }

    public void setTabCloseListener(SerializableConsumer<Tab> listener) {
        this.tabCloseListener = listener;
    }

}
