package Assertions;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepository.CreteNewOrganizationPage;
import objectRepository.Homepage;
import objectRepository.OrganizationInformation;
import objectRepository.Organizationpage;

public class CreateOrganizationTest extends BaseClass {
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
		
		OrganizationInformation  oi=new OrganizationInformation (driver);
		String headerinfo = oi.getHeaderdata().getText();
		//String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		boolean status = headerinfo.contains(orgname);
		Assert.assertEquals(status, true);
//		if(headerinfo.contains(orgname))
//			System.out.println("organization created");
//		else {
//			System.out.println("organication not created");
//		}
//		

	}
}
