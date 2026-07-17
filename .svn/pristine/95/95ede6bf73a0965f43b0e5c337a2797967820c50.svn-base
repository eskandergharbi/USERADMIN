package com.mobinets.nep.ua.backend;

import com.mobinets.toolbox.clipboard.ImageService;
import com.mobinets.toolbox.ua.Image;

public class ImageServiceImpl implements ImageService {

	private UserAdminManager userAdminManager;
	
	public ImageServiceImpl(UserAdminManager userAdminManager) {
		this.userAdminManager = userAdminManager;
	}
	
	@Override
	public boolean getIsImageExist(String imageId) {
		return userAdminManager.getIsImageExist(imageId);
	}
	
	@Override
	public String uploadImage(Image image) {
		return userAdminManager.saveImage(image);
	}

}
