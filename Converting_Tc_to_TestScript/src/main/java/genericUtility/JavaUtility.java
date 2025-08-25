 package genericUtility;


import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

import org.testng.annotations.Test;

public class JavaUtility {
	
	Date dateobj;
	SimpleDateFormat sdf;
	
@Test
public int randomnumber()
{
	Random ran=new Random();
	int randomint = ran.nextInt(1000);
	return randomint;
}

public String getSystemDateYYYYMMDD()//get the current system date
{ 
	 dateobj = new Date();//util pkg
	 sdf = new SimpleDateFormat("yyyy-MM-dd");
	String date = sdf.format(dateobj);
	return date;
}

public String getRequiredDateYYYYMMDD()//customizes
{
	
	Calendar cal = sdf.getCalendar();
	cal.add(Calendar.DAY_OF_MONTH,30);
	String reqdate = sdf.format(cal.getTime());
	return reqdate;
}
}
