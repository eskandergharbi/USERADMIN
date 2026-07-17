/**
 * 
 */
package com.mobinets.nep.ua.backend.support.sync;

import java.sql.Connection;
import java.util.Arrays;

import javax.sql.DataSource;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.ModuleEnum;

/**
 * @author majouz
 *
 */
public class DynamicActionExecutor implements HasLogger{
	
	final String actionQuery;
	final String actionModuleQuery;
	final DataSource dataSource;
	
	public DynamicActionExecutor(String actionQuery, String actionModuleQuery, DataSource dataSource) {
		super();
		this.actionQuery = actionQuery;
		this.actionModuleQuery = actionModuleQuery;
		this.dataSource = dataSource;
	}
	
	public void syncAction(String action, ModuleEnum...modules) {
		getLogger().info(">>> START sync dynamic action: "+ action+" "+Arrays.asList(modules));
		ActionEnum dynamicAction = new ActionEnum(action, modules);
		Connection connection = null;
		try {
			connection = dataSource.getConnection();
			DynamicActionToSync syncAction = new DynamicActionToSync(actionQuery, dynamicAction);
			DynamicActionToSync syncActionModule = new DynamicActionToSync(actionModuleQuery, dynamicAction);
			
			
			DbEnumSync dbEnumSync = new DbEnumSync();
			dbEnumSync.setEnumsToSync(Arrays.asList(syncAction, syncActionModule));
			dbEnumSync.doExecute(connection);
			connection.commit();
		}
		catch(Exception e) {
			throw new RuntimeException(e);
		}
		finally {
			try {connection.close();}catch(Exception e) {}
			getLogger().info(">>> END sync dynamic action: "+ action+" "+Arrays.asList(modules));
		}
	}
	

}
