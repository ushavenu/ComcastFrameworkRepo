package extentReports;

import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Report;

import genericUtility.BaseClass;
import genericUtility.ListnerUtility;
import objectRepository.CreteNewOrganizationPage;
import objectRepository.Homepage;
import objectRepository.OrganizationInformation;
import objectRepository.Organizationpage;


public class CreateorgTest extends BaseClass {
	@Test
	public void createorg() throws IOException 	
	{
		Reporter.log("Test started");
		ListnerUtility.test.log(Status.INFO, "read data");
	
		Homepage hp=new Homepage(driver);
		hp.getOrglink().click();
		
		ListnerUtility.test.log(Status.INFO, "navigate to create org");
		Organizationpage op=new Organizationpage(driver);
		op.getOrgicon().click();
		
	CreteNewOrganizationPage co=new CreteNewOrganizationPage(driver);
	 
	ListnerUtility.test.log(Status.PASS, "create new org");
	 String orgname = xl.getexcelvalues("Org", 1, 2)+jb.randomnumber();
	 co.getOrgnametxtfield().sendKeys(orgname);
	 
		co.getSavebtn().click();
		
		ListnerUtility.test.log(Status.PASS, "new org is created");
		OrganizationInformation  oi=new OrganizationInformation (driver);
		String headerinfo = oi.getHeaderdata().getText();
		
		boolean status = headerinfo.contains(orgname);
		Assert.assertEquals(status, true);
	}
}
