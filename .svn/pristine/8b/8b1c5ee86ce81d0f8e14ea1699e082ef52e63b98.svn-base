package com.mobinets.nep.ua.backend.support.db;
/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 */
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TableRecordDetector extends UpgradeDetector {

	private String tableName;
	private String columnName;
	private String columnValue;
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
	
	public String getColumnValue() {
		return columnValue;
	}
	public void setColumnValue(String columnValue) {
		this.columnValue = columnValue;
	}

	
	@Override
	public boolean needUpdate(Connection connection,String databaseName) {
		return !isRecordExist(connection,databaseName+"."+this.tableName,this.columnName,this.columnValue);
	}
	
	protected boolean isRecordExist(Connection connection,String tableName,String columnName, String columnValue){
		boolean isRecordExist=false;
		if(tableName!=null && columnValue!=null && connection!=null){
			  try
				{
					String query ="SELECT  * FROM "+ tableName + " where "+columnName+ " = "+columnValue;
					Statement st = connection.createStatement();
					ResultSet resultSet = st.executeQuery(query);
					int rowCount = 0;   
					while ( resultSet.next() )   
					{   
					    rowCount++;
						if (rowCount>0) { 
							isRecordExist= true;
							break;
						}
					}   
					connection.close();
		    	}
				catch (Exception e) {
					return false;	
				}  
		}
		return isRecordExist;
	}
	


}
