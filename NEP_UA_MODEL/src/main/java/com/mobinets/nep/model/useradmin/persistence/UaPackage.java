package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the ua_package database table.
 * 
 */
@Entity
@Table(name="UA_PACKAGE")
public class UaPackage implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	@Temporal(TemporalType.TIMESTAMP)
	private Date changedate;

	private int enable;

	@Column(name="package_name")
	private String packageName;

	@Column(name = "orderIndex")
	private int orderIndex;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date insertdate;

	//bi-directional one-to-many association to UaFeature
	@OneToMany(mappedBy="uaPackage")
	private List<UaFeature> uaFeatures;

	public UaPackage() {
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Date getChangedate() {
		return this.changedate;
	}

	public void setChangedate(Date changedate) {
		this.changedate = changedate;
	}

	public int getOrderIndex() {
		return orderIndex;
	}

	public void setOrderIndex(int orderIndex) {
		this.orderIndex = orderIndex;
	}

	
	public int getEnable() {
		return this.enable;
	}

	public void setEnable(int enable) {
		this.enable = enable;
	}

	public String getPackageName() {
		return this.packageName;
	}

	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}

	public Date getInsertdate() {
		return this.insertdate;
	}

	public void setInsertdate(Date insertdate) {
		this.insertdate = insertdate;
	}

	public List<UaFeature> getUaFeatures() {
		return this.uaFeatures;
	}

	public void setUaFeatures(List<UaFeature> uaFeatures) {
		this.uaFeatures = uaFeatures;
	}

}