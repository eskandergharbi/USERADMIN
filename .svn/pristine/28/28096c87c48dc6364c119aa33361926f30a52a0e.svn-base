package com.mobinets.nep.ua.backend.support.sync;

import com.mobinets.toolbox.ua.ActionEnum;

public class DynamicActionToSync extends EnumToSync{

	private final ActionEnum action;
	
	public DynamicActionToSync(String insertQuery, ActionEnum action) {
		this.action = action;
		setInsertQueryFormat(insertQuery);
		
	}
	
	@Override
	public Object[] getEnumConstants() {
		return new Object[] {action};
	}
	
	@Override
	public Class<?> getEnumClass() {
		return ActionEnum.class;
	}
	
}
