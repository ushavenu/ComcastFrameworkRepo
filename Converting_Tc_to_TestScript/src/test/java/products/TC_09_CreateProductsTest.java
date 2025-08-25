package products;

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

public class TC_09_CreateProductsTest {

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
		
driver.findElement(RelativeLocator.with(By.xpath("//a[text()='Products']")).
		toRightOf(By.xpath("//a[text()='Opportunities']"))).click();

driver.findElement(By.xpath("//img[@alt='Create Product...']")).click();

JavaUtility jb=new JavaUtility();
ExcelUtility xl=new ExcelUtility();
String prod=xl.getexcelvalues("product", 1, 0);
int no = jb.randomnumber();
String productname=prod+no;


driver.findElement(By.xpath("//input[@name='productname']")).sendKeys(productname);

driver.findElement(RelativeLocator.with(By.xpath("//input[@title='Save [Alt+S]']")).
		toRightOf(By.xpath("//td[@class='dvtSelectedCell']"))).click();

String headertxt = driver.findElement(By.xpath("//span[@class='lvtHeaderText']")).getText();
if(headertxt.contains(productname))
{
	System.out.println("product created");
}
else {
	System.out.println("product not created");
}
driver.close();
	}
	
}
