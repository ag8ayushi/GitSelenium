package Ayushi.pageObjectModel;


import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Ayushi.AbstractComponent.AbstractComponent;

public class CheckoutPage extends AbstractComponent{
	WebDriver driver;
	
	public CheckoutPage(WebDriver driver)
	{	
		super (driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}

	
	@FindBy(css=".form-group")
	WebElement countryEle;
	@FindBy(css=".ta-item")
	List<WebElement>dropdown;
	@FindBy(css=".action__submit")
	WebElement submit;
	
	public void selectCountry(String countryInit,String country) throws InterruptedException
	{
		Actions a = new Actions(driver);
		a.sendKeys(countryEle, countryInit).build().perform();
		Thread.sleep(2000);
		
	
		for(WebElement i: dropdown)
	  {
		if(i.getText().equalsIgnoreCase(country))
		{	
			System.out.println(i.getText());
			a.click(i).build().perform();
			break;
		}
	}
		
	}

	public void clickSubmit()
	{
		submit.click();
		
	}


}
