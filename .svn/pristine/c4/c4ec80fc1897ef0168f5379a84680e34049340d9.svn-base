package com.mobinets.nep.ua.backend;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.mobinets.nep.client.app.ExceptionsUtil;
import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.toolbox.ua.PermissionItem;
import com.mobinets.toolbox.ua.PermissionItemType;

/**
 * @author chammoud
 *
 */
@Component
public class PermissionItemManager implements HasLogger{

	
	boolean nepPermissionsSupported;
	boolean wfPermissionsSupported;
	boolean fmPermissionsSupported;
	private final String uaRestBaseUrl;
	private final String nepPermissionsRestBaseUrl;
	private final String wfPermissionsRestBaseUrl;
	private final String biPermissionsRestBaseUrl;
	private final String fmPermissionsRestBaseUrl;
	
	 @Autowired
	    public PermissionItemManager(
	            @Value("${nep.permissions.supported}") boolean nepPermissionsSupported,
	            @Value("${wf.permissions.supported}") boolean wfPermissionsSupported,
	            @Value("${fm.permissions.supported}") boolean fmPermissionsSupported,
	            @Value("${ua.rest.base-url}") String uaRestBaseUrl,
	            @Value("${nep.permissions.api.rest.base-url}") String nepPermissionsRestBaseUrl,
	            @Value("${nep.wf.permissions.api.rest.base-url}") String wfPermissionsRestBaseUrl,
	            @Value("${nep.bi.permissions.api.rest.base-url}") String biPermissionsRestBaseUrl,
	            @Value("${nep.fm.permissions.api.rest.base-url}") String fmPermissionsRestBaseUrl) {
	        this.nepPermissionsSupported = nepPermissionsSupported;
	        this.wfPermissionsSupported = wfPermissionsSupported;
	        this.fmPermissionsSupported = fmPermissionsSupported;
	        this.uaRestBaseUrl = uaRestBaseUrl;
	        this.nepPermissionsRestBaseUrl = nepPermissionsRestBaseUrl;
	        this.wfPermissionsRestBaseUrl = wfPermissionsRestBaseUrl;
	        this.biPermissionsRestBaseUrl = biPermissionsRestBaseUrl;
	        this.fmPermissionsRestBaseUrl = fmPermissionsRestBaseUrl;
	    }
	
	
	
	public Set<PermissionItem> getPermissionItems(PermissionItemType itemType) {
		getLogger().debug(">>> The recieived permission Item type is: "+ itemType);
	
		Set<PermissionItem> permissionItems = (Set<PermissionItem>) new HashSet<PermissionItem>();

		switch (itemType) {
		case BUSINESSPROCESS: {
			Collection<PermissionItem> processPermissionItems = getProcessesPermissionItems();
			for (PermissionItem item : processPermissionItems) {
				item.setPermissionItemType(itemType);
				permissionItems.add(item);
			}
			break;
		}
		case TRANSFERTASKPROCESS: {
			JSONArray groups = getUAAllGroups();
			
			for(int i= 0; i< groups.length(); i++) {
				PermissionItem item = new PermissionItem();
				item.setPermissionItemType(itemType);
				item.setId(groups.getJSONObject(i).getString("groupId"));
				item.setName(groups.getJSONObject(i).getString("groupName"));
				permissionItems.add(item);
			}
			break;
		}
		case DEPLOYMENTPROCESS: {
			Collection<PermissionItem> processPermissionItems = getDeploymentsPermissionItems();
			for (PermissionItem item : processPermissionItems) {
				item.setPermissionItemType(itemType);
				permissionItems.add(item);
			}
			break;
		}
		case PROJECTS:
		case REGIONS:
		case VERSIONS:
		case ZONES:
		case CATALOG:
		case ELEMENTCUSTOMIZEDATTRIBUTE: {
			permissionItems = getNepPermissionItems(itemType);
			break;
		}
		case REPORTCUSTOMIZED: {
			Collection<PermissionItem> processPermissionItems = getReportsPermissionItems();
			for (PermissionItem item : processPermissionItems) {
				item.setPermissionItemType(itemType);
				permissionItems.add(item);
			}
			break;
		}
		case NE:
		case SITE:
		case NETYPE:
		case VENDOR:
		case TECHNOLOGY:
		case FMZONE:
		case FMREGIONS: {
			permissionItems = getFmPermissionItem(itemType);
			break;
		}
		case BIMODULES: {
			permissionItems = getBIModulesPermissionItem();
			break;
		}
		default:
			break;
		}

		return permissionItems;
	}
	
	
	
