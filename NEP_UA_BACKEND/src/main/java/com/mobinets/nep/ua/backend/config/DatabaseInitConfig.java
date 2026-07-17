/**
 * 
 */
package com.mobinets.nep.ua.backend.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;

import com.mobinets.nep.ua.actions.UAActionEnumValues;
import com.mobinets.nep.ua.backend.support.db.ColumnDetector;
import com.mobinets.nep.ua.backend.support.db.ConnectionConfiguration;
import com.mobinets.nep.ua.backend.support.db.DatabaseConfiguration;
import com.mobinets.nep.ua.backend.support.db.DatabaseDefinition;
import com.mobinets.nep.ua.backend.support.db.DatabaseManager;
import com.mobinets.nep.ua.backend.support.db.FeatureDefinition;
import com.mobinets.nep.ua.backend.support.db.FeatureExecutor;
import com.mobinets.nep.ua.backend.support.db.FeatureScriptDefinition;
import com.mobinets.nep.ua.backend.support.db.InverseTableRecordDetector;
import com.mobinets.nep.ua.backend.support.db.SchemaDefinition;
import com.mobinets.nep.ua.backend.support.db.TableDetector;
import com.mobinets.nep.ua.backend.support.db.TableRecordDetector;
import com.mobinets.nep.ua.backend.support.db.UpgradeDetector;
import com.mobinets.nep.ua.backend.support.sync.DbEnumSync;
import com.mobinets.nep.ua.backend.support.sync.EnumToSync;
import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.ModuleAccessEnum;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.PermissionItemType;
import com.mobinets.toolbox.ua.RelationshipTypeEnum;

/**
 * @author majouz
 *
 */
@PropertySource(value = {"classpath:${dbConfigPathRoot}/dbenums.properties"})
@Configuration
public class DatabaseInitConfig {
	
	@Value("${jdbc.username}")
	private String jdbcUserName;
	
	@Value("${jdbc.password}")
	private String jdbcPassword;
	
	@Value("${jdbc.defaulturl}")
	private String jdbcDefaultUrl;
	
	@Value("${jdbc.driver}")
	private String jdbcDriver;
	
	@Value("${hibernate.dialect}")
	private String hibernateDialect;
	
	@Value("${nep_useradmin.jdbc.dbname}")
	private String nepUserAdminJdbcDbname;
	
	@Value("${nep_useradmin.jdbc.url}")
	private String nepUserAdminJdbcUrl;
	
	@Value("${dbConfigPathRoot}")
	private String dbConfigPathRoot;
	
	
	
	@Bean(name = "uaActionEnumValues")
	public UAActionEnumValues uaActionEnumValues() {
		return new UAActionEnumValues();
	}	
	
	@Bean(name="dbConnectionConfiguration")
	public ConnectionConfiguration dbConnectionConfiguration(){
		ConnectionConfiguration conf = new ConnectionConfiguration();
		conf.setUsername(jdbcUserName);
		conf.setPassword(jdbcPassword);
		conf.setDefaulturl(jdbcDefaultUrl);
		conf.setDriverClass(jdbcDriver);
		conf.setDialect(hibernateDialect);
		return conf;
	}
	
	@Bean(name="nepUserAdminDbConfiguration")
	public DatabaseConfiguration nepUserAdminDbConfiguration(ConnectionConfiguration dbConnectionConfiguration) {
		DatabaseConfiguration dc = new DatabaseConfiguration();
		dc.setConnectionConfiguration(dbConnectionConfiguration);
		dc.setDataBaseName(nepUserAdminJdbcDbname);
		dc.setUrl(nepUserAdminJdbcUrl);
		return dc;
	}
	
	@Bean(name="nepUserAdminSchemaDefinition")
	public SchemaDefinition nepUserAdminSchemaDefinition(ConnectionConfiguration dbConnectionConfiguration) {
		SchemaDefinition sc = new SchemaDefinition();
		sc.setVersion(1);
		sc.setLabel("");
		return sc;
	}
	
