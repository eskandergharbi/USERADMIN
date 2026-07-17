package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;



/**
 * The persistent class for the ua_topic database table.
 * 
 */
@Entity
@Table(name="UA_TOPIC")
public class UaTopic implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private  String id;

	@Column(name="description")
	private String FeatureDescription;

	@Column(name="userguide")
	private String FeatureUserGuide;
	
	@Column(name="vtp")
	private String FeatureVTP;


	public UaTopic() {
	}

	public   String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getFeatureDescription() {
		return this.FeatureDescription;
	}

	public void setFeatureDescription(String FeatureDescription) {
		this.FeatureDescription = FeatureDescription;
	}

	public String getFeatureUserGuide() {
		return this.FeatureUserGuide;
	}

	public void setFeatureUserGuide(String FeatureUserGuide) {
		this.FeatureUserGuide = FeatureUserGuide;
	}

	public String getFeatureVTP() {
		return this.FeatureVTP;
	}

	public void setFeatureVTP(String FeatureVTP) {
		this.FeatureVTP = FeatureVTP;
	}

}