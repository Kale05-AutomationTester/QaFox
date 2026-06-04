package com.QARegistration;

import java.util.Date;

public class GenerateGmailUsingTS {
	public static void main(String[] args) {
		Date date = new Date();
		String emailWithoutSpace = date.toString().replaceAll(" ", "");
		String withotColon = emailWithoutSpace.replaceAll(":" ,"");
		String email = withotColon + "@gmail.com" ;
		System.out.println(email);
	}

}