	private FeatureScriptDefinition registerScript(String purpose, String script) {
		FeatureScriptDefinition fd = new FeatureScriptDefinition();
		fd.setPurpose(purpose);
		fd.setScriptDefinition("/"+ dbConfigPathRoot+ "/"+ script);
		return fd;
	}
	
	private TableDetector registerTD(String tableName) {
		TableDetector td = new TableDetector();
		td.setTableName(tableName);
		return td;
	}
	
	private TableRecordDetector registerTRD(String tableName, String columnName, String columnValue) {
		TableRecordDetector trd = new TableRecordDetector();
		trd.setTableName(tableName);
		trd.setColumnName(columnName);
		trd.setColumnValue(columnValue);
		return trd;
	}
	
	private ColumnDetector registerCD(String tableName, String columnName) {
		ColumnDetector cd = new ColumnDetector();
		cd.setTableName(tableName);
		cd.setColumnName(columnName);
		return cd;
	}
	
	private FeatureDefinition registerDef(String desc, FeatureExecutor featureExecutor, UpgradeDetector upgradeDetector) {
		FeatureDefinition fd = new FeatureDefinition();
		if(desc != null)
			fd.setDescription(desc);
		
		if(featureExecutor != null)
			fd.setFeatureExecutor(featureExecutor);
		
		if(upgradeDetector != null)
			fd.setUpgradeDetector(upgradeDetector);
		
		return fd;
	}
	
	@Bean(name="nepUserAdminFeaturesScript")
	public FeatureScriptDefinition nepUserAdminFeaturesScript() {
		return registerScript(
				"nep UserAdmin : common features data model creation",
				"UserAdmin_schemaCreate_script.sql"
		);
	}
	@Bean(name="nepFeatureTableDetector")
	@Scope("prototype")
	public TableDetector nepFeatureTableDetector() {
		return registerTD("UA_USER");
	}
	@Bean(name="nepUaBasicFeatureDefinition")
	public FeatureDefinition nepUaBasicFeatureDefinition(
			FeatureScriptDefinition nepUserAdminFeaturesScript, 
			TableDetector nepFeatureTableDetector) {
		return registerDef(
				"UserAdmin basic features integration",
				nepUserAdminFeaturesScript,
				nepFeatureTableDetector
		);
	}
	
		
	@Bean(name="nepIntroduceMigrationToVersion1FeaturesScript")
	public FeatureScriptDefinition nepIntroduceMigrationToVersion1FeaturesScript() {
		return registerScript(
				"nep UserAdmin : migration To Version 1 introduction",
				"IntroduceMigration_version_1.sql"
		);
	}
	@Bean(name="nepIntroduceMigrationToVersion1FeatureTableRecordDetector")
	@Scope("prototype")
	public TableRecordDetector nepIntroduceMigrationToVersion1FeatureTableRecordDetector() {
		return registerTRD(
				"UA_MIGRATION",
				"CONCAT(FROMVERSION,TOVERSION)",
				"CONCAT(0,1)"
		);
	}
	@Bean(name="nepUaIntroduceMigrationToVersion1FeatureDefinition")
	public FeatureDefinition nepUaIntroduceMigrationToVersion1FeatureDefinition(
			FeatureScriptDefinition nepIntroduceMigrationToVersion1FeaturesScript, 
			TableRecordDetector nepIntroduceMigrationToVersion1FeatureTableRecordDetector) {
		return registerDef(
				"UserAdmin migration To Version 1 introduction ",
				nepIntroduceMigrationToVersion1FeaturesScript, 
				nepIntroduceMigrationToVersion1FeatureTableRecordDetector
		);
	}
	
