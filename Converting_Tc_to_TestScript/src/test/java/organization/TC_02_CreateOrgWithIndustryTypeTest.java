package organization;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import genericUtility.ExcelUtility;
import genericUtility.FileUtility;
import genericUtility.JavaUtility;
import genericUtility.WebDriverUtility;

public class TC_02_CreateOrgWithIndustryTypeTest {

	@Test
	public void createWithIndustryandType() throws EncryptedDocumentException, IOException
	{
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		
		FileUtility futill=new FileUtility();
		driver.get(futill.geturl());
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(futill.getusername());                                                                                     
		driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys(futill.getpassword());
		driver.findElement(By.id("submitButton")).click();
		
		//driver.findElement(By.xpath("//td[@class='UntabSelected']//a[text()='Organizations']")).click();
		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		
		JavaUtility jb=new JavaUtility();
		
		ExcelUtility xl=new ExcelUtility();
		String name=xl.getexcelvalues("Org", 1, 2);
		int no = jb.randomnumber();
		String orgname=name+no;
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgname);
		
		WebElement industry = driver.findElement(By.xpath("//select[@name='industry']"));
		WebElement type = driver.findElement(By.xpath("//select[@name='accounttype']"));
		WebDriverUtility wutill=new WebDriverUtility();
		
		wutill.selectDropDown(industry, xl.getexcelvalues("Org", 4, 3));
		wutill.selectDropDown(type, xl.getexcelvalues("Org", 4, 4));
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
