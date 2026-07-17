package com.mobinets.nep.ua.backend.support.sync;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.DbEnumSyncAble;
import com.mobinets.toolbox.ua.DbEnumValuesProvider;

/**
 * 
 * @author labidar
 *
 */

public class EnumToSync {
	
	private Class<?> enumClass;
	private String insertQueryFormat;
	private String updateQueryFormat;
	

	public Class<?> getEnumClass() {
		return enumClass;
	}
	
	public Object[] getEnumConstants(){
		Object[] enumConstants ={};
		if(enumClass.isEnum()){
			enumConstants = enumClass.getEnumConstants();
		}
		else
		{
			if(enumClass.isAnnotationPresent(DbEnumSyncAble.class))	{
				Method[] methods = ActionEnum.class.getMethods();
				for(Method method : methods) {
					if(method.isAnnotationPresent(DbEnumValuesProvider.class)){
						try 
						{
							enumConstants = (Object[]) method.invoke(null);
							break;
						} catch (IllegalArgumentException e) {
							throw new RuntimeException(">>> Error while trying to sync enum "+enumClass.getName());

						} catch (IllegalAccessException e) {
							throw new RuntimeException(">>> Error while trying to sync enum "+enumClass.getName());


						} catch (InvocationTargetException e) {
							throw new RuntimeException(">>> Error while trying to sync enum "+enumClass.getName());

						}
					}
				}
			}
		}

		return enumConstants;
	}
	
	public void setEnumClass(Class<?> enumClass) {
		this.enumClass = enumClass;
	}
	public String getInsertQueryFormat() {
		return insertQueryFormat;
	}
	public void setInsertQueryFormat(String insertQueryFormat) {
		this.insertQueryFormat = insertQueryFormat;
	}
	public String getUpdateQueryFormat() {
		return updateQueryFormat;
	}
	public void setUpdateQueryFormat(String updateQueryFormat) {
		this.updateQueryFormat = updateQueryFormat;
	}
	
}