	@Bean(name="nepIntroduceMigrationToVersion2FeaturesScript")
	public FeatureScriptDefinition nepIntroduceMigrationToVersion2FeaturesScript() {
		return registerScript(
				"nep UserAdmin : migration To Version 2 introduction",
				"IntroduceMigration_version_2.sql"
		);
	}
	@Bean(name="nepIntroduceMigrationToVersion2FeatureTableRecordDetector")
	@Scope("prototype")
	public TableRecordDetector nepIntroduceMigrationToVersion2FeatureTableRecordDetector() {
		return registerTRD(
				"UA_MIGRATION",
				"CONCAT(FROMVERSION,TOVERSION)",
				"CONCAT(1,2)"
		);
	}
	@Bean(name="nepUaIntroduceMigrationToVersion2FeatureDefinition")
	public FeatureDefinition nepUaIntroduceMigrationToVersion2FeatureDefinition(
			FeatureScriptDefinition nepIntroduceMigrationToVersion2FeaturesScript, 
			TableRecordDetector nepIntroduceMigrationToVersion2FeatureTableRecordDetector) {
		return registerDef(
				"UserAdmin migration To Version 2 introduction ",
				nepIntroduceMigrationToVersion2FeaturesScript, 
				nepIntroduceMigrationToVersion2FeatureTableRecordDetector
		);
	}
	
	
	@Bean(name="nepCategoriesUserAdminFeaturesScript")
	public FeatureScriptDefinition nepCategoriesUserAdminFeaturesScript() {
		return registerScript(
				"nep UserAdmin : categories features",
				"default_Scripts/CreateActionCategories.sql"
		);
	}
	@Bean(name="nepCategoriesFeatureTableRecordDetector")
	@Scope("prototype")
	public TableRecordDetector nepCategoriesFeatureTableRecordDetector() {
		return registerTRD(
				"UA_ACTION_GROUP",
				"ID",
				"NEW_RELEASE"
		);
	}
	@Bean(name="nepUaCategoryFeatureDefinition")
	public FeatureDefinition nepUaCategoryFeatureDefinition(
			FeatureScriptDefinition nepCategoriesUserAdminFeaturesScript, 
			TableRecordDetector nepCategoriesFeatureTableRecordDetector) {
		return registerDef(
				"UserAdmin categories initialization features integration",
				nepCategoriesUserAdminFeaturesScript, nepCategoriesFeatureTableRecordDetector
		);
	}
	
	
	@Bean(name="nepActionModuleUserAdminFeaturesScript")
	public FeatureScriptDefinition nepActionModuleUserAdminFeaturesScript() {
		return registerScript(
				"nep UserAdmin : action modules features",
				"default_Scripts/DefaultActionModules.sql"
		);
	}
	@Bean(name="nepActionModuleFeatureTableRecordDetector")
	@Scope("prototype")
	public TableRecordDetector nepActionModuleFeatureTableRecordDetector() {
		return registerTRD(
				"UA_ACTION_MODULE_MEMBERSHIP",
				"ID",
				"UA_1"
		);
	}
	@Bean(name="nepUaActionModuleFeatureDefinition")
	public FeatureDefinition nepUaActionModuleFeatureDefinition(
			FeatureScriptDefinition nepActionModuleUserAdminFeaturesScript, 
			TableRecordDetector nepActionModuleFeatureTableRecordDetector) {
		return registerDef(
				"UserAdmin action modules features integration",
				nepActionModuleUserAdminFeaturesScript, nepActionModuleFeatureTableRecordDetector
		);
	}
	
	@Bean(name="nepActionPermissionUserAdminFeaturesScript")
	public FeatureScriptDefinition nepActionPermissionUserAdminFeaturesScript() {
		return registerScript(
				"nep UserAdmin : action permission item types features",
				"default_Scripts/DefaultActionPermissionItemTypes.sql"
		);
	}
	@Bean(name="nepActionPermissionFeatureTableRecordDetector")
	@Scope("prototype")
	public TableRecordDetector nepActionPermissionFeatureTableRecordDetector() {
		return registerTRD(
				"UA_ACTION_PITEM_MSHIP",
				"ID",
				"VIEWREGIONINREGIONS"
		);
	}
	@Bean(name="nepUaActionPermissionFeatureDefinition")
	public FeatureDefinition nepUaActionPermissionFeatureDefinition(
			FeatureScriptDefinition nepActionPermissionUserAdminFeaturesScript, 
			TableRecordDetector nepActionPermissionFeatureTableRecordDetector) {
		return registerDef(
				"UserAdmin action permission item types features integration",
				nepActionPermissionUserAdminFeaturesScript, 
				nepActionPermissionFeatureTableRecordDetector
		);
	}
	
