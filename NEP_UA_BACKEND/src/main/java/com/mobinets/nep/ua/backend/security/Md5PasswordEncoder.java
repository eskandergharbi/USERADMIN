/**
 * 
 */
package com.mobinets.nep.ua.backend.security;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * @author majouz
 *
 */
public class Md5PasswordEncoder implements PasswordEncoder{

	@Override
	public String encode(CharSequence rawPass) {
		return encodePassword(String.valueOf(rawPass));
	}

	@Override
	public boolean matches(CharSequence rawPass, String encPass) {
		String pass1 = "" + encPass;
        String pass2 = encodePassword(String.valueOf(rawPass));

        return pass1.equals(pass2);
	}
	
	public String encodePassword(String password, Object salt) {
		return encodePassword(password);
	}
	
	public String encodePassword(String password) {
		return getMd5(password);
	}
	
	public static String getMd5(String _input) {
	    try {
	    	String input = _input != null ? _input : "";
	        // Static getInstance method is called with hashing SHA
	        MessageDigest md = MessageDigest.getInstance("MD5");

	        // digest() method called
	        // to calculate message digest of an input
	        // and return array of byte
	        byte[] messageDigest = md.digest(input.getBytes());

	        // Convert byte array into signum representation
	        BigInteger no = new BigInteger(1, messageDigest);

	        // Convert message digest into hex value
	        String hashtext = no.toString(16);

	        while (hashtext.length() < 32) {
	            hashtext = "0" + hashtext;
	        }

	        return hashtext;
	    }

	    // For specifying wrong message digest algorithms
	    catch (NoSuchAlgorithmException e) {
	        System.out.println("Exception thrown"
	                + " for incorrect algorithm: " + e);
	        return null;
	    }
	}

	
}
