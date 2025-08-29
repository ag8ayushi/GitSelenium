package Ayushi.pageObjectModel;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Ayushi.AbstractComponent.AbstractComponent;

public class Landingpage extends AbstractComponent{
	WebDriver driver;
	
	public Landingpage(WebDriver driver)
	{	
		super (driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}

	
	@FindBy(id="userEmail")
	WebElement userEmail;
	@FindBy(id="userPassword")
	WebElement passwordEle;
	@FindBy(id="login")
	WebElement submit;
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	public void loginApplication(String username,String password)
	{
		userEmail.sendKeys(username);
		passwordEle.sendKeys(password);
		submit.click();	
		
	}
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	public String  getErrorMessage() {
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
		
	}
}