	@Bean(name="nepActionCategoriesUserAdminFeaturesScript")
	public FeatureScriptDefinition nepActionCategoriesUserAdminFeaturesScript() {
		return registerScript(
				"nep UserAdmin : action categories features",
				"default_Scripts/DefaultActionCategories.sql"
		);
	}
	@Bean(name="nepActionCategoriesFeatureTableRecordDetector")
	@Scope("prototype")
	public InverseTableRecordDetector nepActionCategoriesFeatureTableRecordDetector() {
		InverseTableRecordDetector trd = new InverseTableRecordDetector();
		trd.setTableName("UA_ACTION");
		trd.setColumnName("GROUP_ID");
		trd.setColumnValue("NEW_RELEASE");
		return trd;
	}
	@Bean(name="nepUaActionCategoryFeatureDefinition")
	public FeatureDefinition nepUaActionCategoryFeatureDefinition(
			FeatureScriptDefinition nepActionCategoriesUserAdminFeaturesScript, 
			InverseTableRecordDetector nepActionCategoriesFeatureTableRecordDetector) {
		return registerDef(
				"UserAdmin action categories features integration",
				nepActionCategoriesUserAdminFeaturesScript, nepActionCategoriesFeatureTableRecordDetector
		);
	}
	
	@Bean(name="nepMigrationFeatureToVersion1TableRecordDetector")
	@Scope("prototype")
	public TableRecordDetector nepMigrationFeatureToVersion1TableRecordDetector() {
		return registerTRD(
				"UA_MIGRATION",
				"CONCAT(CONCAT(FROMVERSION,TOVERSION),MIGRATIONRESULT)",
				"CONCAT(CONCAT(0,1),'DONE')"
		);
	}
	
	@Bean(name="nepMigrationUserAdminToVersion1FeaturesScript")
	public FeatureScriptDefinition nepMigrationUserAdminToVersion1FeaturesScript() {
		return registerScript(
				"nep UserAdmin : migration to version 1 features",
				"migration_to_version_1_script.sql"
		);
	}
	
	@Bean(name="nepUaMigrationToVersion1FeatureDefinition")
	public FeatureDefinition nepUaMigrationToVersion1FeatureDefinition(
			FeatureScriptDefinition nepMigrationUserAdminToVersion1FeaturesScript, 
			TableRecordDetector nepMigrationFeatureToVersion1TableRecordDetector) {
		return registerDef(
				"UserAdmin migration to version 1 features integration",
				nepMigrationUserAdminToVersion1FeaturesScript, nepMigrationFeatureToVersion1TableRecordDetector
		);
	}
	
	
	@Bean(name="nepTechnicalDocumentationUserAdminFeaturesScript")
	public FeatureScriptDefinition nepTechnicalDocumentationUserAdminFeaturesScript() {
		return registerScript(
				"nep UserAdmin : technical documentation data model creation",
				"Technical_Documentation_Scripts.sql"
		);
	}
	@Bean(name="nepTechnicalDocumentationFeatureTableRecordDetector")
	@Scope("prototype")
	public TableDetector nepTechnicalDocumentationFeatureTableRecordDetector() {
		return registerTD("UA_PACKAGE");
	}
	@Bean(name="nepUaTechnicalDocumentationFeatureDefinition")
	public FeatureDefinition nepUaTechnicalDocumentationFeatureDefinition(
			FeatureScriptDefinition nepTechnicalDocumentationUserAdminFeaturesScript, 
			TableDetector nepTechnicalDocumentationFeatureTableRecordDetector) {
		return registerDef(
				"Technical Documentation features integration",
				nepTechnicalDocumentationUserAdminFeaturesScript, 
				nepTechnicalDocumentationFeatureTableRecordDetector
		);
	}
	
