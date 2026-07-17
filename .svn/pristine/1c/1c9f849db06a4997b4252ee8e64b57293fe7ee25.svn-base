package com.mobinets.nep.ua.backend.support.sync;

import java.util.Random;

import com.mobinets.nep.api.connect.jdbc.DBDefinition;
import com.mobinets.nep.api.connect.jdbc.config.DBConfig;
import com.mobinets.toolbox.ua.ModuleEnum;

public class TestDynamicSync {

	static String actionInsert="\"insert into UA_ACTION(ID,ACTION_NAME,GROUP_ID,ENABLE,INSERTDATE,CHANGEDATE) values (\\'\"+o.id()+\"\\' ,\\'\"+o.toString()+\"\\' , 'NEW_RELEASE', 1, SYSDATE, SYSDATE)\"";
	static String moduleActionInsert= "o.getActionModuleQuery(\"oracle\")";
	
	public static void main(String[] args) {
		
		DBDefinition cfg = DBConfig.jdbcUrl("jdbc:oracle:thin:@127.0.0.1:1521:orcl")
				.driver("oracle.jdbc.driver.OracleDriver")
				.username("DEV_OMANTEL").password("DEV_OMANTEL")
				.connectionTimeout(1000)
				.maxPoolSize(1)
				.build();
		
		
		int randomInt = new Random().nextInt(10000);
		DynamicActionExecutor das = new DynamicActionExecutor(actionInsert, moduleActionInsert, cfg.getDataSource());
		das.syncAction("TESTF_DYN_ACTION_FN_"+randomInt, ModuleEnum.FIXED_NETWORK);
	}

}
