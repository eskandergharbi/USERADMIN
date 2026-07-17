package com.mobinets.nep.ua.model.util;

import java.util.UUID;

import org.apache.log4j.Logger;

public class IdGenerator {
	
	private static Logger log = Logger.getLogger(IdGenerator.class);
	
	public static String createNewGUID() {
		try
		{
			return generateGUID();
		}
		catch(Exception e)
		{
			log.error(e);
		}
		return null;
	}
	
	public static String[] createNewMGUID(int idnumber) {
		String[] result = new String[idnumber];
		try
		{
			for (int i = 0; i < result.length; i++)
			{
				result[i] = generateGUID();
			}
		}
		catch(Exception e)
		{
			log.error(e);
		}
		return result;
	}
	
	public static String generateGUID() {
		String idString = UUID.randomUUID().toString();
		idString = idString.toUpperCase();
		idString = idString.replaceAll("-", "");
		return idString;
	}


	public static String[] generateKey(int i) {
		return createNewMGUID(i);
	}

}
