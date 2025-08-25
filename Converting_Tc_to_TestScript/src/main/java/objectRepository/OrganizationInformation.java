package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInformation {
@FindBy(xpath = "//span[@class='dvHeaderText']")
private WebElement headerdata;

public OrganizationInformation(WebDriver driver ) {
	PageFactory.initElements( driver,this);
}

public WebElement getHeaderdata() {
	return headerdata;
}

}
