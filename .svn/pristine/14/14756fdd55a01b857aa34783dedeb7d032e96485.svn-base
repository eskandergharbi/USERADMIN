package com.mobinets.nep.ua.ui.event;

import java.util.ArrayList;
import java.util.List;

public enum ToolBarEvent
{
   CreateCustomerAdmin, SecuritySettings, User, Group, Action, AddNewActionCategory, AddNewPackage, Permission, Event, CreateUser, CreateGroup, TechnicalDocumentation,OrganizeTopics,Description, UserGuide,VTP, ImportGroupHierarchy, ImportUserMembership, ActiveSession;

    List<ToolBarEvent> getSubEvents()
    {
        List<ToolBarEvent> result = new ArrayList<ToolBarEvent>();
        switch (this)
        {
            case Action:
                result.add(AddNewActionCategory);
                break;
            case Event:
                break;
            case Group:
                result.add(CreateGroup);
                result.add(ImportGroupHierarchy);
                break;
            case Permission:
                break;
            case User:
                                result.add(CreateUser);
                                result.add(ImportUserMembership);
                                result.add(CreateCustomerAdmin);
                break;
            case AddNewActionCategory:
                break;
            case CreateGroup:
                break;
            case CreateUser:
                break;
            case ImportUserMembership:
                break;
            case TechnicalDocumentation:
                result.add(AddNewPackage);
                result.add(OrganizeTopics);
                break;
            case Description:
                break;
            case UserGuide:
                break;
            case VTP:
                break;
            case SecuritySettings:
                break;
            case CreateCustomerAdmin:
                break;
            case ActiveSession:
                break;
            default:
                break;
        }
        return result;
    }

}