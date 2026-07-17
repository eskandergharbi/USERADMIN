/**
 * 
 */
package com.mobinets.nep.ua.backend.config;

import java.util.Properties;

import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.JpaVendorAdapter;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaSessionFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.mobinets.nep.model.useradmin.persistence.UaAction;

/**
 * @author majouz
 *
 */
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(entityManagerFactoryRef = "entityManagerFactory", transactionManagerRef = "txManager", 
basePackages = { "com.mobinets.nep.ua.backend.domain.repository" })
public class NEPUAContextDBConfig {

	String modelPkg = UaAction.class.getPackage().getName();
	
	@Bean(name = "uaDataSource")
	public DataSource uaDataSource(
			@Value("${nep_useradmin.jdbc.url}") String url, 
			@Value("${jdbc.username}") String username, 
			@Value("${jdbc.password}") String password,
			@Value("${jdbc.driver}") String driverClassName) {
		return DataSourceBuilder.create()
				.url(url)
				.driverClassName(driverClassName)
				.username(username)
				.password(password)
				.build();
	}
	
	@Bean(name = "entityManagerFactory")
	@Primary
	public LocalContainerEntityManagerFactoryBean entityManagerFactory(
			DataSource uaDataSource,
			@Value("${hibernate.dialect}") String dialect) {
		JpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
		LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
		em.setDataSource(uaDataSource);
		em.setPackagesToScan(new String[] {modelPkg});
//		em.setMappingResources("orm.xml");
		em.setPersistenceUnitName("ua");
		em.setJpaProperties(additionalProperties(dialect));
		em.setJpaVendorAdapter(vendorAdapter);
		return em;
	}
	
	
//	@Bean(name = "sessionFactory")
//	public SessionFactory sessionFactory(LocalContainerEntityManagerFactoryBean entityManagerFactory) {
//		HibernateJpaSessionFactoryBean sessionFactory = new HibernateJpaSessionFactoryBean();
//		sessionFactory.setEntityManagerFactory(entityManagerFactory.getObject());
//		return sessionFactory.getObject();
//	    //return entityManagerFactory.getObject().unwrap(SessionFactory.class);
//	}
	
//	@Bean
//    public LocalSessionFactoryBean sessionFactory(
//    		DataSource uaDataSource,
//			@Value("${hibernate.dialect}") String dialect) {
//        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
//        sessionFactory.setDataSource(uaDataSource);
//        sessionFactory.setPackagesToScan(modelPkg);
//        sessionFactory.setHibernateProperties(additionalProperties(dialect));
//        return sessionFactory;
//    }
	
	private Properties additionalProperties(String dialect) {
	    Properties properties = new Properties();
	    properties.setProperty("hibernate.dialect", dialect);
	    return properties;
	}
	
	@Bean(name = "txManager")
	public JpaTransactionManager jpaTxManager(EntityManagerFactory entityManager) {
		JpaTransactionManager transactionManager = new JpaTransactionManager();
		transactionManager.setEntityManagerFactory(entityManager);
		return transactionManager;
	}
	
	
//	@Bean(name = "txManager")
//	@Primary
//    public HibernateTransactionManager txManager(SessionFactory sessionFactory) {
//        HibernateTransactionManager transactionManager
//          = new HibernateTransactionManager();
//        transactionManager.setSessionFactory(sessionFactory);
//        
//        return transactionManager;
//    }
	
	
	
}
