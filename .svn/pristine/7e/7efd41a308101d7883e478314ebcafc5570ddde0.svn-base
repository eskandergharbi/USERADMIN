package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;


/**
 * The persistent class for the ua_action_pitem_mship database table.
 * 
 */
@Entity
@Table(name="UA_ACTION_PITEM_MSHIP")
public class UaActionPitemMship implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	//bi-directional many-to-one association to UaAction
	@ManyToOne
	@JoinColumn(name="action_id")
	private UaAction uaAction;

	//bi-directional many-to-one association to UaPermissionitemtype
	@ManyToOne
	@JoinColumn(name="permission_item_id")
	private UaPermissionitemtype uaPermissionitemtype;

	public UaActionPitemMship() {
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public UaAction getUaAction() {
		return this.uaAction;
	}

	public void setUaAction(UaAction uaAction) {
		this.uaAction = uaAction;
	}

	public UaPermissionitemtype getUaPermissionitemtype() {
		return this.uaPermissionitemtype;
	}

	public void setUaPermissionitemtype(UaPermissionitemtype uaPermissionitemtype) {
		this.uaPermissionitemtype = uaPermissionitemtype;
	}

}