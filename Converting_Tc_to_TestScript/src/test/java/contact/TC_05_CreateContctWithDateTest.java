package contact;

import java.io.IOException;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.Test;

import freemarker.template.SimpleDate;
import genericUtility.ExcelUtility;
import genericUtility.FileUtility;
import genericUtility.JavaUtility;

public class TC_05_CreateContctWithDateTest {

	@Test
	public void CreatecontactwithSupportTest() throws IOException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("http://localhost:8888/");
		
		FileUtility futil=new FileUtility();
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(futil.getusername());                                                                                     
		driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys(futil.getpassword());
		driver.findElement(By.id("submitButton")).click();
		
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		
		
JavaUtility jb=new JavaUtility();
		
		ExcelUtility xl=new ExcelUtility();
		String contactname = xl.getexcelvalues("contacts", 1,2 );
		int no = jb.randomnumber();
		String cntctname=contactname+no;
driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys(cntctname);
	
Date dateobj = new Date();
SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
String startdate = sim.format(dateobj);

Calendar cal = sim.getCalendar();
cal.add(Calendar.DAY_OF_MONTH,30);
String enddate = sim.format(cal.getTime());

driver.findElement(By.xpath("//input[@id='jscal_field_support_start_date']")).clear();
driver.findElement(By.xpath("//input[@id='jscal_field_support_start_date']")).sendKeys(startdate);

driver.findElement(By.xpath("//input[@id='jscal_field_support_end_date']")).clear();
driver.findElement(By.xpath("//input[@id='jscal_field_support_end_date']")).sendKeys(enddate);

driver.findElement(RelativeLocator.with(By.xpath("//input[@title='Save [Alt+S]']")).
		toRightOf(By.xpath("//td[@class='dvtSelectedCell']"))).click();	

//verify
String actstartdate = driver.findElement(By.xpath("//span[@id='dtlview_Support Start Date']")).getText();
if(actstartdate.contains(startdate))
{
	System.out.println(startdate+"info verified==PASS");
}
else {
	{
		System.out.println(startdate+"info not  verified==FAIL");
	}
}
String actenddate = driver.findElement(By.xpath("//td[@id='mouseArea_Support End Date']")).getText();
if(actenddate.contains(enddate))
{
	System.out.println(enddate+"info verified==PASS");
}
else {
	System.out.println(enddate+"info not verified==fail");
}
driver.close();
	}
}
