package retryAnalyser;

import org.testng.Assert;
import org.testng.annotations.Test;

public class invoicetest {

	@Test(retryAnalyzer =listnerUtitlity.RetryImplimentation.class)
	public void activesim()
	{
		System.out.println("execute create invoice");
		Assert.assertEquals("", "login");//failing tc
		System.out.println("step-2");
		System.out.println("step-3");
	}
}
