package com.mobinets.toolbox.clipboard;

import com.mobinets.toolbox.ua.Image;

public interface ImageService{
	
	boolean getIsImageExist(String imageId);
	String uploadImage(Image image);
}
