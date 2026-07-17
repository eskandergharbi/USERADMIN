package com.mobinets.nep.ua.backend.support.sync;

import groovy.lang.Binding;
import groovy.lang.GroovyShell;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;

import com.mobinets.nep.ua.backend.support.db.FeatureExecutor;
import com.mobinets.nep.ua.backend.support.db.SqlExecutor;
/**
 * 
 * @author labidar
 *
 */

public class DbEnumSync extends FeatureExecutor{
	
	private static final Logger log = Logger.getLogger(DbEnumSync.class);
	List<EnumToSync> enumsToSync;
	
	public List<EnumToSync> getEnumsToSync() {
		return enumsToSync;
	}
	public void setEnumsToSync(List<EnumToSync> enumsToSync) {
		this.enumsToSync = enumsToSync;
	}


	public void syncEnums(Connection connection) throws SQLException{
		SqlExecutor sqlExecutor = new SqlExecutor(connection,null);
		
		for (EnumToSync enumToSync : enumsToSync) {
			System.out.println(">>>>> Start insert and update for "
					+ enumToSync.getEnumClass().toString() + " ...");
			for (Object object : enumToSync.getEnumConstants()) {
				if (enumToSync.getInsertQueryFormat() != null) {
					String sqlInsert = groovyEvaluate(
							enumToSync.getInsertQueryFormat(), object);
					if(sqlInsert != null)
					{
						if (sqlExecutor.executeStatement(sqlInsert) == 0) {
							if (enumToSync.getUpdateQueryFormat() != null) {
								try {

									String sqlUpdate = groovyEvaluate(
											enumToSync.getUpdateQueryFormat(),
											object);
									sqlExecutor.executeStatement(sqlUpdate);

								} catch (SQLException e) {
									log.error(e);
								}

							}
						}
					}
					
				}
			}
			System.out.println(">>|| finish insert and update for "
					+ enumToSync.getEnumClass().toString() + ".");
		}
	}
	
	
    public static String groovyEvaluate(String groovyFormat, Object param) {
        Binding binding = new Binding();
       
        if(param != null)
        {
               binding.setVariable("o", param);
        }
        
        GroovyShell groovyShell = new GroovyShell(binding);
        String result = null;
        try
        {
               result = (String) groovyShell.evaluate(groovyFormat);
        }
        catch(Throwable th)
        {
               th.printStackTrace();
        }
        return result;
  }
	@Override
	public void doExecute(Connection connection) {
		try{
			syncEnums(connection);
		}
		catch(SQLException e)
		{
			log.error(e);
		}
	}
	@Override
	public void showLogMessage(String description) {
		// TODO Auto-generated method stub
		
	}
}
