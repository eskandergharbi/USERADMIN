package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 * UaGroupRelationship entity. @author MyEclipse Persistence Tools
 */
@Entity
@Table(name = "UA_GROUP_RELATIONSHIP")
public class UaGroupRelationship implements Serializable {
	private static final long serialVersionUID = -7830077747163003796L;

	// Fields
	
	@Id
	@Column(name = "ID")
	private String id;
	@JoinColumn(name = "RELATIONSHIP_TYPE_ID")
	@ManyToOne()
	private UaRelationshipType uaRelationshipType;
	
	@JoinColumn(name = "TO_GROUP_ID")
	@ManyToOne()
	private UaGroup uaToGroup;
	
	@JoinColumn(name = "FROM_GROUP_ID")
	@ManyToOne()
	private UaGroup uaFromGroup;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date changedate;

	@Temporal(TemporalType.TIMESTAMP)
	private Date insertdate;

	// Constructors

	/** default constructor */
	public UaGroupRelationship() {
	}

	public UaGroupRelationship(
			UaRelationshipType uaRelationshipType, UaGroup uaToGroup,
			UaGroup uaFromGroup) {
		this.uaRelationshipType = uaRelationshipType;
		this.uaToGroup = uaToGroup;
		this.uaFromGroup = uaFromGroup;
	}

	// Property accessors
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	
	public UaRelationshipType getUaRelationshipType() {
		return this.uaRelationshipType;
	}

	public void setUaRelationshipType(UaRelationshipType uaRelationshipType) {
		this.uaRelationshipType = uaRelationshipType;
	}

	
	public UaGroup getUaToGroup() {
		return this.uaToGroup;
	}

	public void setUaToGroup(UaGroup uaToGroup) {
		this.uaToGroup = uaToGroup;
	}

	public UaGroup getUaFromGroup() {
		return this.uaFromGroup;
	}

	public void setUaFromGroup(UaGroup uaFromGroup) {
		this.uaFromGroup = uaFromGroup;
	}

	public Date getChangedate() {
		return changedate;
	}

	public void setChangedate(Date changedate) {
		this.changedate = changedate;
	}

	public Date getInsertdate() {
		return insertdate;
	}

	public void setInsertdate(Date insertdate) {
		this.insertdate = insertdate;
	}

}