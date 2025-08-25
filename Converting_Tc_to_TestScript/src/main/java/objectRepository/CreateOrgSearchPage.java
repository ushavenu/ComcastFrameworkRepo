package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOrgSearchPage {

	@FindBy(xpath = "//input[@name='search_text']")
	private WebElement searchtxtfld;
	
	@FindBy(xpath = "//input[@name='search']")
	private WebElement searchbtn;
	
	@FindBy(xpath = "//a[contains(text(),'flipkart')]")
	private WebElement elementinlist;
	
	
	public CreateOrgSearchPage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}


	public WebElement getSearchtxtfld() {
		return searchtxtfld;
	}


	public WebElement getSearchbtn() {
		return searchbtn;
	}


	public WebElement getElementinlist() {
		return elementinlist;
	}
	
	
}
