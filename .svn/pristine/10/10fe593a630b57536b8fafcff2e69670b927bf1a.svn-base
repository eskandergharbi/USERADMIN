package com.mobinets.nep.ua.ui.identity;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import javax.servlet.http.HttpServletRequest;

import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.ua.backend.security.LoggedInUserDetails;
import com.mobinets.nep.ua.ui.errors.AccessDeniedView;
import com.mobinets.nep.ua.ui.errors.InternalErrorView;
import com.mobinets.nep.ua.ui.errors.PermissionDeniedView;
import com.mobinets.nep.ua.ui.login.LoginView;

import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.ModuleAccessEnum;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.UserPermissionCache;
import com.vaadin.flow.router.Location;
import com.vaadin.flow.server.HandlerHelper.RequestType;
import com.vaadin.flow.shared.ApplicationConstants;

/**
 * SecurityUtils takes care of all such static operations that have to do with
 * security and querying rights from different beans of the UI.
 *
 */
public abstract class SecurityUtils {

	/**
	 * Gets the user name of the currently signed in user.
	 *
	 * @return the user name of the current user or <code>null</code> if the user
	 *         has not signed in
	 */
	public static String getUsername() {
		SecurityContext context = SecurityContextHolder.getContext();
		Object principal = context.getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
			UserDetails userDetails = (UserDetails) context.getAuthentication().getPrincipal();
			return userDetails.getUsername();
		}
		// Anonymous or no authentication.
		return null;
	}

	public static String getUserDispayName() {

		String userName = "";
		Object principal = null;
		if (SecurityContextHolder.getContext().getAuthentication() != null
				&& SecurityContextHolder.getContext().getAuthentication().getPrincipal() != null) {
			principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			if (principal instanceof LoggedInUserDetails) {
				LoggedInUserDetails user = (LoggedInUserDetails) principal;

				if (user.getUser() != null && user.getUser().getUserInformation() != null) {
					if (user.getUser().getUserInformation().getFirstName() != null)
						userName = user.getUser().getUserInformation().getFirstName() + " ";
					if (user.getUser().getUserInformation().getLastName() != null)
						userName += user.getUser().getUserInformation().getLastName();

				}
				if (userName.isEmpty())
					userName = user.getUsername();
			}
		}
		return userName;
	}

	/**
	 * Checks if access is granted for the current user for the given secured view,
	 * defined by the view class.
	 *
	 * @param securedClass View class
	 * @return true if access is granted, false otherwise.
	 */
	public static boolean isAccessGranted(Class<?> securedClass, Location location) {
		final boolean publicView = LoginView.class.equals(securedClass) || AccessDeniedView.class.equals(securedClass)
				|| InternalErrorView.class.equals(securedClass) || PermissionDeniedView.class.equals(securedClass);

		// Always allow access to public views
		if (publicView) {
			return true;
		}

		// All other views require authentication
		if (!isUserLoggedIn()) {
			return false;
		}

		// Allow if no roles are required.
		Secured secured = AnnotationUtils.findAnnotation(securedClass, Secured.class);
		if (secured == null) {
			return true;
		}

		Authentication userAuthentication = SecurityContextHolder.getContext().getAuthentication();

		List<String> allowedRoles = Arrays.asList(secured.value());
		return userAuthentication.getAuthorities().stream().map(GrantedAuthority::getAuthority)
				.anyMatch(allowedRoles::contains);
	}

	/**
	 * Checks if the user is logged in.
	 *
	 * @return true if the user is logged in. False otherwise.
	 */
	public static boolean isUserLoggedIn() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		return authentication != null && !(authentication instanceof AnonymousAuthenticationToken)
				&& authentication.isAuthenticated();
	}

	public static LoggedInUserInfo getLoggedInUser() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		if (authentication != null && (authentication.getPrincipal() instanceof LoggedInUserInfo))
			return (LoggedInUserInfo) authentication.getPrincipal();

		return null;
	}

	public static Boolean isAdmin(ModuleEnum module) {
		try {
			return getPermissionCache().getAccessRole(module) == ModuleAccessEnum.ADMIN;
		} catch (Throwable th) {
			HasLogger.getLogger(SecurityUtils.class).warn(th.getMessage(), th);
		}
		return false;
	}

	public static UserPermissionCache getPermissionCache() {
		return getLoggedInUser().getUserPermissionCache();
	}

	public static boolean isAllowedToDo(ActionEnum action) {

		return getPermissionCache().isAllowed(ModuleEnum.UA, action);
	}

	/**
	 * Tests if the request is an internal framework request. The test consists of
	 * checking if the request parameter is present and if its value is consistent
	 * with any of the request types know.
	 *
	 * @param request {@link HttpServletRequest}
	 * @return true if is an internal framework request. False otherwise.
	 */
	public static boolean isFrameworkInternalRequest(HttpServletRequest request) {
		final String parameterValue = request.getParameter(ApplicationConstants.REQUEST_TYPE_PARAMETER);
		return parameterValue != null
				&& Stream.of(RequestType.values()).anyMatch(r -> r.getIdentifier().equals(parameterValue));
	}

}
