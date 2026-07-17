package com.mobinets.nep.ua.backend.support.dao;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;

import javax.persistence.EntityManager;

import org.hibernate.Query;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.model.useradmin.exception.UserAdminException;

@Transactional
public class UaHelperDaoImpl implements UaHelperDao {

	private static final Logger log = LoggerFactory.getLogger(UaHelperDaoImpl.class);
	
	@Autowired
    private EntityManager entityManager;
	
	public Session getCurrentSession() {
		return entityManager.unwrap(Session.class);
	}
    
    
	public Object save(Object o) throws UserAdminException {
		log.debug("saving " + o.getClass().getSimpleName() + " instance");
		try {
			o = getCurrentSession().save(o);
			log.debug("save successful");
			return o;
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw new UserAdminException(re);
		}
	}

	public Object update(Object o) throws UserAdminException {
		log.debug("updating " + o.getClass().getSimpleName() + " instance");
		try {
			o = getCurrentSession().merge(o);
			//getSession().update(o);
			log.debug("update successful");
			return o;
		} catch (RuntimeException re) {
			log.error("update failed", re);
			throw new UserAdminException(re);
		}
	}

	public void delete(Object o) throws UserAdminException {

		log.debug("deleting " + o.getClass().getSimpleName() + " instance");
		try {
			getCurrentSession().delete(o);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw new UserAdminException(re);
		}
	}
	@Transactional
	public Filter entity(Class<?> clazz) throws UserAdminException {

		return new Filter(clazz,getCurrentSession());
	}
	public List<?> executeSelectQuery(String statement,HashMap<String,Object> params)  throws UserAdminException{
		
		List<?> list = null;
		try 
		{
			Query query = getCurrentSession().createQuery(statement);
			for(String key:params.keySet()) 
			{
				if(params.get(key) instanceof Collection<?>)
					query.setParameterList(key, (Collection<?>) params.get(key));
				else
					query.setParameter(key, params.get(key));
			}
			 list =query.list();
		}
		catch (RuntimeException re) {
			log.error("Select failed", re);
			throw new UserAdminException(re);
		}
		return list;
	}

public List<?> executeSelectNonParamQuery(String statement)  throws UserAdminException{
		
		List<?> list = null;
		try 
		{
			Query query = getCurrentSession().createQuery(statement);
			 list =query.list();
		}
		catch (RuntimeException re) {
			log.error("Select failed", re);
			throw new UserAdminException(re);
		}
		return list;
	}

	public List<?> executeSqlSelectQuery(String statement, HashMap<String, Object> params) throws UserAdminException {
		List<?> list = null;
		try 
		{
			Query query = getCurrentSession().createSQLQuery(statement);
			if (params != null)
			{
				for (String key : params.keySet())
				{
					query.setParameter(key, params.get(key));
				}
			}
			list = query.list();
		}
		catch (RuntimeException re) {
			log.error("Select failed", re);
			throw new UserAdminException(re);
		}
		return list;
	}

}
