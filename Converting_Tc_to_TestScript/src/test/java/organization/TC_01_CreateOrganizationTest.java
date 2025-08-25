package organization;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import genericUtility.ExcelUtility;
import genericUtility.FileUtility;
import genericUtility.JavaUtility;
import objectRepository.Loginpage;

public class TC_01_CreateOrganizationTest {
@Test
public void CreateOrganization() throws IOException
{
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	
	FileUtility futill=new FileUtility();
	driver.get(futill.geturl());
//	driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(futill.getusername());                                                                                     
//	driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys(futill.getpassword());
//	driver.findElement(By.id("submitButton")).click();
	
	Loginpage  lp=new Loginpage(driver);
	lp.logintoapp(futill.getusername(), futill.getpassword());
     
	
	//driver.findElement(By.xpath("//td[@class='UntabSelected']//a[text()='Organizations']")).click();
	driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
	driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
	
	JavaUtility jb=new JavaUtility();
	
	ExcelUtility xl=new ExcelUtility();
	String orgname=xl.getexcelvalues("Org", 1, 2)+jb.randomnumber();
	
	driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgname);
	driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
	
	String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
	if(headerinfo.contains(orgname))
		System.out.println("organization created");
	else {
		System.out.println("organication not created");
	}
	
	driver.close();
}
}
