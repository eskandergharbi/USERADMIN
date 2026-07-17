package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 * UaRelationshipType entity. @author MyEclipse Persistence Tools
 */
@Entity
@Table(name = "UA_RELATIONSHIP_TYPE")
public class UaRelationshipType implements Serializable {
	private static final long serialVersionUID = 1259363581659297791L;

	// Fields
	
	@Id
	private String id;
	@Column(name = "NAME")
	private String name;
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date insertdate;

	// Constructors

	/** default constructor */
	public UaRelationshipType() {
	}

	/** minimal constructor */
	public UaRelationshipType(String id, String name) {
		this.id = id;
		this.name = name;
	}


	// Property accessors
	
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Date getInsertdate() {
		return insertdate;
	}

	public void setInsertdate(Date insertdate) {
		this.insertdate = insertdate;
	}

}