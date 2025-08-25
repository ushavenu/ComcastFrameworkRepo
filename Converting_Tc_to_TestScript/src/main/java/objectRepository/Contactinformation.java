package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contactinformation {

	@FindBy(xpath = "//span[@class='dvHeaderText']")
	private WebElement headertxt;
	
	public Contactinformation(WebDriver driver) {
		PageFactory.initElements(driver, headertxt);
	}

	public WebElement getHeadertxt() {
		return headertxt;
	}
	
	
}
