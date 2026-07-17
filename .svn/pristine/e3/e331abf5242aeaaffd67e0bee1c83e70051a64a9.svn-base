package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;
import javax.persistence.*;

/**
 * The persistent class for the ua_image database table.
 * 
 */
@Entity
@Table(name="UA_IMAGE")
public class UaImage implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private  String id;

	@Column(name="image_name")
	private String ImageName;

	@Column(name="image")
	private byte[] Image;


	public UaImage() {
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

	public byte[] getImage() {
		return Image;
	}

	public void setImage(byte[] image) {
		Image = image;
	}


}