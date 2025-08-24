package baselibrary;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import propertiesutility.PropertiesData;

public class BaseLibrary implements PropertiesData
{

	public static WebDriver driver=null;
	
	public void launchurl(String browserName)
	{
		
		
		if(browserName.equals("chrome"))
		{
			
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
			driver = new ChromeDriver(options);
		}
		else if(browserName.equals("edge"))
		{
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		else if(browserName.equals("firefox"))
		{
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}
		else
		{
			System.out.println("issue in launch browser"+browserName);
		}
		driver.get("https://www.automationexercise.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}

	@Override
	public String readDatafromProertiesfile(String key) 
	{
		String path="D:\\My_Course_Testing_Baba\\Jquery_repo\\NewAutomationProject\\Testdata\\config.properties";
		String value="";
		try 
		{
			FileInputStream file = new FileInputStream(path);
			Properties prop = new Properties();
			prop.load(file);
			value= prop.getProperty(key);
		 
			
		} catch (Exception e) 
		{
			System.out.println("issue is read data"+e);
		}
		return value;
		}
	
}
