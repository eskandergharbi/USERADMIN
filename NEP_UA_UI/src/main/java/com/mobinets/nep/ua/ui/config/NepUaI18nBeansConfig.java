package com.mobinets.nep.ua.ui.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;


/**
 * @author majouz
 *
 */
@Configuration
public class NepUaI18nBeansConfig {

	@Bean("messageSource")
	public ResourceBundleMessageSource messageSource() {
		ResourceBundleMessageSource bundle = new ResourceBundleMessageSource();
		bundle.setBasenames("tr_nep_client_menu", "nep_client_gui", "tr_message", "tr_window", "tr_popup",
				"ua-client-config");
		return bundle;
	}
}
