package com.mobinets.nep.ua.ui.config;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.security.web.savedrequest.HttpSessionRequestCache;

import com.mobinets.nep.ua.ui.identity.SecurityUtils;
import com.mobinets.nep.ua.ui.identity.UserServiceHandler;
import com.mobinets.nep.ua.ui.util.UrlUtils;

/**
 * Configures spring security, doing the following:
 * <li>Bypass security checks for static resources,</li>
 * <li>Restrict access to the application, allowing only logged in users,</li>
 * <li>Set up the login form,</li>
 * <li>Configures the {@link UserDetailsServiceImpl}.</li>
 */
@EnableWebSecurity(debug = false)
@Configuration
public class SecurityConfiguration extends WebSecurityConfigurerAdapter {
	
	private static final String LOGIN_PROCESSING_URL = "/login";
	private static final String LOGIN_FAILURE_URL = "/login?error";
	private static final String LOGIN_URL = "/login";
	public static final String LOGOUT_SUCCESS_URL = "/login";
	
	private final UserServiceHandler userServiceHandler;
	
	@Autowired
	public SecurityConfiguration(UserServiceHandler userServiceHandler) {
		this.userServiceHandler = userServiceHandler;
	}
	
	
	/**
	 * Registers our UserDetailsService and the password encoder to be used on login attempts.
	 */
	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		auth.authenticationProvider(userServiceHandler);
	}
	
	/**
	 * Require login to access internal pages and configure login form.
	 */
	@Override
	protected void configure(HttpSecurity http) throws Exception {
		// Not using Spring CSRF here to be able to use plain HTML for the login page
		http.csrf().disable()
		        
		        // Register our CustomRequestCache, that saves unauthorized access attempts, so
		        // the user is redirected after login.
		        .requestCache().requestCache(new CustomRequestCache())
		        
		        // Restrict access to our application.
		        .and().authorizeRequests()
		        
		        // Allow all flow internal requests.
		        .requestMatchers(SecurityUtils::isFrameworkInternalRequest).permitAll()
		        
		        // Allow all requests by logged in users.
		        .anyRequest().permitAll()
		        
		        // Configure the login page.
		        .and().formLogin().loginPage(LOGIN_URL).permitAll().loginProcessingUrl(LOGIN_PROCESSING_URL).failureUrl(LOGIN_FAILURE_URL)
		        
		        // Register the success handler that redirects users to the page they last tried
		        // to access
		        .successHandler(new SavedRequestAwareAuthenticationSuccessHandler())
		        
		        .failureHandler((request, response, exception) -> {
		            // Get the error message from the exception
		            String errorMessage = exception.getMessage();

		            // Encode the message to prevent issues with special characters in URLs
		            errorMessage = UrlUtils.encode(errorMessage);

		            // Get the context path dynamically
		            String contextPath = request.getContextPath();

		            // Redirect to login with the error message
		            response.sendRedirect(contextPath + "/login?error=" + errorMessage);
		        })
		        
		        // Configure logout
		        .and().logout().logoutSuccessUrl(LOGOUT_SUCCESS_URL);
	}
	
	/**
	 * Allows access to static resources, bypassing Spring security.
	 */
	@Override
	public void configure(WebSecurity web) {
		web.ignoring().antMatchers(
		        // Vaadin Flow static resources
		        "/VAADIN/**",
		        
		        // the standard favicon URI
		        "/favicon.ico",
		        
		        // the robots exclusion standard
		        "/robots.txt",
		        
		        // web application manifest
		        "/manifest.webmanifest", 
		        "/sw.js", 
		        "/offline-page.html",
		        "/offline.html",
		        
		        // icons and images
		        "/icons/**", 
		        "/images/**", 
		        "/img/**", 
		        "/styles/**",
		        
		        // (development mode) H2 debugging console
		        "/h2-console/**");
	}
	
	/**
	 * HttpSessionRequestCache that avoids saving internal framework requests.
	 */
	static class CustomRequestCache extends HttpSessionRequestCache {

		@Override
		public void saveRequest(HttpServletRequest request, HttpServletResponse response) {
			if (!SecurityUtils.isFrameworkInternalRequest(request)) {
				super.saveRequest(request, response); 
			}
		}
	}
}
