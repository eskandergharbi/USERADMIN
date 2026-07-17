package com.mobinets.nep.ua.backend.support.db;

import java.sql.Connection;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author amallat
 */
public abstract class FeatureExecutor {
	public abstract void doExecute(Connection connection);
	
	public abstract void showLogMessage(String description);
}