	@Bean(name="nepMigrationUserAdminToVersion2FeaturesScript")
	public FeatureScriptDefinition nepMigrationUserAdminToVersion2FeaturesScript() {
		return registerScript(
				"nep UserAdmin : migration to version 2 features",
				"migration_to_version_2_script.sql"
		);
	}
	@Bean(name="nepMigrationFeatureToVersion2TableRecordDetector")
	@Scope("prototype")
	public TableRecordDetector nepMigrationFeatureToVersion2TableRecordDetector() {
		return registerTRD(
				"UA_MIGRATION",
				"CONCAT(CONCAT(FROMVERSION,TOVERSION),MIGRATIONRESULT)",
				"CONCAT(CONCAT(1,2),'DONE')"
		);
	}
	@Bean(name="nepUaMigrationToVersion2FeatureDefinition")
	public FeatureDefinition nepUaMigrationToVersion2FeatureDefinition(
			FeatureScriptDefinition nepMigrationUserAdminToVersion2FeaturesScript, 
			TableRecordDetector nepMigrationFeatureToVersion2TableRecordDetector) {
		return registerDef(
				"UserAdmin migration To version 2 features integration", 
				nepMigrationUserAdminToVersion2FeaturesScript,nepMigrationFeatureToVersion2TableRecordDetector
		);
	}
	
	@Bean(name="nepTechnicalDocumentationUserAdminFeaturesImagesScript")
	public FeatureScriptDefinition nepTechnicalDocumentationUserAdminFeaturesImagesScript() {
		return registerScript(
				"technical documentation images data model creation",
				"Technical_Documentation_Image_Scripts.sql"
		);
	}
	@Bean(name="nepTechnicalDocumentationImagesTableDetector")
	@Scope("prototype")
	public TableDetector nepTechnicalDocumentationImagesTableDetector() {
		return registerTD("UA_IMAGE");
	}
	@Bean(name="nepTechnicalDocumentationImagesFeatureDefinition")
	public FeatureDefinition nepTechnicalDocumentationImagesFeatureDefinition(
			FeatureScriptDefinition nepTechnicalDocumentationUserAdminFeaturesImagesScript, 
			TableDetector nepTechnicalDocumentationImagesTableDetector) {
		return registerDef(
				"UserAdmin technical documentation Images features integration",
				nepTechnicalDocumentationUserAdminFeaturesImagesScript, nepTechnicalDocumentationImagesTableDetector
		);
	}
	
	@Bean(name="nepUaAddAdditionalInfoToUser")
	public FeatureScriptDefinition nepUaAddAdditionalInfoToUser() {
		return registerScript(
				"nep UserAdmin : Add Additional Information to User",
				"default_Scripts/AddAdditionalInfoToUser.sql"
		);
	}
	@Bean(name="nepUserAdditionalInfoFeatureTableDetector")
	@Scope("prototype")
	public TableDetector nepUserAdditionalInfoFeatureTableDetector() {
		return registerTD("UA_USER_ADDITIONAL_INFO");
	}
	@Bean(name="nepUserAdditionalInfoFeatureDefinition")
	public FeatureDefinition nepUserAdditionalInfoFeatureDefinition(
			FeatureScriptDefinition nepUaAddAdditionalInfoToUser, 
			TableDetector nepUserAdditionalInfoFeatureTableDetector) {
		return registerDef(
				"UserAdmin Create User Additional Info Table",
				nepUaAddAdditionalInfoToUser, nepUserAdditionalInfoFeatureTableDetector
		);
	}
	
