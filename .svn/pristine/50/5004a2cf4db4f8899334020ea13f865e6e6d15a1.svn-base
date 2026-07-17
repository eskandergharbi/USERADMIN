package com.mobinets.nep.ua.backend.support.db;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 */
public class FeatureScriptDefinition extends FeatureExecutor{
	
	private static final Logger log = LoggerFactory.getLogger(FeatureScriptDefinition.class);
	
	private String purpose;
	private String scriptDefinition;
    

	public FeatureScriptDefinition(String purpose,String dataInjectionScript){
       this.purpose=purpose;
       this.setScriptDefinition(dataInjectionScript);
	}
	public FeatureScriptDefinition(){
	  
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}
	public String getScriptDefinition() {
		return scriptDefinition;
	}
	public void setScriptDefinition(String scriptDefinition) {
		this.scriptDefinition = scriptDefinition;
	}
	@Override
	public void doExecute(Connection connection) {
		try{
			SqlExecutor sqlExecutor = new SqlExecutor();
			sqlExecutor.setConnection(connection);
			sqlExecutor.setExecutionScriptFile(scriptDefinition);
			sqlExecutor.executeSql();
		}
		catch(IOException e)
		{
			log.error(e.getMessage(),e );
		}
		catch(SQLException e)
		{
			log.error(e.getMessage(),e);
		}
		
	}
	@Override
	public void showLogMessage(String description) {
		System.out.println("\n>>>> the script  :  " + purpose+
				" is executed succesfully for the "+ description +" feature");
		
	}
}
