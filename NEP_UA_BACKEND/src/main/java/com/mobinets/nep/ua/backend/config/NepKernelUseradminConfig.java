/**
 * 
 */
package com.mobinets.nep.ua.backend.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mobinets.nep.ua.backend.UserAdminManager;
import com.mobinets.nep.ua.backend.UserAdminManagerImpl;
import com.mobinets.nep.ua.backend.UserEventManager;
import com.mobinets.nep.ua.backend.security.Md5PasswordEncoder;
import com.mobinets.nep.ua.backend.support.dao.UaHelperDao;
import com.mobinets.nep.ua.backend.support.dao.UaHelperDaoImpl;
import com.mobinets.nep.ua.backend.support.sync.DynamicActionExecutor;
import com.mobinets.nep.user.services.PingConnectionService;
import com.mobinets.nep.user.services.PingConnectionServiceImpl;

/**
 * @author majouz
 *
 */
@Configuration
public class NepKernelUseradminConfig {


	@Bean
	public UaHelperDao uaHelperDao() {
		return new UaHelperDaoImpl();
	}
	
	@Bean
	public UserEventManager userEventManager() {
		return new UserEventManager();
	}
	
	
	@Bean
	public DynamicActionExecutor dynamicActionExecutor(
			DataSource uaDataSource, 
			@Value("${actionInsert}") String actionInsert, 
			@Value("${moduleActionInsert}") String moduleActionInsert) {
		
		return new DynamicActionExecutor(actionInsert, moduleActionInsert, uaDataSource);
	}
	
	@Bean
	public UserAdminManager userAdminManager(
			UaHelperDao uaHelperDao) {
		
		UserAdminManagerImpl uam = new UserAdminManagerImpl();
		uam.setUaHelperDao(uaHelperDao);
		uam.setEncoder(new Md5PasswordEncoder());
		return uam;
	}
	
	
	
	@Bean
	public PingConnectionService pingServiceBean() {
		return new PingConnectionServiceImpl();
	}
	
}
