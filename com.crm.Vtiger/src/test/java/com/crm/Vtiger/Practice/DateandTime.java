package com.crm.Vtiger.Practice;


import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import org.testng.annotations.Test;

public class DateandTime {
	@Test
	public void getdate() {
		Calendar cal=Calendar.getInstance();
		Date date=cal.getTime();
		
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy hh-mm-ss");
		String value =sdf.format(date);
		System.out.println(value);
		
	}

}
