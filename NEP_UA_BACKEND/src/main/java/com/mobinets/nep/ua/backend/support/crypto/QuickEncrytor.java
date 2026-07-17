package com.mobinets.nep.ua.backend.support.crypto;

import java.util.Random;

public class QuickEncrytor {
	
	private static Random random = new Random();
	
	private static int j = 7;
	private static int k = 3;
	
	public static String encrypt(String str) {
		if(str == null)
			return null;
		char[] buf = new char[str.length()];
		for(int i = 0; i < str.length(); i++) {
			buf[i] = (char) ((str.charAt(i) ^ k) + j);
		}
		for(int i = 0; i < str.length() / 2; i++) {
			char c = buf[i];
			buf[i] = buf[str.length() - 1 -  i];
			buf[str.length() - 1 -  i] = c;
		}
		return new String(buf);
	}
	
	public static String decrypt(String str) {
		if(str == null)
			return null;
		char[] buf = new char[str.length()];
		for(int i = 0; i < str.length(); i++) {
			buf[i] = (char) ((str.charAt(i) - j) ^ k);
		}
		for(int i = 0; i < str.length() / 2; i++) {
			char c = buf[i];
			buf[i] = buf[str.length() - 1 -  i];
			buf[str.length() - 1 -  i] = c;
		}
		return new String(buf);
	}

	private static String randomString(int size) {
		char[] buf = new char[size];
		for(int i=0; i < size; i++) {
			buf[i] = randomChar();
		}
		return new String(buf);
	}

	private static char randomChar() {
		char res = (char) random.nextInt(256);
		return res;
	}

	public static void main(String[] args) {
		for(int i = 0; i < 100; i++) {
			String str = randomString(15);
			String str1 = encrypt(str);
			String str2 = decrypt(str1);
			if(!str.equals(str2))
				System.out.println("issue detected for the sample: " + str);
		}
		System.out.println(encrypt("Abou selwan 123"));
	}
	
}
