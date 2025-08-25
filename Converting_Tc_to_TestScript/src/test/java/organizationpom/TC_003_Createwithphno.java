package organizationpom;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.FileUtility;
import genericUtility.JavaUtility;
import genericUtility.WebDriverUtility;
import objectRepository.CreteNewOrganizationPage;
import objectRepository.Homepage;
import objectRepository.Loginpage;
import objectRepository.Organizationpage;

public class TC_003_Createwithphno  extends BaseClass{
	@Test
	public void createorgwithindustry() throws EncryptedDocumentException, IOException
	{	
		Homepage hp=new Homepage(driver);
		hp.getOrglink().click();
		
		Organizationpage op=new Organizationpage(driver);
		op.getOrgicon().click();
		
	CreteNewOrganizationPage co=new CreteNewOrganizationPage(driver);
String orgname = xl.getexcelvalues("Org", 1, 2)+jb.randomnumber();
	 co.getOrgnametxtfield().sendKeys(orgname);
	
	 
	 wutil.selectDropDown(co.getIndustrydropdwn(), xl.getexcelvalues("Org", 4, 3));

	 co.getPhnotxtfield().sendKeys(xl.getexcelvalues("Org", 7, 3));
	 
		co.getSavebtn().click();

	}
}
