package com.Temp;

import java.util.Date;

public class GenerateEmailID {
public static void main(String[] args) {
	 Date date = new Date(); // Date is class from java
	 System.out.println(date);//Fri May 01 17:59:45 IST 2026 it include spaces and colon
	 
	 // Convert it into string and remove spaces 
	   String dateString = date.toString(); // conversion
	   
	  String withOutSpaceEmail = dateString.replaceAll(" ",""); //  ("\\s" ,"") 
	  System.out.println(withOutSpaceEmail); //FriMay0118:03:03IST2026
	  
	  String noColonSpaceEmail = withOutSpaceEmail.replaceAll("\\:", "");
	  System.out.println(noColonSpaceEmail);

	  // Shrotcut using method and using method chaining 
	  /*
	   return new Date().toString().replaceAll(" " ,"").replaceAll("\\:"  "");
	   */

}

}
