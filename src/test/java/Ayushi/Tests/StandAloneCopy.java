package Ayushi.Tests;



import java.time.Duration;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

public class StandAloneCopy {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String productName = "ZARA COAT 3";
		String country = "India";
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.manage().window().maximize();
		driver.findElement(By.id("userEmail")).sendKeys("ayushiagrawal@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Ayushi@123");
		driver.findElement(By.id("login")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10000));
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".fa-sign-out")));
		Thread.sleep(2000);
		List<WebElement> products=driver.findElements(By.cssSelector(".card"));
		WebElement prod =	products.stream().filter(p->p.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);		
		prod.findElement(By.xpath("//div/button[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		List<WebElement> cart = driver.findElements(By.cssSelector(".cartSection h3"));
		boolean match = cart.stream().anyMatch(c->c.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		driver.findElement(By.cssSelector(".totalRow button")).click();
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector(".form-group")), "in").build().perform();
		Thread.sleep(2000);
		List<WebElement> dropdown = driver.findElements(By.cssSelector(".ta-item"));
	//	dropdown.stream().filter(c->c.getText().equalsIgnoreCase(country)).forEach(c->c.click());
	for(WebElement i: dropdown)
	  {
		if(i.getText().equalsIgnoreCase(country))
		{	
			System.out.println(i.getText());
			a.click(i).build().perform();
			break;
		}
	}
		driver.findElement(By.cssSelector(".action__submit")).click();
		String message = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));
		driver.close();
}
}