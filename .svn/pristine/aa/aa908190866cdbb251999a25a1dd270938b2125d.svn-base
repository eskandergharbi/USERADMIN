package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;


/**
 * The persistent class for the ua_user_membership database table.
 * 
 */
@Entity
@Table(name="UA_USER_MEMBERSHIP")
public class UaUserMembership implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	//bi-directional many-to-one association to UaGroup
	@ManyToOne
	@JoinColumn(name="group_id")
	private UaGroup uaGroup;

	//bi-directional many-to-one association to UaUser
	@ManyToOne
	@JoinColumn(name="user_id")
	private UaUser uaUser;

	public UaUserMembership() {
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public UaGroup getUaGroup() {
		return this.uaGroup;
	}

	public void setUaGroup(UaGroup uaGroup) {
		this.uaGroup = uaGroup;
	}

	public UaUser getUaUser() {
		return this.uaUser;
	}

	public void setUaUser(UaUser uaUser) {
		this.uaUser = uaUser;
	}

}