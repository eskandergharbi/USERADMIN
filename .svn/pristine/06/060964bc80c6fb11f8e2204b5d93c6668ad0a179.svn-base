package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;


/**
 * The persistent class for the ua_action_module_membership database table.
 * 
 */
@Entity
@Table(name="UA_ACTION_MODULE_MEMBERSHIP")
public class UaActionModuleMembership implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	//bi-directional many-to-one association to UaAction
	@ManyToOne
	@JoinColumn(name="action_id")
	private UaAction uaAction;

	//bi-directional many-to-one association to UaModule
	@ManyToOne
	@JoinColumn(name="module_id")
	private UaModule uaModule;

	public UaActionModuleMembership() {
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

	public UaModule getUaModule() {
		return this.uaModule;
	}

	public void setUaModule(UaModule uaModule) {
		this.uaModule = uaModule;
	}

}