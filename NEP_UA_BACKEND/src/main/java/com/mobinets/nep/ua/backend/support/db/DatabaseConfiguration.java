package com.mobinets.nep.ua.backend.support.db;
/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 */
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

public class DatabaseConfiguration {
	private String dataBaseName;
	private String url;
	private ConnectionConfiguration connectionConfiguration;
	private Connection connection;
	

	public DatabaseConfiguration(){
		try {
//			Class.forName("com.mysql.jdbc.Driver");
			Class.forName("oracle.jdbc.driver.OracleDriver");
		} 
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	public DatabaseConfiguration(String dataBaseName,String url,ConnectionConfiguration connectionConfiguration) {
		this(); 
		this.url=url;
		this.connectionConfiguration=connectionConfiguration;
		this.dataBaseName=dataBaseName;
	}
    public Connection getDefaultConnection() throws SQLException {
    	if(connectionConfiguration!=null)
    		return DriverManager.getConnection(connectionConfiguration.getDefaulturl(),connectionConfiguration.getUsername(), connectionConfiguration.getPassword());
	    return null;
    }
    public String getDataBaseName() {
		return dataBaseName;
	}
	public void setDataBaseName(String dataBaseName) {
		this.dataBaseName = dataBaseName;
	}
	public String getUrl() {
		return url;
	}


	public void setUrl(String url) {
		this.url = url;
	}


	public ConnectionConfiguration getConnectionConfiguration() {
		return connectionConfiguration;
	}


	public void setConnectionConfiguration(ConnectionConfiguration connectionConfiguration) {
		this.connectionConfiguration = connectionConfiguration;
	}

	public Connection getConnection(){
			try
		    {
				connection =  DriverManager.getConnection(url, connectionConfiguration.getUsername(), connectionConfiguration.getPassword());
			}
		    catch (Exception e) 
		    {
				return null;
			}
		return this.connection;
    }
	public void setConnection(Connection connection) {
		this.connection = connection;
	}

}
