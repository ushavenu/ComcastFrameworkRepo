package contactpom;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.FileUtility;
import genericUtility.JavaUtility;
import genericUtility.WebDriverUtility;
import objectRepository.Contactinformation;
import objectRepository.Contactspage;
import objectRepository.CreatenewContactPage;
import objectRepository.Homepage;
import objectRepository.Loginpage;

public class TC_004_Createcontact extends BaseClass {
	@Test
	public void createorg() throws IOException
	{ 
		Homepage hp=new Homepage(driver);
		hp.getContactlink().click();
		
		Contactspage cp=new Contactspage(driver);
		cp.getOrgicon().click();
		
		 CreatenewContactPage ccp=new  CreatenewContactPage(driver);
		 String	contact=xl.getexcelvalues("contacts", 1,2 )+jb.randomnumber();
		 ccp.getLastnametxtfld().sendKeys(contact);
	
		ccp.getSavebtn().click();
		Contactinformation ci=new Contactinformation(driver);
		String headerinfo = ci.getHeadertxt().getText();
		boolean status = headerinfo.contains(contact);
		Assert.assertEquals(status, true);
		System.out.println("test case executed");
		
	}
}
