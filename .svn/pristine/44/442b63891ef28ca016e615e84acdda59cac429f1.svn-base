package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;

import com.mobinets.nep.ua.model.util.IdGenerator;




/**
 * The persistent class for the ua_package_dependency database table.
 * 
 */
@Entity
@Table(name="UA_PACKAGE_DEPENDENCY")
public class UaPackageDependency implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	//bi-directional many-to-one association to UaPackage
	@ManyToOne
	@JoinColumn(name="package_srcid", insertable = true, updatable = true)
	private UaPackage uaPackageSrc;

	//bi-directional many-to-one association to UaPackage
	@ManyToOne
	@JoinColumn(name="package_destid", insertable = true, updatable = true)
	private UaPackage uaPackageDest;
	
	
	public UaPackageDependency() {
	}

	public UaPackageDependency(UaPackage srcPackage, UaPackage destPackage) {
		id = IdGenerator.generateGUID();
		this.uaPackageSrc = srcPackage;
		this.uaPackageDest = destPackage;
	}
	
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public UaPackage getUaPackageSrc() {
		return uaPackageSrc;
	}

	public void setUaPackageSrc(UaPackage uaPackageSrc) {
		this.uaPackageSrc = uaPackageSrc;
	}

	public UaPackage getUaPackageDest() {
		return uaPackageDest;
	}

	public void setUaPackageDest(UaPackage uaPackageDest) {
		this.uaPackageDest = uaPackageDest;
	}



}