	@Bean(name="nepUaSecuritySettingsCreateScript")
	public FeatureScriptDefinition nepUaSecuritySettingsCreateScript() {
		return registerScript(
				"nep UserAdmin : Make LDAP security settings table",
				"SecuritySettings.sql"
		);
	}
	@Bean(name="nepUaSecuritySettingsTableDetector")
	@Scope("prototype")
	public TableDetector nepUaSecuritySettingsTableDetector() {
		return registerTD("UA_SECURITY_SETTINGS");
	}
	@Bean(name="nepUaSecuritySettingsFeatureDefinition")
	public FeatureDefinition nepUaSecuritySettingsFeatureDefinition(
			FeatureScriptDefinition nepUaSecuritySettingsCreateScript, 
			TableDetector nepUaSecuritySettingsTableDetector) {
		return registerDef(
				"UserAdmin Create LDAP security settings Table",
				nepUaSecuritySettingsCreateScript, nepUaSecuritySettingsTableDetector
		);
	}
	
	@Bean(name="nepUaAdjustedSecuritySettingsScript")
	public FeatureScriptDefinition nepUaAdjustedSecuritySettingsScript() {
		return registerScript(
				"nep UserAdmin : Adjust LDAP security settings table",
				"AdjustedSecuritySettings.sql"
		);
	}
	@Bean(name="nepUaAdjustedSecuritySettingsColumnDetector")
	@Scope("prototype")
	public ColumnDetector nepUaAdjustedSecuritySettingsColumnDetector() {
		return registerCD(
				"UA_SECURITY_SETTINGS",
				"MANAGER_DN"
		);
	}
	@Bean(name="nepUaAdjustedSecuritySettingsFeatureDefinition")
	public FeatureDefinition nepUaAdjustedSecuritySettingsFeatureDefinition(
			FeatureScriptDefinition nepUaAdjustedSecuritySettingsScript, 
			ColumnDetector nepUaAdjustedSecuritySettingsColumnDetector) {
		return registerDef(
				"UserAdmin Adjust LDAP security settings Table",
				nepUaAdjustedSecuritySettingsScript, 
				nepUaAdjustedSecuritySettingsColumnDetector
		);
	}
	
	@Bean(name="nepUaAdjustedSecuritySettingsScript1")
	public FeatureScriptDefinition nepUaAdjustedSecuritySettingsScript1() {
		return registerScript(
				"nep UserAdmin : Adjust LDAP security settings table 1 - Add user search filter",
				"AdjustedSecuritySettings1.sql"
		);
	}
	@Bean(name="nepUaAdjustedSecuritySettingsColumnDetector1")
	@Scope("prototype")
	public ColumnDetector nepUaAdjustedSecuritySettingsColumnDetector1() {
		return registerCD(
				"UA_SECURITY_SETTINGS",
				"USER_SEARCH_FILTER"
		);
	}
	@Bean(name="nepUaAdjustedSecuritySettingsFeatureDefinition1")
	public FeatureDefinition nepUaAdjustedSecuritySettingsFeatureDefinition1(
			FeatureScriptDefinition nepUaAdjustedSecuritySettingsScript1, 
			ColumnDetector nepUaAdjustedSecuritySettingsColumnDetector1) {
		return registerDef(
				"UserAdmin Adjust LDAP security settings Table 1 - Add user search filter",
				nepUaAdjustedSecuritySettingsScript1, nepUaAdjustedSecuritySettingsColumnDetector1
				
		);
	}
	
	
	@Bean(name="nepUaEnumsFeatureDefinition")
	public FeatureDefinition nepUaEnumsFeatureDefinition(
			@Qualifier("dbEnumSynchro") DbEnumSync dbEnumSynchro) {
		return registerDef(
				"UserAdmin enums update features integration",
				dbEnumSynchro, null
		);
	}
	
