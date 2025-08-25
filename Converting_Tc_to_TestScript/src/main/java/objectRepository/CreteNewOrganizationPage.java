package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v129.network.model.PrivateNetworkRequestPolicy;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreteNewOrganizationPage {

	@FindBy(name = "accountname")
	private WebElement orgnametxtfield;
	
	@FindBy(xpath = "//select[@name='industry']")
	private WebElement industrydropdwn;
	
	@FindBy(id="phone")
	private WebElement phnotxtfield;
	
	@FindBy(xpath = "(//input[@title='Save [Alt+S]'])[1]")
	private WebElement savebtn;
	
	public CreteNewOrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	

	public WebElement getPhnotxtfield() {
		return phnotxtfield;
	}


	public WebElement getIndustrydropdwn() {
		return industrydropdwn;
	}

	public WebElement getOrgnametxtfield() {
		return orgnametxtfield;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}
	
	
}
