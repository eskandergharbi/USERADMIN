/**
 * 
 */
package com.mobinets.nep.ua.ui.identity;

import org.springframework.security.authentication.AccountExpiredException;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.CredentialsExpiredException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.rememberme.CookieTheftException;
import org.springframework.security.web.authentication.rememberme.InvalidCookieException;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.security.web.authentication.www.NonceExpiredException;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.model.useradmin.exception.UserAdminException.AuthenticationCauses;

/**
 * @author majouz
 *
 */
public abstract class UaExceptionMapping {

	public static AuthenticationException from(UserAdminException uaException) {
		AuthenticationException authExc = null;
		switch (uaException.getAuthCause()) {
		case ACCOUNT_EXPIRED:
			authExc = new AccountExpiredException(uaException.getMessage(), uaException);
			break;
		case CREDENTIALS_EXPIRED:
			authExc = new CredentialsExpiredException(uaException.getMessage(), uaException);
			break;
		case DISABLED_ACCOUNT:
			authExc = new DisabledException(uaException.getMessage(), uaException);
			break;
		case LOCKED_ACCOUNT:
			authExc = new LockedException(uaException.getMessage(), uaException);
			break;
		case CREDENTIALS_NOT_FOUND:
			authExc = new AuthenticationCredentialsNotFoundException(uaException.getMessage(), uaException);
			break;
		case INTERNAL_AUTHENTICATION_SERVICE:
			authExc = new InternalAuthenticationServiceException(uaException.getMessage(), uaException);
			break;
		case BAD_CREDENTIALS:
			authExc = new BadCredentialsException(uaException.getMessage(), uaException);
			break;
		case INSUFFICIENT_AUTHENTICATION_TRUSTED:
			authExc = new InsufficientAuthenticationException(uaException.getMessage(), uaException);
			break;
		case NONCE_EXPIRED_DIGEST:
			authExc = new NonceExpiredException(uaException.getMessage(), uaException);
			break;
		case SESSION_AUTHENTICATION_EXCEEDED:
			authExc = new SessionAuthenticationException(uaException.getMessage());
			break;
		case USERNAME_NOT_FOUND:
			authExc = new UsernameNotFoundException(uaException.getMessage(), uaException);
			break;
		case REMEMBER_ME_COOKIE_THEFT:
			authExc = new CookieTheftException(uaException.getMessage());
			break;
		case REMEMBER_ME_INVALID_COOKIE:
			authExc = new InvalidCookieException(uaException.getMessage());
			break;
		default:
			authExc = new BadCredentialsException(uaException.getMessage(), uaException);
			break;
		}
		return authExc;
	}

	public static UserAdminException to(AuthenticationException ae) {
		AuthenticationCauses cause = AuthenticationCauses.UNDEFINED_CAUSE;
		if (ae instanceof AccountExpiredException) {
			cause = AuthenticationCauses.ACCOUNT_EXPIRED;
		} else if (ae instanceof CredentialsExpiredException) {
			cause = AuthenticationCauses.CREDENTIALS_EXPIRED;
		} else if (ae instanceof DisabledException) {
			cause = AuthenticationCauses.DISABLED_ACCOUNT;
		} else if (ae instanceof LockedException) {
			cause = AuthenticationCauses.LOCKED_ACCOUNT;
		} else if (ae instanceof AuthenticationCredentialsNotFoundException) {
			cause = AuthenticationCauses.CREDENTIALS_NOT_FOUND;
		} else if (ae instanceof InternalAuthenticationServiceException) {
			cause = AuthenticationCauses.INTERNAL_AUTHENTICATION_SERVICE;
		} else if (ae instanceof BadCredentialsException) {
			cause = AuthenticationCauses.BAD_CREDENTIALS;
		} else if (ae instanceof InsufficientAuthenticationException) {
			cause = AuthenticationCauses.INSUFFICIENT_AUTHENTICATION_TRUSTED;
		} else if (ae instanceof NonceExpiredException) {
			cause = AuthenticationCauses.NONCE_EXPIRED_DIGEST;
		} else if (ae instanceof SessionAuthenticationException) {
			cause = AuthenticationCauses.SESSION_AUTHENTICATION_EXCEEDED;
		} else if (ae instanceof UsernameNotFoundException) {
			cause = AuthenticationCauses.USERNAME_NOT_FOUND;
		} else if (ae instanceof CookieTheftException) {
			cause = AuthenticationCauses.REMEMBER_ME_COOKIE_THEFT;
		} else if (ae instanceof InvalidCookieException) {
			cause = AuthenticationCauses.REMEMBER_ME_INVALID_COOKIE;
		}
		return new UserAdminException(cause, ae.getMessage());
	}

}
