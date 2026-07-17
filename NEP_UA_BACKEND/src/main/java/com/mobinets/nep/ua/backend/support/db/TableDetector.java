package com.mobinets.nep.ua.backend.support.db;
/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 */
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TableDetector extends UpgradeDetector{
  
	private String  tableName;
	public TableDetector(){
	
	}
	
	public TableDetector(String tableName){
		   this.setTableName(tableName);
	}
    
	@Override
	public boolean needUpdate(Connection connection,String databasename){
		return !this.isTableExist(connection,databasename);
	}
	
	public boolean isTableExist(Connection connection,String databasename){
	  boolean isTableExist=false;
	  if(getTableName()!=null && connection!=null && databasename!=null)
	  {
		  try
			{
			  	String query = "SELECT count(*) FROM " + databasename + "." + getTableName() ;
				Statement st = connection.createStatement();
				ResultSet resultSet = st.executeQuery(query);
				if(resultSet.next())
					isTableExist = true;
				else
					isTableExist = false;
	    	}
			catch (Exception e) {
				return false;	
			} 
		  finally {
				try {
					connection.close();
				}
				catch (SQLException e) {
				}
		  }
		  
	  }
	  return isTableExist;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	
	
}
