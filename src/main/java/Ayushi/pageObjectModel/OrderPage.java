package Ayushi.pageObjectModel;


import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Ayushi.AbstractComponent.AbstractComponent;

public class OrderPage extends AbstractComponent{
	WebDriver driver;
	
	public OrderPage(WebDriver driver)
	{	
		super (driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}

	@FindBy(css="tr td:nth-child(3)")
	private List<WebElement> productTitles;
	
	public boolean VerifyOrderDisplay(String productName)
	{
		boolean match=productTitles.stream().anyMatch(c->c.getText().equalsIgnoreCase(productName));
		return match;
	}

}
