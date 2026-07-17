package com.mobinets.nep.ua.backend.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import javax.naming.directory.DirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.ldap.Control;
import javax.naming.ldap.InitialLdapContext;
import javax.naming.ldap.LdapContext;
import javax.naming.ldap.PagedResultsControl;
import javax.naming.ldap.PagedResultsResponseControl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserInformation;
import com.mobinets.toolbox.ua.UserMembership;
import com.mobinets.toolbox.ua.UserTypeEnum;

public class LDAPManager {
	private static final Logger log = LoggerFactory.getLogger(LDAPManager.class);
	private static final boolean FECTCH_USERS_PAGE_BY_PAGE = true;
	private static final int LDAP_SEARCH_PAGE_SIZE = 1000;
	
	private String serverAddress;
	private String managerDN;
	private String managerPassword;
	private String userSearchBase;
	private String userSearchFilter;
	private String groupSearchBase;
	private String groupSearchfilter = "(objectclass=group)";
	
	public enum ConnectionResult{ LDAP_CONNECTION_FAILED, BAD_LDAP_CREDENTIALS, LDAP_LOGIN_SUCCESS}
	private LDAPManager() {

	}

	static LDAPManager instance = new LDAPManager();

	public static LDAPManager getInstance() {
		return instance;
	}

	public void setConnectionSettings(String serverAddress, String managerDN, String managerPassword, String userSearchBase,String userSearchFilter, String groupSearchBase){
		this.serverAddress = serverAddress;
		this.managerDN = managerDN;
		this.managerPassword = managerPassword;
		this.userSearchBase = userSearchBase;
		this.userSearchFilter = userSearchFilter;
		this.groupSearchBase = groupSearchBase;
	}
	
	public boolean tryConnect() {
		return testConnect(serverAddress, managerDN, managerPassword);
	}

	public boolean testConnect(String server_address, String distinguish_name, String password) {
		try {
			LdapContext ctx = connect(server_address, distinguish_name, password);
			if(ctx == null)
				return false;
			ctx.close();
			return true;
		} catch (NamingException e) {
			log.warn(e.getMessage(),e);
			return true;
		}
	}
	
