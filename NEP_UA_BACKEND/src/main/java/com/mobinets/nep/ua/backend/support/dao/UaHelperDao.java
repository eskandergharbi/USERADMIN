package com.mobinets.nep.ua.backend.support.dao;

import java.util.HashMap;
import java.util.List;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;



public interface UaHelperDao {
	
	 Object save(Object o) throws UserAdminException;
	
	 Object update(Object o) throws UserAdminException;
	
	 void delete(Object o) throws UserAdminException;
	
	 Filter entity(Class<?> clazz) throws UserAdminException;
	
	 List<?> executeSelectQuery(String statement,HashMap<String,Object> params) throws UserAdminException;
	
	 List<?> executeSelectNonParamQuery(String statement) throws UserAdminException;
	
	 List<?> executeSqlSelectQuery(String statement, HashMap<String, Object> params) throws UserAdminException;
	
}