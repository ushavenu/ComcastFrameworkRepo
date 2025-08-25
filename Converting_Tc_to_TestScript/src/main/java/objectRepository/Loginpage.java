package objectRepository;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {

//	WebDriver driver;
	@FindBy(name="user_name")
	private WebElement usernametxtfield;
	
	@FindBy(xpath = "//input[@name='user_password']")
	private WebElement passwordtxtfield;
	
	@FindBy(id = "submitButton")
	private WebElement submitbtn;
	
	public Loginpage(WebDriver driver) {
//		this.driver=driver;
		PageFactory.initElements( driver,this);
	}

	public void logintoapp(String username,String password)
	{
//driver.manage().window().maximize();
		 usernametxtfield.sendKeys(username);
		 passwordtxtfield.sendKeys(password);
		 submitbtn.click();
	}
	
	
	
}
