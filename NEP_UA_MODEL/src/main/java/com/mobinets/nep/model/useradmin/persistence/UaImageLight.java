package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;

/**
 * The persistent class for the ua_image database table.
 * 
 */
@Entity
@Table(name="UA_IMAGE")
public class UaImageLight implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private  String id;

	@Column(name="image_name")
	private String ImageName;

	public UaImageLight() {
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getImageName() {
		return ImageName;
	}

	public void setImageName(String imageName) {
		ImageName = imageName;
	}

}