	private LdapContext connect(String server_address, String distinguish_name, String password) {
		Properties env = new Properties();
		env.put(DirContext.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
		env.put(DirContext.PROVIDER_URL, server_address);

		env.put(DirContext.SECURITY_PRINCIPAL, distinguish_name);
		env.put(DirContext.SECURITY_CREDENTIALS, password);
		
		try {
			LdapContext ctx = new InitialLdapContext(env, null);
			return ctx;
		} catch (NamingException e) {
			log.error(e.getMessage(),e);
			return null;
		}
	}

	public ConnectionResult login(String username, String password) {
		boolean con = tryConnect();
		if (con == false) {
			return ConnectionResult.LDAP_CONNECTION_FAILED;
		} else {
			User user = getUserByUserName(username);
			if (user == null) {
				return ConnectionResult.BAD_LDAP_CREDENTIALS;
			}
			String dn = user.getUserInformation().getDn();
			
			return testConnect(serverAddress, dn, password) ?
				ConnectionResult.LDAP_LOGIN_SUCCESS : ConnectionResult.BAD_LDAP_CREDENTIALS;
		}

	}

	private LdapContext openConnection() {
		return connect(serverAddress, managerDN, managerPassword);
	}
	
	private boolean isAccountDisabled(SearchResult result) {
		
		Attributes attribs = result.getAttributes();

		// This is an AD-Specific disabled check
		int userAccountControl = 0;
		try {
			Attribute uACattrib = attribs.get("userAccountControl");
			if (uACattrib != null) {
				String userAccountControlString = (String) uACattrib.get();
				int radix = 10;
				if (userAccountControlString.toLowerCase().startsWith("0x")) {
					radix = 16;
					userAccountControlString = userAccountControlString.substring(2,
							userAccountControlString.length());
				}
				if (userAccountControlString != null) {
					userAccountControl = Integer.parseInt(userAccountControlString, radix);
				}
			}
		} catch (NumberFormatException e2) {
			log.error(e2.getMessage(),e2);
		} catch (NamingException e2) {
			log.error(e2.getMessage(),e2);
		}
		boolean isDisabled = ((userAccountControl & 0x2) != 0);
		// End AD-Specific disabled check
		
		// DEX-specific check for extensionAttributre14
		if (!isDisabled) {
			Attribute extensionAttribute = attribs.get("extensionAttribute14");
			if (extensionAttribute != null) {
				Object extension = null;
				try {
					extension = extensionAttribute.get();
				} catch (NamingException e) {
					log.warn(e.getMessage(),e);
				}
				if ((extension != null) && (extension instanceof String)
						&& (((String) extension).toLowerCase().indexOf("disable") >= 0)) {
					isDisabled = true;
				}
			}
		}
		// END DEX-specific check for extensionAttributre14

		// Fedora-DS/IPlanet check
		if (!isDisabled) {
			Attribute accountLockAttribute = attribs.get("nsAccountLock");
			if (accountLockAttribute != null) {
				isDisabled = true;
			}
		}
		// End Fedora-DS/IPlanet check
		return isDisabled;
	}
	
	private User toUser(SearchResult result, boolean return_null_if_account_disabled) {
		if(result == null)
			return null;

		if(return_null_if_account_disabled && isAccountDisabled(result))
			return null;
		
		UserInformation userInformation = null;
		Attributes attrs = result.getAttributes();
		if (attrs != null) {
			userInformation = new UserInformation();
			if (attrs.get("mail") != null) {
				String f = ("" + (attrs.get("mail")));
				String[] y = f.split(":", 3);
				userInformation.setEmail(y[1].trim());
			}
			if (attrs.get("givenName") != null) {
				String f = ("" + attrs.get("givenName"));
				String[] y = f.split(":", 3);
				userInformation.setFirstName(y[1].trim());
			}
			if (attrs.get("sn") != null) {
				String f = ("" + attrs.get("sn"));
				String[] y = f.split(":", 3);
				userInformation.setLastName(y[1].trim());
			}
			if(attrs.get("distinguishedName") != null) {
				String f = "" + attrs.get("distinguishedName");
				String[] y = f.split(":", 3);
				userInformation.setDn(y[1].trim());
			}
		}
		Attribute a = attrs.get("sAMAccountName");
		if (a != null) {
			String f = ("" + a);
			String[] y = f.split(":", 3);
			y[1] = y[1].trim();
			User user = new User(y[1], y[1], userInformation, UserTypeEnum.REGULAR_USER);
			return user;
		}
		return null;
	}
	
	private List<UserMembership> toUserMemberships(SearchResult result, boolean return_null_if_account_disabled) {
		List<UserMembership> res = new ArrayList<>();
		
		if(result == null)
			return res;

		if(return_null_if_account_disabled && isAccountDisabled(result))
			return res;
		
		UserInformation userInformation = null;
		Attributes attrs = result.getAttributes();
		if (attrs != null) {
			userInformation = new UserInformation();
			if (attrs.get("mail") != null) {
				String f = ("" + (attrs.get("mail")));
				String[] y = f.split(":", 3);
				userInformation.setEmail(y[1].trim());
			}
			if (attrs.get("givenName") != null) {
				String f = ("" + attrs.get("givenName"));
				String[] y = f.split(":", 3);
				userInformation.setFirstName(y[1].trim());
			}
			if (attrs.get("sn") != null) {
				String f = ("" + attrs.get("sn"));
				String[] y = f.split(":", 3);
				userInformation.setLastName(y[1].trim());
			}
			if(attrs.get("distinguishedName") != null) {
				String f = "" + attrs.get("distinguishedName");
				String[] y = f.split(":", 3);
				userInformation.setDn(y[1].trim());
			}
		}
		
		Attribute a = attrs.get("sAMAccountName");
		if (a != null) {
			String f = ("" + a);
			String[] y = f.split(":", 3);
			y[1] = y[1].trim();
			User user = new User(y[1], y[1], userInformation, UserTypeEnum.REGULAR_USER);
			List<Group> groups= getUsersGroups(result);
			if(groups!=null &&!groups.isEmpty()){
				for (Group group : groups) {
					res.add(new UserMembership(group, user));
				}
			}
		}
		
		return res;
	}

	private List<User> getAllUsersPaged() {
		List<User> users = new ArrayList<>();
		try {
			LdapContext ctx = openConnection();

			PagedResultsControl prc = new PagedResultsControl(LDAP_SEARCH_PAGE_SIZE, false);
			ctx.setRequestControls(new Control[] { prc });

			SearchControls ctls = new SearchControls();
			ctls.setReturningObjFlag(true);
			ctls.setSearchScope(SearchControls.SUBTREE_SCOPE);
			byte[] b = null;
			do {
				List<User> nextUsers = getNextUsers(ctx, ctls);
				users.addAll(nextUsers);
				Control[] prrcs = (Control[]) ctx.getResponseControls();
				PagedResultsResponseControl prrc = null;
				for (int prrcNum = 0; prrcNum < prrcs.length; prrcNum++) {
					if (prrcs[prrcNum] instanceof PagedResultsResponseControl) {
						prrc = (PagedResultsResponseControl) prrcs[0];
					}
				}
				if (prrc != null) {
					b = prrc.getCookie();
					if (b != null) {
						ctx.setRequestControls(
								new Control[] { new PagedResultsControl(LDAP_SEARCH_PAGE_SIZE, b, Control.CRITICAL) });
					}
				}
			} while ((b != null));
		} catch (IOException e) {
			log.error(e.getMessage(),e);
		} catch (NamingException e) {
			log.error(e.getMessage(),e);
		}
		return users;
	}

	private List<User> getNextUsers(LdapContext ctx, SearchControls ctls) throws NamingException {
		List<User> users = new ArrayList<>();
		
		NamingEnumeration namingEnum = ctx.search(userSearchBase, userSearchFilter, ctls);
		while (namingEnum.hasMoreElements()) {
			SearchResult result = (SearchResult) namingEnum.nextElement();
			User user = toUser(result, true);
			if(user != null)
				users.add(user);
		}
		return users;
	}

	private List<User> getAllUsersDirect() {
		List<User> users = new ArrayList<User>();
		DirContext context = openConnection();
		if (context != null) {
			try {
				SearchControls searchCtrls = new SearchControls();
				searchCtrls.setSearchScope(SearchControls.SUBTREE_SCOPE);

				List<SearchResult> list = new ArrayList<>();

				NamingEnumeration values = context.search(userSearchBase, userSearchFilter,
						searchCtrls);
				while (values.hasMoreElements()) {
					SearchResult result = (SearchResult) values.next();
					if (result != null)
						list.add(result);
				}
				if (!list.isEmpty()) {
					for (SearchResult result : list) {
						User user = toUser(result, true);
						if(user != null)
							users.add(user);
					}
				}

				context.close();
				return users;
			} catch (NamingException e) {
				log.error(e.getMessage(),e);
			}
		}
		return users;
	}
	
	
	public List<UserMembership> getAllUsersMemberships(){
		List<UserMembership> userMemberships = new ArrayList<UserMembership>();
		DirContext context = openConnection();
		if (context != null) {
			try {
				SearchControls searchCtrls = new SearchControls();
				searchCtrls.setSearchScope(SearchControls.SUBTREE_SCOPE);

				List<SearchResult> list = new ArrayList<>();

				NamingEnumeration values = context.search(userSearchBase, userSearchFilter,
						searchCtrls);
				while (values.hasMoreElements()) {
					SearchResult result = (SearchResult) values.next();
					if (result != null)
						list.add(result);
				}
				if (!list.isEmpty()) {
					for (SearchResult result : list) {
						userMemberships.addAll(toUserMemberships(result, true));
					}
				}

				context.close();
				return userMemberships;
			} catch (NamingException e) {
				log.error(e.getMessage(),e);
			}
		}
		return userMemberships;
	}
	 

	public List<User> getLDAPusers() {
		if(FECTCH_USERS_PAGE_BY_PAGE)
			return getAllUsersPaged();
		else
			return getAllUsersDirect();
	}
	
	public List<Group> getLDAPGroups() {
		if(FECTCH_USERS_PAGE_BY_PAGE)
			return getLDAPGrouposPaged();
		else
			return getLDAPGroupsOld();
	}
	
	public User getUserByUserName(String username) {
		User user = null;
		if (username != null) {
			SearchResult result = searchUserByUserName(username);
			user = toUser(result, false);
		}
		return user;
	}

	private SearchResult searchUserByUserName(String username) {
		SearchResult result= searchUserByUserName(username,"sAMAccountName");
		if(result==null)
			result = searchUserByUserName(username,"cn");
		return result;
	}

	private SearchResult searchUserByUserName(String username,String filterName) {
		username = username.trim();
		DirContext context = openConnection();
		if (context != null) {
			try {
				SearchControls searchCtrls = new SearchControls();
				searchCtrls.setSearchScope(SearchControls.SUBTREE_SCOPE);
				String filter = "("+filterName+"=" + username + ")";
				List<SearchResult> list = new ArrayList<>();
				NamingEnumeration values = context.search(userSearchBase, filter,
						searchCtrls);
				while (values.hasMoreElements()) {
					SearchResult result = (SearchResult) values.next();
					if (result != null)
						list.add(result);
				}
				context.close();
				if(list.isEmpty())
					return null;
				return list.get(0);
			} catch (NamingException e) {
				log.error(e.getMessage(),e);
			}
		}
		return null;
	}

	public List<Group> getLDAPuserGroups(String username) {
		SearchResult result = searchUserByUserName(username);
		return getUsersGroups(result);
	}
	
	
	private List<Group> getUsersGroups(SearchResult result){
		List<String> list = new ArrayList<>();
		List<Group> groups = new ArrayList<Group>();
		if (result != null) {
			Attributes atts = result.getAttributes();
			Attribute a = atts.get("memberOf");
			if (a != null) {
				for (int i = 0; i < a.size(); i++) {
					try {
						String h = ("" + a.get(i));
						h = h.replaceAll(",", "=");
						String[] y = h.split("=");
						list.add(y[1]);
					} catch (NamingException e) {
						e.printStackTrace();
					}
				}
				if (!list.isEmpty() && list != null) {
					for (int i = 0; i < list.size(); i++) {
						Group g = new Group(list.get(i), list.get(i));
						groups.add(g);
					}
					return groups;
				}
			}
		}
		return groups;
	}

	public List<Group> getLDAPGroupsOld() {
		List<Group> groups = new ArrayList<Group>();
		DirContext context = openConnection();
		if (context != null) {
			try {

				SearchControls searchCtrls = new SearchControls();
				searchCtrls.setSearchScope(SearchControls.SUBTREE_SCOPE);
				List<SearchResult> list = new ArrayList<>();
				NamingEnumeration values = context.search(groupSearchBase, groupSearchfilter, searchCtrls);
				while (values.hasMoreElements()) {
					SearchResult result = (SearchResult) values.next();
					if (result != null)
						list.add(result);
				}
				context.close();
				if (!list.isEmpty()) {
					for (SearchResult result : list) {
						Attributes attrs = result.getAttributes();
						if (attrs != null) {
							Attribute a = attrs.get("cn");
							if (a != null) {
								String f = ("" + a);
								String[] y = f.split(":", 3);
								y[1] = y[1].trim();
								Group group = new Group(y[1], y[1]);
								groups.add(group);
							}
						}
					}
				}
			} catch (NamingException e) {
				log.error(e.getMessage(),e);
			}
		}

		return groups;
	}

	public Group getGroupByName(String commonName) {

		commonName = commonName.trim();
		DirContext context = openConnection();
		if (context != null) {
			try {

				SearchControls searchCtrls = new SearchControls();
				searchCtrls.setSearchScope(SearchControls.SUBTREE_SCOPE);
				String filter = "(&(objectclass=group)(cn=" + commonName + "))";
				List<SearchResult> list = new ArrayList<>();
				NamingEnumeration values = context.search(groupSearchBase, filter, searchCtrls);
				while (values.hasMoreElements()) {
					SearchResult result = (SearchResult) values.next();
					if (result != null)
						list.add(result);
				}
				context.close();
				Group group = null;
				if (!list.isEmpty()) {
					SearchResult result = list.get(0);
					Attributes attrs = result.getAttributes();
					Attribute a = attrs.get("cn");
					if (a != null) {
						String f = ("" + a);
						String[] y = f.split(":", 3);
						y[1] = y[1].trim();
						group = new Group(y[1], y[1]);
					}
				}
				return group;
			} catch (NamingException e) {
				log.error(e.getMessage(),e);
			}
		}
		return null;
	}

	private SearchResult getGroupByName2(String commonName) {


		DirContext context = openConnection();
		if (context != null) {
			try {

				SearchControls searchCtrls = new SearchControls();
				searchCtrls.setSearchScope(SearchControls.SUBTREE_SCOPE);
				String filter = "(&(objectclass=group)(cn=" + commonName + "))";
				List<SearchResult> list = new ArrayList<>();
				NamingEnumeration values = context.search(groupSearchBase, filter, searchCtrls);
				while (values.hasMoreElements()) {
					SearchResult result = (SearchResult) values.next();
					if (result != null)
						list.add(result);
				}
				context.close();
				if(list.size()>0)
					return list.get(0);
			} catch (NamingException e) {
				log.error(e.getMessage(),e);
			}
		}
		return null;
	}

	public List<User> getLDAPgroupUsers(String commonName) {
		List<String> list = new ArrayList<>();
		List<User> users = new ArrayList<User>();
		SearchResult result = getGroupByName2(commonName);
		if (result != null) {
			Attributes atts = result.getAttributes();
			Attribute a = atts.get("member");
			if (a != null) {
				for (int i = 0; i < a.size(); i++) {
					try {
						String h = ("" + a.get(i));
						h = h.replaceAll(",", "=");
						String[] y = h.split("=");
						list.add(y[1]);
					} catch (NamingException e) {
						log.error(e.getMessage(),e);
					}
				}
				if (!list.isEmpty() && list != null) {
					for (int i = 0; i < list.size(); i++) {
						User u = new User(list.get(i), list.get(i));
						users.add(u);
					}
				}
				return users;
			}
		}
		return users;
	}

	public List<Group> getLDAPGrouposPaged() {
		List<Group> result = new ArrayList<>();
		try {
			LdapContext ctx = openConnection();
			
			PagedResultsControl prc = new PagedResultsControl(LDAP_SEARCH_PAGE_SIZE, false);
			ctx.setRequestControls(new Control[] { prc });

			SearchControls ctls = new SearchControls();
			ctls.setReturningObjFlag(true);
			ctls.setSearchScope(SearchControls.SUBTREE_SCOPE);
			byte[] b = null;
			do {
				List<Group> groups =  getNextGroups(ctx, ctls);
				if(groups!= null)
					result.addAll(groups);
				
				Control[] prrcs = (Control[]) ctx.getResponseControls();
				PagedResultsResponseControl prrc = null;
				for (int prrcNum = 0; prrcNum < prrcs.length; prrcNum++) {
					if (prrcs[prrcNum] instanceof PagedResultsResponseControl) {
						prrc = (PagedResultsResponseControl) prrcs[0];
					}
				}
				if (prrc != null) {
					b = prrc.getCookie();
					if (b != null) {
						ctx.setRequestControls(new Control[] { new PagedResultsControl(LDAP_SEARCH_PAGE_SIZE, b, Control.CRITICAL) });
					}
				}
			} while ((b != null));
		} catch (IOException e) {
			log.error(e.getMessage(),e);
		} catch (NamingException e) {
			log.error(e.getMessage(),e);
		}
		return result;
	}

	private List<Group> getNextGroups(LdapContext ctx, SearchControls ctls) throws NamingException {
		List<Group> groups = new ArrayList<>();

		NamingEnumeration namingEnum = ctx.search(groupSearchBase, groupSearchfilter, ctls);
		while (namingEnum.hasMoreElements()) {
			SearchResult result = (SearchResult) namingEnum.nextElement();
			Attributes attrs = result.getAttributes();
			if (attrs != null) {
				Attribute a = attrs.get("cn");
				if (a != null) {
					String f = ("" + a);
					String[] y = f.split(":", 3);
					y[1] = y[1].trim();

					groups.add(new Group(y[1], y[1]));
				}
			}
		}
		return groups;
	}
}
