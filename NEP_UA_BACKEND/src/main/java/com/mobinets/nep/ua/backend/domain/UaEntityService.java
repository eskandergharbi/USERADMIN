/**
 * 
 */
package com.mobinets.nep.ua.backend.domain;

import com.mobinets.nep.client.backend.service.GenericEntityService;

/**
 * @author majouz
 *
 */
public class UaEntityService<E, ID> extends GenericEntityService<E, ID> {

	
	public E findOneOrNull(ID id) {
		E entity = null;
		try {
			entity = getRepository().getOne(id);
		}
		catch(Exception e) {}
		return entity;
	}

}
