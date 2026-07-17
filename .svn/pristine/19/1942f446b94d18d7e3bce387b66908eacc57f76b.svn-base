package com.mobinets.nep.model.useradmin.persistence;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.toolbox.ua.PermissionItemType;

@Entity
@Table(name = "PERMISSION_ITEMS_MV")
public class UaPermissionItem implements Serializable {
	
	private static final long serialVersionUID = 1;
	
	@Id
	@Column(name = "ID")
	private String id;
	
	@Column(name = "NAME")
	private String name;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "TYPE")
	private PermissionItemType type;
	

	public UaPermissionItem() {
	}

	public UaPermissionItem(String id, String name,
			PermissionItemType type) {
		this.id = id;
		this.name = name;
		this.type = type;
	}

	public UaPermissionItem(UaPermissionItem toCopy) {
		this(toCopy.id, toCopy.name, toCopy.type);
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public PermissionItemType getType() {
		return type;
	}
	
	public void setType(PermissionItemType type) {
		this.type = type;
	}

}
