package com.mobinets.nep.ua.backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import com.mobinets.nep.client.app.EventServiceDelegate;
import com.mobinets.toolbox.ua.UserEvent;


@Component
public class UserServiceDelegate extends EventServiceDelegate<UserEvent> {
	
	@Autowired
	public UserServiceDelegate(UserEventManager userEventManager, Environment env) {
		super((event) -> createUserEvent(userEventManager, event), env, UserServiceDelegate::toString);
	}
	
	
	private static void createUserEvent(UserEventManager userEventManager, UserEvent event) {
		try
		{
			userEventManager.createUserEvent(event);
		}
		catch(Exception e)
		{
			throw new RuntimeException(e);
		}
	}
	
	private static String toString(UserEvent event) {
		return "[" + event.getUserName() + "], [" + event.getAction() + "]";
	}
	
}
