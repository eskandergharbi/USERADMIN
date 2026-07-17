package com.mobinets.nep.ua.backend.support.db;
/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 */
import java.sql.Connection;

public abstract class FeatureSynchronizeDefinition {
	public abstract void doSynchronize(Connection connection);
}
