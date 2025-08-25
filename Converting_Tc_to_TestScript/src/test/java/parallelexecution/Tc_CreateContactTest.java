package parallelexecution;

import java.io.IOException;

import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepository.Contactspage;
import objectRepository.CreatenewContactPage;
import objectRepository.Homepage;

public class Tc_CreateContactTest extends BaseClass {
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
		
		System.out.println("test case executed");
		
	}
}
