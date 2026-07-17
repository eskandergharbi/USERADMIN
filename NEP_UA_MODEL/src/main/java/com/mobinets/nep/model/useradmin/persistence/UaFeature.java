package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;

import java.util.Date;
import java.util.List;

/**
 * The persistent class for the ua_feature database table.
 * 
 */

@Entity
@Table(name = "UA_FEATURE")
public class UaFeature implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String id;

	@Temporal(TemporalType.TIMESTAMP)
	private Date changedate;
	
	@Column(name = "orderIndex")	
	private int orderIndex;

	private int enable;

	@Column(name = "feature_name")
	private String featureName;

	@Temporal(TemporalType.TIMESTAMP)
	private Date insertdate;

	// bi-directional many-to-one association to UaPackage
	@ManyToOne
	@JoinColumn(name = "package_id")
	private UaPackage uaPackage;

	// bi-directional many-to-one association to UaTopic
	@ManyToOne
	@JoinColumn(name = "topic_id", nullable=true)
	private UaTopic uaTopic;


	
	// bi-directional many-to-one association to UaAction
	@OneToMany(mappedBy = "uaFeature", fetch = FetchType.EAGER)
	private List<UaAction> uaActions;

	public UaFeature() {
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

	public String getFeatureName() {
		return this.featureName;
	}

	public void setFeatureName(String featureName) {
		this.featureName = featureName;
	}

	public Date getInsertdate() {
		return this.insertdate;
	}

	public void setInsertdate(Date insertdate) {
		this.insertdate = insertdate;
	}

	public List<UaAction> getUaActions() {
		return this.uaActions;
	}

	public void setUaActions(List<UaAction> uaActions) {
		this.uaActions = uaActions;
	}

	public UaPackage getUaPackage() {
		return this.uaPackage;
	}

	public void setUaPackage(UaPackage uaPackage) {
		this.uaPackage = uaPackage;
	}
	
	public UaTopic getUaTopic() {
		return uaTopic;
	}

	public void setUaTopic(UaTopic uaTopic) {
		this.uaTopic = uaTopic;
	}

	
	
	
}
