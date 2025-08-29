package Ayushi.Tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;

import org.testng.Assert;


import Ayushi.TestComponents.BaseTest;
import Ayushi.pageObjectModel.CartPage;
import Ayushi.pageObjectModel.CheckoutPage;
import Ayushi.pageObjectModel.ConfirmationPage;

import Ayushi.pageObjectModel.OrderPage;
import Ayushi.pageObjectModel.ProductCatalogue;

public class StandAlone extends BaseTest{
	//WebDriver driver;
	String productName1 = "ZARA COAT 3";
	@Test(dataProvider="getData",groups={"Purchase"})
	
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException
	{
		//driver= initializeDriver();
		// TODO Auto-generated method stub
		
		String country = "India";
		String countryInit = "in";
	
		
	
		landingPage.loginApplication(input.get("email"), input.get("password"));
		Thread.sleep(1000);
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		List<WebElement> products = productCatalogue.getProductsList();
		productCatalogue.addProductToCart(input.get("productName"));

		Thread.sleep(2000);
		productCatalogue.goToCartPage();
		CartPage cartPage = new CartPage(driver);
		Boolean match = cartPage.VerifyProductDisplay(input.get("productName"));
		Thread.sleep(2000);
		Assert.assertTrue(match);
		cartPage.goToCheckout();
		CheckoutPage checkoutPage = new CheckoutPage(driver);
		checkoutPage.selectCountry(countryInit, country);
		checkoutPage.clickSubmit();
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);

		String message = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));
		
	}
	
	@Test(dependsOnMethods="submitOrder")
	public void OrderHistoryTest()
	{
		landingPage.loginApplication("ayushiagrawal@gmail.com", "Ayushi@123");
		OrderPage orderPage = new OrderPage(driver);
		orderPage.goToOrderPage();
		Assert.assertTrue(orderPage.VerifyOrderDisplay(productName1));
	}

	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		//HashMap<String,String> map = new HashMap<String,String>();
		//map.put("email","ayushiagrawal@gmail.com");
		//map.put("password", "Ayushi@123");
		//map.put("productName", "ZARA COAT 3");
		//HashMap<String,String> map1 = new HashMap<String,String>();
		//	map1.put("email","apurva12@gmail.com");
		//map1.put("password", "Apurva@123");
	//	map1.put("productName", "ADIDAS ORIGINAL");
		//return new Object[][] {{map},{map1}};
		List<HashMap<String,String>> data= getJsonDataToMap(System.getProperty("user.dir")+"//src/test/java/Ayushi/data/purchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
}