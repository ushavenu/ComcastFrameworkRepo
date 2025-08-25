package DataProvoider;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genericUtility.ExcelUtility;
import genericUtility.WebDriverUtility;

public class ProductPriceTest {

	WebDriver driver;
	@Test(dataProvider = "getdate")
	public  void getProductInformation(String Brandname,String Productname)
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		WebDriverUtility  wutil=new WebDriverUtility ();
		wutil.waitforpagetoload(driver);
		
		driver.get("https://www.amazon.in/");
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(Brandname,Keys.ENTER);
		
		String price = driver.findElement(By.
		//xpath("//span[text()='Apple iPhone 13 (128GB) - Midnight']/../../../..//span[@class='a-price-whole']")).getText();
		//xpath("//span[text()='Apple iPhone 15 (128 GB) - Black']/../../../..//span[@class='a-price-whole']")).getText();
        xpath("//span[text()='"+Productname+"']/../../../..//span[@class='a-price-whole']")).getText();
        System.out.println(price);
        driver.close();
        	
	}
	
	@DataProvider
	public Object[][] getdate() throws EncryptedDocumentException, IOException
	{
		ExcelUtility ex=new ExcelUtility();
		 int rowcount = ex.getRowCount("amznprod");
		 System.out.println(rowcount);
		 
		Object[][] data = new Object[rowcount][2];
		
		for(int i=0;i<rowcount;i++)
		{
			data[i][0]	= ex.getexcelvalues("amznprod", i+1, 0);
			System.out.println(data[i][0]);
			data[i][1]	= ex.getexcelvalues("amznprod", i+1, 1);
			System.out.println(data[i][1]);
		}
		
		return data;
	}
}
