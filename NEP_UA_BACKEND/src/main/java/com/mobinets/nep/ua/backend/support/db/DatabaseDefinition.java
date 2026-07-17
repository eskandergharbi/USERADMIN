package com.mobinets.nep.ua.backend.support.db;
/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 */
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class DatabaseDefinition {
	private SchemaDefinition schemaDefinition;
	private DatabaseConfiguration databaseConfiguration;
    private List<FeatureDefinition> featureDefinitions;
	
	public DatabaseDefinition(SchemaDefinition schemaDefinition,
			DatabaseConfiguration databaseConfiguration){
		 this.schemaDefinition=schemaDefinition;
	     this.databaseConfiguration=databaseConfiguration;
	    
	}
	public DatabaseDefinition(){
	}
  public boolean isDatabaseExist(){
		Connection c=null;
		try
		{
			c = databaseConfiguration.getConnection();
    	    c.close();
    	    return true;
		}
		catch (Exception e) {
			return false;  	
		}
		
		
	}
	public void addFeatures() throws IOException, SQLException{
		if(this.getFeatureDefinitions()!=null){
			for (FeatureDefinition featureDefinition : this.getFeatureDefinitions()) {
				boolean needsUpdate = true;
				if(featureDefinition.getUpgradeDetector()!=null)
				{
					if(!featureDefinition.getUpgradeDetector().needUpdate(databaseConfiguration.getConnection(), databaseConfiguration.getDataBaseName()))
						needsUpdate = false;
				}
				if(needsUpdate){
					System.out.println("\n>>>> Adding The feature   " +featureDefinition.getDescription()+" for the database  "+ this.getDatabaseConfiguration().getDataBaseName());
					if(featureDefinition.getFeatureExecutor()!=null)
					{
						featureDefinition.getFeatureExecutor().doExecute(databaseConfiguration.getConnection());
						
						featureDefinition.getFeatureExecutor().showLogMessage(featureDefinition.getDescription());
					}
					else
		    		{
						System.out.println("\n>>>> the feature" +featureDefinition.getDescription() +" has no executor ");
		    		}
				}
				else
				{
					System.out.println("\n>>>> The feature  " +featureDefinition.getDescription()+" is already added for the database  "+ this.getDatabaseConfiguration().getDataBaseName());
				}
			}
			
		}
		else
		{
			System.out.println("\n>>>> No features were added for the database "+ this.getDatabaseConfiguration().getDataBaseName());	
		}
		
	}
	public void createSchema()throws SQLException ,IOException{
		
		Connection c = databaseConfiguration.getDefaultConnection();
		Statement  st = c.createStatement();
		st.execute("create database " + databaseConfiguration.getDataBaseName());
		System.out.println("\n>>>> database " + databaseConfiguration.getDataBaseName()
				+ " created successfully ..");
		c.close();
		if(schemaDefinition.getCreationScript() == null) {
			System.out.println("\n>>>> database schema of  " + databaseConfiguration.getDataBaseName() + " is empty.");
			return;
		}
		SqlExecutor sqlExecutor = new SqlExecutor(databaseConfiguration.getConnection(),schemaDefinition.getCreationScript());
		sqlExecutor.executeSql();
		System.out.println("\n>>>> database schema of  " + databaseConfiguration.getDataBaseName()
				+ " created successfully ..");
	}
	public SchemaDefinition getSchemaDefinition() {
		return schemaDefinition;
	}
	public void setSchemaDefinition(SchemaDefinition schemaDefinition) {
		this.schemaDefinition = schemaDefinition;
	}
	public DatabaseConfiguration getDatabaseConfiguration() {
		return databaseConfiguration;
	}
	public void setDatabaseConfiguration(DatabaseConfiguration databaseConfiguration) {
		this.databaseConfiguration = databaseConfiguration;
	}
 
	public List<FeatureDefinition> getFeatureDefinitions() {
		return featureDefinitions;
	}
	public void setFeatureDefinitions(List<FeatureDefinition> featureDefinitions) {
		this.featureDefinitions = featureDefinitions;
	}
}