	public Set<PermissionItem> getNepPermissionItems(PermissionItemType itemType) {
		Set<PermissionItem> permissionItems = new HashSet<PermissionItem>();

		if(!nepPermissionsSupported)
			return permissionItems;
		try 
		{
			permissionItems = getNepPermission(itemType);

		}
		catch (Exception e) 
		{
			getLogger().error(">>> Error while trying to get NEP permission items");
		}
		return permissionItems;
	}

	
	public List<PermissionItem> getProcessesPermissionItems() {
		List<PermissionItem> permissionItems = new ArrayList<PermissionItem>();
		if(!wfPermissionsSupported)
			return permissionItems;
		try {
			permissionItems = getWfPermission();
		}
		catch (Exception e){
			getLogger().error(">>>> Error while trying to connect user admin to workflow API\n"+e.getMessage());
			getLogger().error(">>> Error while trying to get Workflow Processes Permission Items"+e.getMessage());
			throw new RuntimeException("System error, please contact support");
		}
		return permissionItems;
	}
	
	public List<PermissionItem> getReportsPermissionItems() {
		List<PermissionItem> permissionItems = new ArrayList<PermissionItem>();
		if(!wfPermissionsSupported)
			return permissionItems;
		try {
			permissionItems = getWfReportsPermission();	
		}
		catch (Exception e){
			getLogger().error(">>> Error while trying to get Workflow Reports Permission Items"+e.getMessage());
		}
		return permissionItems;
	}
	
	public List<PermissionItem> getDeploymentsPermissionItems(){
		List<PermissionItem> permissionItems = new ArrayList<PermissionItem>();
		if(!wfPermissionsSupported)
			return permissionItems;
		try {
			permissionItems = getWfDeploymentsPermission();	
		}
		catch (Exception e){
			getLogger().error(">>> Error while trying to get Workflow Deployments Processes Permission Items"+e.getMessage());
		}
		return permissionItems;
	}
	
	
	public Set<PermissionItem> getFmPermissionItem(PermissionItemType itemType){
		
		Set<PermissionItem> permissionItems = new HashSet<PermissionItem>();
		if(!fmPermissionsSupported)
			return permissionItems;
		try {
			
			permissionItems = getFmPermission(itemType);
		}
		catch(Exception e){
			getLogger().error(">>> Error while trying to get Workflow FM Processes Permission Items "+e.getMessage());
	   }
		return permissionItems;
	}
		
	
	
	public Set<PermissionItem> getBIModulesPermissionItem() {

		Set<PermissionItem> permissionItems = new HashSet<>();
		try {
			permissionItems = getBIMouldesPermission();
		} catch (Exception e) {
			getLogger().error(">>> Error while trying to get Bi Processes Permission Items " + e.getMessage());
		}
		return permissionItems;

	}
	
	private JSONArray getUAAllGroups(){
		JSONArray results = new JSONArray();
		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder
						.fromUriString(uaRestBaseUrl)
						.path("/idap/groups")					
						.build()
						.toUri();
	
			getLogger().info("Calling Get All UA Groups RestApi: "+uri);
			
			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);
			
