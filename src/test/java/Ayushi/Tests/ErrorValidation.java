package Ayushi.Tests;

import org.testng.annotations.Test;

import org.testng.Assert;
import static org.testng.Assert.assertEquals;

import java.io.IOException;



import Ayushi.TestComponents.BaseTest;
import Ayushi.TestComponents.Retry;

public class ErrorValidation extends BaseTest{
	//WebDriver driver;

	@Test(groups={"ErrorHandling"},retryAnalyzer=Retry.class)
	
	public void LoginErrorValidation() throws IOException, InterruptedException
	{

		
	
		landingPage.loginApplication("ayushiagrawal@gmail.com","Ayushi@12");
		
		Assert.assertEquals("Incorrect email or password.",landingPage.getErrorMessage());
		
				
	}
}