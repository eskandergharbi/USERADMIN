package com.mobinets.nep.ua.backend.support.db;
/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 */
import java.sql.Connection;
public class StoredProcSync extends FeatureExecutor{

	private String purpose;
	private String storedProcName;
	private String storedProcDefinition;
	public String getStoredProcDefinition() {
		return storedProcDefinition;
	}
	public void setStoredProcDefinition(String storedProcDefinition) {
		this.storedProcDefinition = storedProcDefinition;
	}
	public String getStoredProcName() {
		return storedProcName;
	}
	public void setStoredProcName(String storedProcName) {
		this.storedProcName = storedProcName;
	}
	public String getPurpose() {
		return purpose;
	}
	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}
	@Override
	public void doExecute(Connection connection) {
		SqlExecutor sqlExecutor = new SqlExecutor();
		try
		{
			sqlExecutor.createOrUpdateStoredProc(connection, storedProcName, storedProcDefinition);
			sqlExecutor.executeStoredProc(connection, storedProcName);
		} 
		catch (Exception e) {
			e.printStackTrace();
		} 
	}
	@Override
	public void showLogMessage(String description) {
		System.out.println("\n>>>>database synchronization of completed succesfully for the " + description +"feature");
		
	}


}
