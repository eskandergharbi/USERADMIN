package com.mobinets.nep.ua.backend.support.db;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 */
import java.nio.charset.Charset;
import java.sql.Connection;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Statement;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
public class SqlExecutor {

	private Connection connection;
	private String executionScriptFile;

	public SqlExecutor(Connection connection,String executionScriptFile){
       this.connection=connection;
       this.executionScriptFile=executionScriptFile;
	}
	public SqlExecutor(){
	}
	
	public void executeSql()throws IOException, SQLException{
		String s = new String();
		StringBuffer sb = new StringBuffer();
		InputStream in = getClass().getResourceAsStream(executionScriptFile);
		// be sure to not have line starting with "--" or "/*" or any other
		// non alphabetical character
		InputStreamReader insr = new InputStreamReader(in, Charset.defaultCharset());
		BufferedReader br = new BufferedReader(insr);

		while ((s = br.readLine()) != null) {
			sb.append(s + " ");
		}
		br.close();
		insr.close();
		in.close();

		// here is our splitter ! We use ";" as a delimiter for each request
		// then we are sure to have well formed statements
		String[] inst = sb.toString().split(";");


		for (int i = 0; i < inst.length; i++) {
			executeStatement(inst[i]);
		}
		
		Connection c = getConnection();
		c.close();
	}
	
	public int executeStatement(String statement) throws SQLException {
		Connection c = getConnection();
		Statement st = c.createStatement();

		// we ensure that there is no spaces before or after the request
		// string
		// in order to not execute empty statements
		String trim = statement.trim();
		if (!trim.equals("")) {
			try {
				st.executeUpdate(trim);
				st.close();
//				System.out.println(">>" + niceString(trim));
			} catch (SQLException e) {
				st.close();
				return 0;
			}
		}
		return 1;
	}
	@SuppressWarnings("unused")
	private String niceString(String string) {
		if (string.length() > 128)
			return string.substring(0, 124) + "...";
		return string;
	}

	public Connection getConnection() {
		return connection;
	}

	public void setConnection(Connection connection) {
		this.connection = connection;
	}

	public String getExecutionScriptFile() {
		return executionScriptFile;
	}

	public void setExecutionScriptFile(String executionScriptFile) {
		this.executionScriptFile = executionScriptFile;
	}
	public void createOrUpdateStoredProc(Connection connection,String storedProcName,String storedProcDefinition) 
			 throws IOException, SQLException{
		if(connection!=null && storedProcName!=null&&storedProcDefinition!=null){
			//Drop the stored procedure if exist
			String dropQuery= "DROP PROCEDURE if exists `"+storedProcName+"`";
			Statement st = connection.createStatement();
			st.executeUpdate(dropQuery); 
			
			//build the stored procedure definition
			String s = new String();
			StringBuffer sb = new StringBuffer();
			InputStream in = getClass().getResourceAsStream(storedProcDefinition);
			InputStreamReader insr = new InputStreamReader(in, Charset.defaultCharset());
			BufferedReader br = new BufferedReader(insr);
			while ((s = br.readLine()) != null) {
				sb.append(s + " ");
			}
			br.close();
			insr.close();
			in.close();
			
			//create the stored procedure
			st = connection.createStatement();
			st.executeUpdate(sb.toString()); 
			System.out.println(">>>The stored procedure "+ storedProcName+ " is created succesfully");
	 	}
		else
	 	{
			System.out.println(">>> createOrUpdateStoredProc not executed , one of the parameters in null");
	 	} 
	}
	
	public void executeStoredProc(Connection connection,String storedProcName)
			throws IOException, SQLException{
		if(connection!=null && storedProcName!=null){
			//execute the stored procedure
			CallableStatement proc_stmt = connection.prepareCall("{ call "+ storedProcName+" }");
			proc_stmt.executeQuery();
			System.out.println(">>>The stored procedure "+ storedProcName+ " is executed succesfully");
		}
		else
		{
			System.out.println(">>> executeStoredProc not executed , one of the parameters in null");
		}
	}

}
