package com.mobinets.nep.ua.ui.admin.permission;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.mobinets.nep.ua.backend.UserAdminManager;
import com.mobinets.nep.ua.ui.i18n.HasI18nMessages;
import com.mobinets.nep.ua.ui.mixins.HasMainApplication;
import com.mobinets.toolbox.ua.Performer;
import com.mobinets.toolbox.ua.PermissionItem;
import com.mobinets.toolbox.ua.PermissionItemType;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class PermissionRuleWindow extends PopupNormalWindow implements HasMainApplication , HasI18nMessages {

        private UserAdminManager userAdminMgr = getUserAdminManager();
        private TabSheet pagesTabsheet;
        private Map<String, PermissionRuleDetails> pages;
        private Performer performer;
        private VerticalLayout layout;
        private ArrayList<String> sortedList;


        public PermissionRuleWindow(Performer performer) {
                super(HasI18nMessages.translate("nep.user.admin.permission.header") +" "+ performer.toString(), HasMainApplication.getCurrent()::getExtendedClientDetails);
                this.performer = performer;
                init();
        }

        private void init() {

                layout = new VerticalLayout();
                layout.setSizeFull();

                Component page = initPage();
                layout.add(page);
                layout.setFlexGrow(1, page);

                layout.setSizeFull();
                
                this.setModal(true);
                
                layout.setSpacing(false);
                layout.setPadding(false);
                setContent(layout);
        }



        private Component initPage(){
                pagesTabsheet = new TabSheet();
                sortedList = new ArrayList<String>();
                pages = new HashMap<String, PermissionRuleDetails>();

                sortedList.add(instanceTranslate("nep.user.admin.permission.module"));
                pages.put(instanceTranslate("nep.user.admin.permission.module"), new PermissionRuleDetails(performer,null,null));

                for(PermissionItemType item : PermissionItemType.values()){
                boolean hasRelatedActions = userAdminMgr.getHasRelatedActions(item);
                Collection<PermissionItem> permissionItemsV = getPermissionItemProvider().getPermissionItems(item);
                if(hasRelatedActions && permissionItemsV!=null && permissionItemsV.size()>0){
                        sortedList.add(instanceTranslate("nep.user.admin.permission."+item.toString()));
                        pages.put(instanceTranslate("nep.user.admin.permission."+item.toString()), new PermissionRuleDetails(performer,item, permissionItemsV));
                }

                }

                if(pages!=null)
                        for(String pageId : sortedList){
                                pagesTabsheet.addTab(pages.get(pageId),pageId);
                        }

                pagesTabsheet.addSelectedChangeListener(event ->{
                        if(event.getTabSheet().getSelectedTab() instanceof PermissionRuleDetails)
                                ((PermissionRuleDetails)event.getTabSheet().getSelectedTab()).refreshPermissionsTree();

                });

                pagesTabsheet.setSizeFull();
                return pagesTabsheet;
        }
}