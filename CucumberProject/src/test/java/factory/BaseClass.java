package factory;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.RandomUtils;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.cucumber.core.logging.Logger;

public class BaseClass {
	
	static WebDriver driver;
	static Properties p;
	static Logger logger;
	
	//below method used for lauching browser all related stuff
	public static WebDriver initializeBrowser() throws IOException
	{
		p=getProperties();
		String executionEnv = p.getProperty("execution_env");
		String browser = p.getProperty("browser", "chrome").toLowerCase();
		String os = p.getProperty("os", "windows").toLowerCase();
		
		if(executionEnv.equalsIgnoreCase("remote")) {
			
			DesiredCapabilities capabilities = new DesiredCapabilities();
			
			//os
			switch(os) {
			case "windows": 
				capabilities.setPlatform(Platform.WINDOWS);
				break;
				
			case "mac":
				capabilities.setPlatform(Platform.MAC);
				break;
				
			case "linux":
				capabilities.setPlatform(Platform.LINUX);
				break;
				
			default:
				System.out.println("no matching os");
				//return null;
			}
			//browser
			switch(browser) {
			case "chrome":
				capabilities.setBrowserName("chrome");
				break;
				
			case "edge":
				capabilities.setBrowserName("MicrosoftEdge");
				break;
				
			default:
				System.out.println("no matching browser");
				//return null;
			}
			
			//remote webdriver grid launch
			driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);	
		}
		
		//Run in local
		else if(executionEnv.equalsIgnoreCase("local"))
		{
			switch(browser.toLowerCase())
			{
			case "chrome":
				driver=new ChromeDriver();
				break;
			case "edge":
				driver=new EdgeDriver();
				break;
			default: 
				System.out.println("no mathing browser");
				driver=null;
			}	
		}
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
		
		return driver;
	}
	
	public static WebDriver getDriver() {
		return driver;
	}

	public	 static Properties getProperties() throws IOException {
		
		FileReader file=new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties");
		p=new Properties();
		p.load(file);
		return p;
	}
	
	/*public static Logger getLogger() {
		
		logger=(Logger) LogManager.getLogger(); //log4j
		//logger=LogManager.getLogger(this.getClass()); //log4j
		
		return logger;	
	}*/
	
	public static org.apache.logging.log4j.Logger getLogger(Class<?> clazz) {
	    return LogManager.getLogger(clazz);
	}
	
	public static String randomeString() {
		
		String generatedString=RandomStringUtils.randomAlphabetic(5);
		return generatedString;	
	}
	
	public static String randomeNumber() {
		String generatednuber=RandomStringUtils.randomNumeric(10);
		return generatednuber;	
	} 
	
	public static String randomAlphaNumeric() {
		
		String str=RandomStringUtils.randomAlphabetic(10);
		String num=RandomStringUtils.randomNumeric(10);
		return str+num;
	}
	

}
