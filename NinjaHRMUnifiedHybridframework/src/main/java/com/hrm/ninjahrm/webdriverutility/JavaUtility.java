package com.hrm.ninjahrm.webdriverutility;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public int getRandomNumber(int randomNum) {
		Random r = new Random();
		randomNum = r.nextInt(1000);
		return randomNum;

	}

	public String getDateYYYYMMDD() {
	    Date date = new Date();
	    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	    String sysDate = sdf.format(date);
	    return sysDate;
	}

	public String getRequiredDate() {
		Date date=new Date();
	    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	    Calendar calendar = Calendar.getInstance();
	    calendar.add(Calendar.DAY_OF_MONTH, 30);
	    String reqDate = sdf.format(calendar.getTime());
	    return reqDate;
	}
	
	public String getRequiredYear() {
		LocalDate currentDate = LocalDate.now();
		LocalDate requiredDate = currentDate.plusYears(1);
		return requiredDate.toString();
	}

}
