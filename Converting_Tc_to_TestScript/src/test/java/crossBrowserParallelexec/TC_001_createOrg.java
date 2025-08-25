package crossBrowserParallelexec;

import java.io.IOException;
import java.util.Random;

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

public class TC_001_createOrg extends BaseClass {
@Test
public void createorg() throws IOException 	
{
	Homepage hp=new Homepage(driver);
	hp.getOrglink().click();
	
	Organizationpage op=new Organizationpage(driver);
	op.getOrgicon().click();
	
CreteNewOrganizationPage co=new CreteNewOrganizationPage(driver);
 
 String orgname = xl.getexcelvalues("Org", 1, 2)+jb.randomnumber();
 co.getOrgnametxtfield().sendKeys(orgname);;
 
	co.getSavebtn().click();

}
}