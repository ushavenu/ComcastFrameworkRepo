package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatenewContactPage {

	@FindBy(xpath = "//input[@name='lastname']")
	private WebElement lastnametxtfld;
	
	@FindBy (xpath = "//input[@id='jscal_field_support_start_date']")
	private WebElement startdatetxtfld;
	
	@FindBy(xpath = "//input[@id='jscal_field_support_end_date']")
	private WebElement enddatetxtfld;
	
	@FindBy(xpath = "//input[@name='account_name']/following-sibling::img")
	private WebElement createorgicon;
	
	@FindBy(xpath = "(//input[@title='Save [Alt+S]'])[1]")
	private WebElement savebtn;
	
	
	public WebElement getStartdatetxtfld() {
		return startdatetxtfld;
	}

	public WebElement getEnddatetxtfld() {
		return enddatetxtfld;
	}

	public CreatenewContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getLastnametxtfld() {
		return lastnametxtfld;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getCreateorgicon() {
		return createorgicon;
	}
	
	
	
}
