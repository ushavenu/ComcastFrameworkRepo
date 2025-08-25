package leads;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.Test;

import genericUtility.ExcelUtility;
import genericUtility.FileUtility;
import genericUtility.JavaUtility;

public class TC_08_CreateleadwithIndustryTest {

	@Test
	public void createOrgWithPhoneNum() throws EncryptedDocumentException, IOException
	{
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		
		FileUtility futill=new FileUtility();
		driver.get(futill.geturl());
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(futill.getusername());                                                                                     
		driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys(futill.getpassword());
		driver.findElement(By.id("submitButton")).click();
		
		JavaUtility jb=new JavaUtility();
		ExcelUtility xl=new ExcelUtility();
		String last=xl.getexcelvalues("leads", 1, 0);
		String cmpny=xl.getexcelvalues("leads", 1, 1);
		int no = jb.randomnumber();
		String lastname=last+no;
		String cmpnyname=cmpny+no;
		
		driver.findElement(By.xpath("(//a[text()='Leads'])[1]")).click();
		driver.findElement(By.xpath("//img[@alt='Create Lead...']")).click();
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys(lastname);
		driver.findElement(By.xpath("//input[@name='company']")).sendKeys(cmpnyname);
		
		String leadsource = xl.getexcelvalues("leads", 1, 2);
		String industry = xl.getexcelvalues("leads", 1, 3);
		driver.findElement(By.xpath("//select[@name='leadsource']")).sendKeys(leadsource);
		driver.findElement(By.xpath("//select[@name='industry']")).sendKeys(industry);
		
		driver.findElement(RelativeLocator.with(By.xpath("//input[@title='Save [Alt+S]']")).
				toRightOf(By.xpath("//td[@class='dvtSelectedCell']"))).click();	
		
		String headmsg = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headmsg.contains(lastname))
		{
			System.out.println("lead is created");
		}
		else {
			{
				System.out.println("lead is not created");
			}
		}
		driver.close();
}
}