	@Bean(name="nepUserAdminDbDefiniton")
	public DatabaseDefinition nepUserAdminDbDefiniton(SchemaDefinition nepUserAdminSchemaDefinition, 
			DatabaseConfiguration nepUserAdminDbConfiguration,
			FeatureDefinition nepUaBasicFeatureDefinition,
			FeatureDefinition nepUaIntroduceMigrationToVersion1FeatureDefinition,
			FeatureDefinition nepUaIntroduceMigrationToVersion2FeatureDefinition,
			FeatureDefinition nepUaCategoryFeatureDefinition,
			FeatureDefinition nepUaEnumsFeatureDefinition,
			FeatureDefinition nepUaActionPermissionFeatureDefinition,
			FeatureDefinition nepUaActionCategoryFeatureDefinition,
			FeatureDefinition nepUaMigrationToVersion1FeatureDefinition,
			FeatureDefinition nepUaTechnicalDocumentationFeatureDefinition,
			FeatureDefinition nepUaMigrationToVersion2FeatureDefinition,
			FeatureDefinition nepTechnicalDocumentationImagesFeatureDefinition,
			FeatureDefinition nepUserAdditionalInfoFeatureDefinition,
			FeatureDefinition nepUaSecuritySettingsFeatureDefinition,
			FeatureDefinition nepUaAdjustedSecuritySettingsFeatureDefinition,
			FeatureDefinition nepUaAdjustedSecuritySettingsFeatureDefinition1) {
		DatabaseDefinition db = new DatabaseDefinition();
		
		db.setSchemaDefinition(nepUserAdminSchemaDefinition);
		db.setDatabaseConfiguration(nepUserAdminDbConfiguration);
		db.setFeatureDefinitions(Arrays.asList(
				 nepUaBasicFeatureDefinition,
				 nepUaIntroduceMigrationToVersion1FeatureDefinition,
				 nepUaIntroduceMigrationToVersion2FeatureDefinition,
				 nepUaCategoryFeatureDefinition,
				 nepUaEnumsFeatureDefinition,
				 nepUaActionPermissionFeatureDefinition,
				 nepUaActionCategoryFeatureDefinition,
				 nepUaMigrationToVersion1FeatureDefinition,
				 nepUaTechnicalDocumentationFeatureDefinition,
				 nepUaMigrationToVersion2FeatureDefinition,
				 nepTechnicalDocumentationImagesFeatureDefinition,
				 nepUserAdditionalInfoFeatureDefinition,
				 nepUaSecuritySettingsFeatureDefinition,
				 nepUaAdjustedSecuritySettingsFeatureDefinition,
				 nepUaAdjustedSecuritySettingsFeatureDefinition1
				));
		return db;
	}
	
	@Bean(name="databaseInitialiser", initMethod = "initializeDataBases")
	@DependsOn("uaActionEnumValues")
	public DatabaseManager databaseInitialiser(DatabaseDefinition nepUserAdminDbDefiniton) {
		DatabaseManager dm = new DatabaseManager();
		dm.setDatabases(Arrays.asList(nepUserAdminDbDefiniton));
		return dm;
	}

     
	private EnumToSync newEnumToSync(Class<?> enumClass, String insertQueryFormat) {
		EnumToSync ets = new EnumToSync();
		ets.setEnumClass(enumClass);
		ets.setInsertQueryFormat(insertQueryFormat);
		return ets;
	}
	
	@Bean(name="dbEnumSynchro")
	public DbEnumSync dbEnumSynchro(
			@Value("${moduleInsert}") String moduleInsert,
			@Value("${actionSupportInsert}") String actionSupportInsert,
			@Value("${actionInsert}") String actionInsert,
			@Value("${moduleAccessInsert}") String moduleAccessInsert,
			@Value("${moduleActionInsert}") String moduleActionInsert,
			@Value("${relationshipTypeInsert}") String relationshipTypeInsert) {
		
		DbEnumSync des = new DbEnumSync();
		des.setEnumsToSync(Arrays.asList(
				newEnumToSync(ModuleEnum.class, moduleInsert),
				newEnumToSync(PermissionItemType.class, actionSupportInsert),
				newEnumToSync(ActionEnum.class, actionInsert),
				newEnumToSync(ModuleAccessEnum.class, moduleAccessInsert),
				newEnumToSync(ActionEnum.class, moduleActionInsert),
				newEnumToSync(RelationshipTypeEnum.class, relationshipTypeInsert)
		));
		return des;
	}
	
	
      
   
}
