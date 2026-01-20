package com.crm.javaUtility;

import java.time.LocalDateTime;
import java.util.Random;

public class GenerateDynamicData {

	public static String nameWithDateAndTime(String name) {
		
		String date = LocalDateTime.now().toString().replace(':', '-');
		return name+date;
	} 
	
	public static String dynamicName(String name) {
		Random r = new Random();
		int num = r.nextInt(10000);
		return name+num;
	}
	
	public static int empid(String empid) {
		
		Random random = new Random();
		int id = random.nextInt(10000);
		return id;
	}
}
