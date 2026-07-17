package com.mobinets.nep.ua.ui.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mobinets.nep.ua.actions.UAActionEnumConst;
import com.mobinets.toolbox.ua.ActionEnum;

/**
 * @author majouz
 *
 */

@Configuration
public class NepUaBeansConfig {


        @Bean("securitySettingsPermission")
        public ActionEnum securitySettingsPermission() {
                return UAActionEnumConst.UA_MANAGE_SECURITYSETTINGS();
        }

        @Bean("activeSessionsPermission")
        public ActionEnum activeSessionsPermission() {
                return UAActionEnumConst.UA_MANAGE_ACTIVESESSIONS();
        }

        @Bean("viewPermission")
        public ActionEnum viewPermission() {
                return UAActionEnumConst.UA_MANAGE_ACTIONS();
        }

}
