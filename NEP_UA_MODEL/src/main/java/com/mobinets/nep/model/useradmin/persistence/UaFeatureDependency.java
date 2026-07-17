package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;

import com.mobinets.nep.ua.model.util.IdGenerator;





/**
 * The persistent class for the ua_feature_dependency database table.
 * 
 */
@Entity
@Table(name="UA_FEATURE_DEPENDENCY")
public class UaFeatureDependency implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	//bi-directional many-to-one association to UaFeature
	@ManyToOne
	@JoinColumn(name="feature_srcid", insertable = true, updatable = true)
	private UaFeature uaFeatureSrc;

	//bi-directional many-to-one association to UaFeature
	@ManyToOne
	@JoinColumn(name="feature_destid", insertable = true, updatable = true)
	private UaFeature uaFeatureDest;
	
	
	public UaFeatureDependency() {
	}
	
	public UaFeatureDependency(UaFeature srcFeature, UaFeature destFeature) {
		id = IdGenerator.generateGUID();
		this.uaFeatureSrc = srcFeature;
		this.uaFeatureDest = destFeature;
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public UaFeature getUaFeatureSrc() {
		return uaFeatureSrc;
	}

	public void setUaFeatureSrc(UaFeature uaFeatureSrc) {
		this.uaFeatureSrc = uaFeatureSrc;
	}

	public UaFeature getUaFeatureDest() {
		return uaFeatureDest;
	}

	public void setUaFeatureDest(UaFeature uaFeatureDest) {
		this.uaFeatureDest = uaFeatureDest;
	}

	

}