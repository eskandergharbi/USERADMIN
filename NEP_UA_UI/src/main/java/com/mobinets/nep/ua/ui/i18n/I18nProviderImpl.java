package com.mobinets.nep.ua.ui.i18n;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.context.NoSuchMessageException;
import org.springframework.context.i18n.LocaleContextHolder;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.i18n.I18NProvider;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.spring.annotation.SpringComponent;

@SpringComponent
public class I18nProviderImpl implements I18NProvider {
    private static final long serialVersionUID = 1L;

    private final MessageSource resBundleMessageSource;
    private final List<Locale> providedLocales;


	public I18nProviderImpl(MessageSource resBundleMessageSource) {
        this.resBundleMessageSource = resBundleMessageSource;
        this.providedLocales = Arrays.asList(
            new Locale("en"), new Locale("fr"), new Locale("de"),
            new Locale("es"), new Locale("ja", "JP"),
            new Locale("pt", "BR"), new Locale("zh", "CN"),
            new Locale("zh", "TW")
        );
    }
	
    public static I18nProviderImpl get() {
        return VaadinSession.getCurrent().getService().getInstantiator().getOrCreate(I18nProviderImpl.class);
    }
    
	private static String getTranslationInternal(MessageSource messageSource, String key, Locale locale, Object... params) {
		try {
			String message = messageSource.getMessage(key, params, locale);
			return message;
		} catch (NoSuchMessageException e) {
			return null; // Return the key itself when no translation is found
		} catch (Exception e) {
			e.printStackTrace();
			return null; // Return the key itself when no translation is found
		}
	}

    @Override
    public List<Locale> getProvidedLocales() {
        return providedLocales;
    }

	@Override
	public String getTranslation(String key, Locale locale, Object... params) {
		try {
			// Retrieve the message using Spring's MessageSource
			locale = (locale != null) ? locale : getLocale();
	
			// Attempt to retrieve the translation from property files
			String message = getTranslationInternal(resBundleMessageSource, key, locale, params);
			if(message != null)
				return message;
			return key;// Return the key itself when no translation is found
		} catch(Exception e) {
			e.printStackTrace();//something wrong should display exception
			return key;
		}
		
		
	}
	
	public String getTranslation(String key, Object... params) {
		// Retrieve the message using Spring's MessageSource
		return getTranslation(key, null, params);
	}
	
	private Locale getLocale() {
		// 1. Try to get the locale from the current UI
		UI currentUi = UI.getCurrent();
		if (currentUi != null) {
			Locale uiLocale = currentUi.getLocale();
			if (uiLocale != null) {
				return uiLocale;
			}
		}

		// 2. If UI locale is not available, try LocaleContextHolder
		Locale contextLocale = LocaleContextHolder.getLocale();
		if (contextLocale != null) {
			return contextLocale;
		}

		// 3. Default to a fallback locale (e.g., English)
		return Locale.ENGLISH;
	}

}
