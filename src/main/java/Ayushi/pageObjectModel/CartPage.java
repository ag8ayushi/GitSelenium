package Ayushi.pageObjectModel;


import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Ayushi.AbstractComponent.AbstractComponent;

public class CartPage extends AbstractComponent{
	WebDriver driver;
	
	public CartPage(WebDriver driver)
	{	
		super (driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}

	
	@FindBy(css=".cartSection h3")
	List<WebElement> productTitles;
	@FindBy(css=".totalRow button")
	WebElement checkoutEle;
	
	public boolean VerifyProductDisplay(String productName)
	{
		boolean match=productTitles.stream().anyMatch(c->c.getText().equalsIgnoreCase(productName));
		return match;
	}

public void goToCheckout()
{
	checkoutEle.click();
}

}
