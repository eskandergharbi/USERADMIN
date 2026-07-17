package com.mobinets.nep.ua.backend.config.ldap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mobinets.toolbox.ua.LDAPSecuritySettings;

@Configuration
public class LDAPSecurityConfig {

    private final LDAPProperties ldapProperties;

    public LDAPSecurityConfig(LDAPProperties ldapProperties) {
        this.ldapProperties = ldapProperties;
    }

    @Bean
    public LDAPSecuritySettings ldapSecuritySettings() {
        return new LDAPSecuritySettings(
            ldapProperties.isEnabled(),
            ldapProperties.getServer(),
            ldapProperties.getUserSearchBase(),
            ldapProperties.getUserSearchFilter(),
            ldapProperties.getGroupSearchBase(),
            ldapProperties.getManagerDN(),
            ldapProperties.getManagerPassword()
        );
    }
}
