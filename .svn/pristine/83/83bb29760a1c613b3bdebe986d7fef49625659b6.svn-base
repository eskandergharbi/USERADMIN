package com.mobinets.nep.ua.backend.support.db;
/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 */
import java.sql.Connection;
import java.sql.Statement;

public class ColumnDetector extends UpgradeDetector {

	private String tableName;
	private String columnName;

	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getColumnName() {
		return columnName;
	}
	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}

	
	@Override
	public boolean needUpdate(Connection connection,String databaseName) {
		return !isColumnExist(connection,databaseName+"."+this.tableName,this.columnName);
	}
	
	protected boolean isColumnExist(Connection connection,String tableName,String columnName){
		boolean res=false;
		if(tableName!=null && columnName!=null && connection!=null){
			  try
				{
					String query ="SELECT count(" + columnName +") FROM "+ tableName;
					Statement st = connection.createStatement();
					st.executeQuery(query);
					res = true;
					connection.close();
		    	}
				catch (Exception e) {
					res = false;	
				}  
		}
		return res;
	}
	


}
