package contactpom;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.FileUtility;
import genericUtility.JavaUtility;
import genericUtility.WebDriverUtility;
import objectRepository.Contactspage;
import objectRepository.CreateOrgSearchPage;
import objectRepository.CreatenewContactPage;
import objectRepository.Homepage;
import objectRepository.Loginpage;

public class TC_006_Createcontactwithorg extends BaseClass {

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
	
		 ccp.getCreateorgicon().click();
		 
		 
		 wutil.switchtoWindow(driver, "module=Accounts");
		 
		 CreateOrgSearchPage csp=new CreateOrgSearchPage(driver);
		 csp.getSearchtxtfld().sendKeys("flipkart");
		 csp.getSearchbtn().click();
		 
		 wutil.switchtoWindow(driver,"module=Contacts" );
		ccp.getSavebtn().click();
		
	}
}
