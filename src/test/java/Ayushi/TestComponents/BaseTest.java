package Ayushi.TestComponents;

import org.testng.annotations.AfterMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Ayushi.pageObjectModel.Landingpage;

public class BaseTest {
	public WebDriver driver;
	public Landingpage landingPage;
	public WebDriver initializeDriver() throws IOException {
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src/main/java/Ayushi/resources/GlobalData.properties");
		prop.load(fis);
		String browserName=   System.getProperty("browser")!=null ? System.getProperty("browser"):prop.getProperty("browser");
		//String browserName = prop.getProperty("browser");

		if (browserName.equalsIgnoreCase("chrome")) {

			driver = new ChromeDriver();
		}
		else if (browserName.equalsIgnoreCase("firefox")) {

			driver = new FirefoxDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		return driver;
	}
	public List<HashMap<String,String>> getJsonDataToMap(String FilePath) throws IOException
	{
		String jsonContent = FileUtils.readFileToString(new File(FilePath),StandardCharsets.UTF_8);
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String,String>> data = mapper.readValue(jsonContent,new TypeReference<List<HashMap<String, String>>>(){});
		return data;
		
	}
	
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException
	{
		TakesScreenshot ts= (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		String target= System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
		File file = new File(target);
		FileUtils.copyFile(source, file);
		return target;
	}	
	
	@BeforeMethod(alwaysRun=true)
	public Landingpage LaunchApplication() throws IOException
	{
		driver= initializeDriver();
		landingPage = new Landingpage(driver);
		landingPage.goTo();
		return landingPage;
	}
	@AfterMethod(alwaysRun=true)

	public void tearDown()
	{
		driver.close();
	}
}

