package com.mobinets.nep.ua.ui.i18n;

public interface HasI18nMessages {
    // Static method for static context usage
    static String translate(String key, Object...params) {
        return I18nProviderImpl.get().getTranslation(key, null, params);
    }
    
    // Instance method for instance context usage
    default String instanceTranslate(String key, Object...params) {
        return HasI18nMessages.translate(key, params);
    }
}