			if(response.hasBody()) {
				results = new JSONArray(response.getBody());
			}
		}
		catch(Exception e) {
			getLogger().error(">>> Error while trying to get all UA groups Rest Api\n" + e.getMessage());
			getLogger().error(ExceptionsUtil.getSummaryTrace(e));
		}
		return results;
	}
	
	private Set<PermissionItem> getNepPermission(PermissionItemType itemType) {
		Set<PermissionItem> permissionItems = new HashSet<>();
		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder.fromUriString(nepPermissionsRestBaseUrl)
					.path("/permissions/services/NEP_Permissions")
					.queryParam("itemType", itemType == null ? null : itemType.name()).build().toUri();

			getLogger().info("Calling Get " + itemType + " RestApi: " + uri);

			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			if (response.hasBody()) {
				JSONArray root = new JSONArray(response.getBody());
				for (int i = 0; i < root.length(); i++) {
					PermissionItem item = new PermissionItem();
					item.setPermissionItemType(itemType);
					item.setId(root.getJSONObject(i).getString("id"));
					item.setName(root.getJSONObject(i).getString("name"));
					permissionItems.add(item);

				}
			}
		} catch (Exception e) {
			getLogger().error(">>> Error while trying to get " + itemType + " Rest Api\n" + e.getMessage());
			getLogger().error(ExceptionsUtil.getSummaryTrace(e));
		}
		return permissionItems;

	}
	
	private List<PermissionItem> getWfPermission() {

		List<PermissionItem> permissionItems = new ArrayList<PermissionItem>();
		PermissionItemType itemType = PermissionItemType.valueOf("BUSINESSPROCESS");

		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder.fromUriString(wfPermissionsRestBaseUrl)
					.path("/permissions/services/permissions/WF_Permissions/")
					.queryParam("itemType", itemType == null ? null : itemType.name()).build().toUri();

			getLogger().info("Calling Get Workflow Processes Permission Items RestApi: " + uri);

			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			if (response.hasBody()) {
				JSONArray root = new JSONArray(response.getBody());
				for (int i = 0; i < root.length(); i++) {
					PermissionItem item = new PermissionItem();
					item.setId(root.getJSONObject(i).getString("id"));
					item.setName(root.getJSONObject(i).getString("name"));
					permissionItems.add(item);

				}
			}
		} catch (Exception e) {
			getLogger().error(">>> Error while trying to get Workflow Processes Permission Items RestApi\n" + e.getMessage());
			getLogger().error(ExceptionsUtil.getSummaryTrace(e));
		}
		return permissionItems;

	}
	
	private List<PermissionItem> getWfReportsPermission() {

		List<PermissionItem> permissionItems = new ArrayList<PermissionItem>();
		PermissionItemType itemType = PermissionItemType.valueOf("REPORTCUSTOMIZED");

		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder.fromUriString(wfPermissionsRestBaseUrl)
					.path("/permissions/services/permissions/WF_Permissions/")
					.queryParam("itemType", itemType == null ? null : itemType.name()).build().toUri();

			getLogger().info("Calling Get Workflow Reports Processes Permission Items RestApi: " + uri);

			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			if (response.hasBody()) {
				JSONArray root = new JSONArray(response.getBody());
				for (int i = 0; i < root.length(); i++) {
					PermissionItem item = new PermissionItem();
					item.setId(root.getJSONObject(i).getString("id"));
					item.setName(root.getJSONObject(i).getString("name"));
					permissionItems.add(item);

				}
			}
		} catch (Exception e) {
			getLogger().error(">>> Error while trying to get Workflow Reports Processes Permission Items RestApi\n" + e.getMessage());
			getLogger().error(ExceptionsUtil.getSummaryTrace(e));
		}
		return permissionItems;

	}
	
	
	private List<PermissionItem> getWfDeploymentsPermission() {

		List<PermissionItem> permissionItems = new ArrayList<PermissionItem>();
		PermissionItemType itemType = PermissionItemType.valueOf("DEPLOYMENTPROCESS");

		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder.fromUriString(wfPermissionsRestBaseUrl)
					.path("/permissions/services/permissions/WF_Permissions/")
					.queryParam("itemType", itemType == null ? null : itemType.name()).build().toUri();

			getLogger().info("Calling Get Workflow Deployments Processes Permission Items RestApi: " + uri);

			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			if (response.hasBody()) {
				JSONArray root = new JSONArray(response.getBody());
				for (int i = 0; i < root.length(); i++) {
					PermissionItem item = new PermissionItem();
					item.setId(root.getJSONObject(i).getString("id"));
					item.setName(root.getJSONObject(i).getString("name"));
					permissionItems.add(item);

				}
			}
		} catch (Exception e) {
			getLogger().error(">>> Error while trying to get Workflow Deployments Processes Permission Items RestApi\n" + e.getMessage());
			getLogger().error(ExceptionsUtil.getSummaryTrace(e));
		}
		return permissionItems;

	}
	
	
	private Set<PermissionItem> getBIMouldesPermission(){
		Set<PermissionItem> permissionItems = new HashSet<PermissionItem>();
		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder.fromUriString(biPermissionsRestBaseUrl)
					.path("/permissions/services/permissions/BI_Permissions")
					.build().toUri();

			getLogger().info("Calling Get BI Processes Permission Items RestApi: " + uri);

			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			if (response.hasBody()) {
				JSONArray root = new JSONArray(response.getBody());
				for (int i = 0; i < root.length(); i++) {
					PermissionItem item = new PermissionItem();
					item.setPermissionItemType(PermissionItemType.valueOf(root.getJSONObject(i).get("permissionItemType").toString()));
					item.setId(root.getJSONObject(i).getString("id"));
					item.setName(root.getJSONObject(i).getString("name"));
					permissionItems.add(item);

				}
			}
		} catch (Exception e) {
			getLogger().error(">>> Error while trying to get BI Processes Permission Items RestApi\n" + e.getMessage());
			getLogger().error(ExceptionsUtil.getSummaryTrace(e));
		}
		return permissionItems;
		
	}
	
	
	public Set<PermissionItem> getFmPermission(PermissionItemType itemType){
		Set<PermissionItem> permissionItems = new HashSet<PermissionItem>();
		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder.fromUriString(fmPermissionsRestBaseUrl)
					.path("/permissions/services/permissions/FM_Permissions")
					.queryParam("itemType", itemType == null ? null : itemType.name()).build().toUri();

			getLogger().info("Calling Get FM Processes Permission Items RestApi: " + uri);

			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			if (response.hasBody()) {
				JSONArray root = new JSONArray(response.getBody());
				for (int i = 0; i < root.length(); i++) {
					PermissionItem item = new PermissionItem();
					item.setPermissionItemType(PermissionItemType.valueOf(root.getJSONObject(i).get("permissionItemType").toString()));
					item.setId(root.getJSONObject(i).getString("id"));
					item.setName(root.getJSONObject(i).getString("name"));
					permissionItems.add(item);

				}
			}
		} catch (Exception e) {
			getLogger().error(">>> Error while trying to get Workflow Processes Permission Items RestApi\n" + e.getMessage());
			getLogger().error(ExceptionsUtil.getSummaryTrace(e));
		}
		return permissionItems;
	}
	
	
}

