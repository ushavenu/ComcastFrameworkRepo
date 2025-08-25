package contactpom;

import java.io.IOException;
import java.security.cert.CertPathParameters;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.FileUtility;
import genericUtility.JavaUtility;
import genericUtility.WebDriverUtility;
import objectRepository.Contactspage;
import objectRepository.CreatenewContactPage;
import objectRepository.Homepage;
import objectRepository.Loginpage;

public class TC_005_CreateContactWithDate extends BaseClass{
	@Test
	public void Createdate() throws EncryptedDocumentException, IOException
	{
	
	Homepage hp=new Homepage(driver);
	hp.getContactlink().click();
	
	Contactspage cp=new Contactspage(driver);
	cp.getOrgicon().click();
	
	 CreatenewContactPage ccp=new  CreatenewContactPage(driver);
	 String	contact=xl.getexcelvalues("contacts", 1,2 )+jb.randomnumber();
	 ccp.getLastnametxtfld().sendKeys(contact);

	 ccp.getStartdatetxtfld().clear();
	 ccp.getEnddatetxtfld().clear();
	 
	 ccp.getStartdatetxtfld().sendKeys(jb.getSystemDateYYYYMMDD());
	 System.out.println(jb.getRequiredDateYYYYMMDD());
	 ccp.getEnddatetxtfld().sendKeys(jb.getRequiredDateYYYYMMDD());
	
	
	// ccp.getSavebtn().click();
	
	
	
	}
}
