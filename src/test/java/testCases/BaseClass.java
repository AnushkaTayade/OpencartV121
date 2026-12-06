package testCases;

import java.io.FileReader;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;
import java.util.logging.LogManager;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

public WebDriver driver;
public Logger logger;
public Properties p;
	
	@BeforeClass(groups= {"Sanity","Regression","Master"})
	@Parameters({"os","browser"})
	public void setup(String os, String br)
	{
		
		//loading properties file
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		
		
		logger=LogManager.getLogger(this.getClass());
		
		//grid set up
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			DesiredCapabilities cp =new DesiredCapabilities();
			
			
			//os
			if(os.equalsIgnoreCase("windows"))
			{
				cp.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("mac"))
			{
				cp.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("No matching os");
				return;
			}
			
			//browser
			
			switch(br.toLowerCase())
			{
			case "chrome":cp.setBrowserName("chrome"); break;
			case "firefox":cp.setBrowserName("firefox"); break;
			default:System.out.println("No matching brower"); return;
			}
			
			driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),cp);
		}
		
		
		// for local
		if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		{

			switch(br.toLowerCase())
			{
			case "chrome":driver=new ChromeDriver(); break;
			case "edge":driver= new EdgeDriver(); break;
			case "firefox":driver= new FirefoxDriver(); break;
			default: System.out.println("Invalid browser name");return;
			
			}
		}
		
		
		
		
		
		driver=new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appURL")); //reading url from properties file
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups= {"Sanity","Regression","Master"})
	public void teardown()
	{
		driver.quit();
		
	}
	
	public String randomString()
	{
		String generatedstring=RandomStringUtils.insecure().nextAlphabetic(5);
		return generatedstring;
	}
	
	public String randomNumber()
	{
		String generatedNumber=RandomStringUtils.insecure().nextNumeric(10);
		return generatedNumber;
	}
	
	public String randomAlphaNumeric()
	{
		String generatedstring= RandomStringUtils.insecure().nextAlphabetic(3);
		String generatedNumber=RandomStringUtils.insecure().nextNumeric(3);
		return (generatedstring+generatedNumber);
	}
}
