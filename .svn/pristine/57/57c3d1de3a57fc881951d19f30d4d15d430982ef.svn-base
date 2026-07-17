package com.mobinets.nep.ua.backend.security.nep;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;

import org.apache.log4j.Logger;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;

import com.mobinets.nep.ua.backend.security.LiveUsersCache;
import com.mobinets.nep.ua.backend.security.LoggedInUserDetails;
import com.mobinets.toolbox.ua.ModuleAccessEnum;
import com.mobinets.toolbox.ua.ModuleEnum;

/**
 * Save the UserDetails of the logged in users
 * 
 * @author radhami
 */
public class NepCacheSB implements AdminCache, LiveUsersCache {
	
	private HashMap<String, UserDetails> map = new HashMap<String, UserDetails>();
	
	private HashMap<String, Integer> moduleConnectedCount = new HashMap<String, Integer>();
	
	private HashMap<String, Integer> mSize = new HashMap<String, Integer>();
	private Double keepAliveTimeOut;
	private static final Logger log= Logger.getLogger(NepCacheSB.class.getName());

	
	public UserDetails getUserFromCache(String username) {
		if(map.containsKey(username))
		{
			return map.get(username);
		}
		return null;
	}
	
	public void putUserInCache(UserDetails user) {
		
		
		try
		{
			checkCache(user);
		}
		catch(SessionAuthenticationException exception)
		{
			return;
		}
		LoggedInUserDetails loggedInUserDetails = (LoggedInUserDetails)user;
		
		map.put(user.getUsername(), user);
		
//		((Appuser) user).setLastCheckDate(new Date());
		
		loggedInUserDetails.setLastCheckDate(new Date());
		
		for(ModuleEnum module : ModuleEnum.values())
		{
			
		    ModuleAccessEnum moduleAccess = loggedInUserDetails.getUserPermissionCache().getAccessRole(module);
		    if(moduleAccess != ModuleAccessEnum.NO_ACCESS)
		    {
		        Integer count = moduleConnectedCount.get(module.name());
		        if(count == null)
		            count = 1;
		        else
		            count++;
		        moduleConnectedCount.put(module.name(), count);
		    }
		}
		
//		Appauthority appauthority = (Appauthority) ((Appuser) user).getAccessKey();
//		appauthority.setKey(UUID.randomUUID().toString());
		
	}
	
	public boolean checkCache(UserDetails user)  throws SessionAuthenticationException {
		
		ArrayList<String> listofName = new ArrayList<String>();
		for (UserDetails userDetails : map.values()) {
			LoggedInUserDetails appuser = (LoggedInUserDetails) userDetails;
			if(((new Date()).getTime()-appuser.getLastCheckDate().getTime())>=keepAliveTimeOut){
				listofName.add(appuser.getUsername());
    			continue;
			}
		}
		for (String name : listofName) {
			log.debug("The user '"+name+"' is detected having his keepalive with timeout, and will be removed from the NEP server cache");
			removeUserFromCache(name);
		}
		
        for(ModuleEnum module : ModuleEnum.values())
        {
            Integer maxAllowed = mSize.get(module.name());
            //In case no restriction specified in mSize hash
            //for this module, check for the other modules.
            if(maxAllowed == null)
                continue;
            Integer currentConnectedUserToThisModule = moduleConnectedCount.get(module.name());
            if(currentConnectedUserToThisModule == null)
                continue;
		    ModuleAccessEnum moduleAccess = ((LoggedInUserDetails) user).getUserPermissionCache().getAccessRole(module);
		    if(moduleAccess != ModuleAccessEnum.NO_ACCESS && currentConnectedUserToThisModule >= maxAllowed)
		    	throw new SessionAuthenticationException("The Maximum number of " + module.name() + " is exceeded!");
        }
		
		return true;
	}
	
	public void removeUserFromCache(String username) {
		UserDetails user = map.get(username);
		map.remove(username);
		if(user == null)
			return;
        for(ModuleEnum module : ModuleEnum.values())
        {
            ModuleAccessEnum moduleAccess = ((LoggedInUserDetails) user).getUserPermissionCache().getAccessRole(module);
            if(moduleAccess != ModuleAccessEnum.NO_ACCESS)
            {
                Integer count = moduleConnectedCount.get(module.name());
                count--;
                moduleConnectedCount.put(module.name(), count);
            }
        }

	}
	
	public void setmSize(HashMap<String, Integer> mSize) {
		this.mSize = mSize;
	}
	
	public HashMap<String, Integer> getmSize() {
		return mSize;
	}
	
	public Double getKeepAliveTimeOut() {
    	return keepAliveTimeOut;
    }

	public void setKeepAliveTimeOut(Double keepAliveTimeOut) {
    	this.keepAliveTimeOut = keepAliveTimeOut;
    }

	public Collection<String> getConnnectedUsers() {
		return new HashSet<String>(map.keySet());
	}

	public int getNumberOfConnectedUsers() {
		return map.size();
	}

    public String getCacheTrace()
    {
        try
        {
            StringBuffer sb = new StringBuffer();
            sb.append("\nActive users: ");
            for(String username : map.keySet())
            {
                String usernamePlusPermissions = getUsernamePlusPermissions(username);
                sb.append(usernamePlusPermissions);
                sb.append(" ");
            }
            
            sb.append("\n");
            
            String licenseTokens = getModuleCountTokens(moduleConnectedCount);
            sb.append("License tokens: ");
            sb.append(licenseTokens);
            
            String licenseMaxTokens = getModuleCountTokens(mSize);
            sb.append("License limitation: ");
            sb.append(licenseMaxTokens);
        
            return sb.toString();
        }
        catch(Throwable th)
        {
            return th.getMessage();
        }
    }

    private String getModuleCountTokens(HashMap<String, Integer> moduleToCount)
    {
        ArrayList<String> keys = new ArrayList<String>(moduleToCount.keySet());
        int k = keys.size();
        
        String res = "";
        
        for(int i = 0; i < k; i++)
        {
            String key = keys.get(i);
            Integer value = moduleToCount.get(key);
            res += value + " " + key;
            if(i != k - 1)
                res += "+";           
        }
        return res;
    }

    private String getUsernamePlusPermissions(String username)
    {
        UserDetails user = map.get(username);
        if(user == null)
            return "[null!!]";
        ArrayList<ModuleEnum> allowedModules = new ArrayList<ModuleEnum>();
        for(ModuleEnum module : ModuleEnum.values())
        {
            ModuleAccessEnum moduleAccess = ((LoggedInUserDetails) user).getUserPermissionCache().getAccessRole(module);
            if(moduleAccess != ModuleAccessEnum.NO_ACCESS)
            {
                allowedModules.add(module);
            }
        }
        return username + "(" + getModulesString(allowedModules) + ")";
    }

    private String getModulesString(ArrayList<ModuleEnum> allowedModules)
    {
        int k = allowedModules.size();
        String res = "";
        for(int i = 0; i < k; i++)
        {
            res += allowedModules.get(i).name();
            if(i != k - 1)
                res += "+";
        }
        return res;
    }
	
}