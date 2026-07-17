package com.mobinets.nep.user.services;


public class PingConnectionServiceImpl implements PingConnectionService {
	
	private static long ping_at_startup_time = System.currentTimeMillis();
	
	public long ping() {
		return ping_at_startup_time;
	}
	
}
