package com.mobinets.nep.ua.backend.support.db;
import java.util.List;
/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 */
public class DatabaseManager {
	private List<DatabaseDefinition> databases;
	public DatabaseManager(List<DatabaseDefinition> databases){
      this.setDatabases(databases);
	}
	public DatabaseManager(){
	     
	}
	public void initializeDataBases(){
      if(databases !=null && databases.size()>0){
    	  for (DatabaseDefinition databaseDefinition : databases) {
			try 
			{
				if(!databaseDefinition.isDatabaseExist()){
					databaseDefinition.createSchema();
				}
				else
				{
					System.out.println("\n>>>> database " + databaseDefinition.getDatabaseConfiguration().getDataBaseName()
							+ " already exist.");
                }
			    databaseDefinition.addFeatures();  
    		}
			catch (Exception e) {
			  e.printStackTrace();
			}
		    
    	  }
       }
	}
	public List<DatabaseDefinition> getDatabases() {
		return databases;
	}
	public void setDatabases(List<DatabaseDefinition> databases) {
		this.databases = databases;
	}
}
