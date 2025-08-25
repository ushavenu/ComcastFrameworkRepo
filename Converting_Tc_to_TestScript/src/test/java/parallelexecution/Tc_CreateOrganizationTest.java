package parallelexecution;

import java.io.IOException;

import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepository.CreteNewOrganizationPage;
import objectRepository.Homepage;
import objectRepository.Organizationpage;

public class Tc_CreateOrganizationTest  extends BaseClass{
	@Test
	public void createorg() throws IOException 	
	{
		Homepage hp=new Homepage(driver);
		hp.getOrglink().click();
		
		Organizationpage op=new Organizationpage(driver);
		op.getOrgicon().click();
		
	CreteNewOrganizationPage co=new CreteNewOrganizationPage(driver);
	 
	 String orgname = xl.getexcelvalues("Org", 1, 2)+jb.randomnumber();
	 co.getOrgnametxtfield().sendKeys(orgname);
	 
		co.getSavebtn().click();

	}
}
