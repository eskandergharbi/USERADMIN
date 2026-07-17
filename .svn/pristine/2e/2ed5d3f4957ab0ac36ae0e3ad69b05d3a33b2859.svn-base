package com.mobinets.nep.ua.backend.support.db;

import java.sql.Connection;

public class InverseTableRecordDetector extends TableRecordDetector{
	
	@Override
	public boolean needUpdate(Connection connection, String databaseName) {
		return isRecordExist(connection, databaseName + "." + getTableName(), getColumnName(), getColumnValue());
	}
}
