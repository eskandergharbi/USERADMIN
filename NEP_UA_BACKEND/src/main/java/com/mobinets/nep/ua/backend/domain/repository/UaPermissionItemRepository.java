/**
 * 
 */
package com.mobinets.nep.ua.backend.domain.repository;

import org.springframework.stereotype.Repository;

import com.mobinets.nep.model.useradmin.persistence.UaPermissionItem;
import com.mobinets.nep.ua.backend.domain.UaEntityRepository;

/**
 * @author majouz
 *
 */
@Repository
public interface UaPermissionItemRepository extends UaEntityRepository<UaPermissionItem, String> {

}
