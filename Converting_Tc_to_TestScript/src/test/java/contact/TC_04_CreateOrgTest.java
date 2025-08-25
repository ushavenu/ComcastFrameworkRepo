package contact;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.Test;

import genericUtility.ExcelUtility;
import genericUtility.FileUtility;
import genericUtility.JavaUtility;

public class TC_04_CreateOrgTest {

	@Test
	public void CreateContact() throws IOException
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
		
		driver.findElement(RelativeLocator.with(By.xpath("//input[@title='Save [Alt+S]']")).
				toRightOf(By.xpath("//td[@class='dvtSelectedCell']"))).click();		
		String headertxt = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		
		
		if(headertxt.contains(cntctname))
		{
			System.out.println("contact created");
		}
		else {
			{
				System.out.println("contact  not created");
			}
		}
		
		driver.close();
	}
}
