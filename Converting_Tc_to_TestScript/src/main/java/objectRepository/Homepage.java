package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {

	@FindBy(linkText ="Organizations" )
	private WebElement orglink;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactlink;
	
	@FindBy(xpath = "//img[@style=\"padding: 0px;padding-left:5px\"]/parent::td[@class=\"small\"]")
	private WebElement usericon;
	
	@FindBy(xpath = "//a[text()='Sign Out' and @href=\"index.php?module=Users&action=Logout\"]")
	private WebElement signoutbtn;
	
	public Homepage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}

	
	public WebElement getUsericon() {
		return usericon;
	}


	public WebElement getSignoutbtn() {
		return signoutbtn;
	}


	public WebElement getContactlink() {
		return contactlink;
	}


	public WebElement getOrglink() {
		return orglink;
	}
	
	
}
