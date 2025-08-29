package Ayushi.stepDefinations;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Ayushi.TestComponents.BaseTest;
import Ayushi.pageObjectModel.CartPage;
import Ayushi.pageObjectModel.CheckoutPage;
import Ayushi.pageObjectModel.ConfirmationPage;
import Ayushi.pageObjectModel.Landingpage;
import Ayushi.pageObjectModel.ProductCatalogue;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefinitionImpl extends BaseTest{
	public Landingpage landingPage;
	public ProductCatalogue productCatalogue;
	String country = "India";
	String countryInit = "in";
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		landingPage=LaunchApplication();
	}
	
	@Given("^Logged in with (.+) and (.+)$")
	public void logged_in_with_username_and_password(String username,String password)
	{
		landingPage.loginApplication(username,password);
	}
	@When("^I add the (.+) to cart$")
	public void i_add_the_product_to_cart (String productName)
	
	{
		productCatalogue = new ProductCatalogue(driver);
		List<WebElement> products = productCatalogue.getProductsList();
		productCatalogue.addProductToCart(productName);

	}
	@When("^Checkout (.+) and submit the order$")
	public void checkout_submit_the_order(String productName) throws InterruptedException
	{	Thread.sleep(2000);
		productCatalogue.goToCartPage();
		CartPage cartPage = new CartPage(driver);
		Boolean match = cartPage.VerifyProductDisplay(productName);
		Thread.sleep(2000);
		Assert.assertTrue(match);
		cartPage.goToCheckout();
		CheckoutPage checkoutPage = new CheckoutPage(driver);
		checkoutPage.selectCountry(countryInit, country);
		checkoutPage.clickSubmit();
	}
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmationPage(String string)
	{	
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);
		String message = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(message.equalsIgnoreCase(string));
		driver.close();
		}
	@Then("{string} message is displayed")
	public void message_displayed(String string1)
	{
		Assert.assertEquals(string1,landingPage.getErrorMessage());
		driver.close();
	}
}
	