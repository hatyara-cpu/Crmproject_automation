package CreateOrg;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class with_properties_Org {
	public static void main(String[] args) throws IOException {
		
		FileInputStream fis = new FileInputStream("C:\\Users\\Mukes\\OneDrive\\Desktop\\selenium_new\\project\\src\\test\\resources\\Commondata.properties");
		
		Properties pob = new Properties();
		pob.load(fis);
		
	String BROWSER = pob.getProperty("bro");
	String URL = pob.getProperty("url");
	String USERNAME = pob.getProperty("un");
	String PASSWORD = pob.getProperty("pwd");
	
	WebDriver driver= null;
	
	if (BROWSER.equals("chrome")) 
	{
		driver = new ChromeDriver();
	}
	else if (BROWSER.equals("firefox"))
	
	{
		driver = new FirefoxDriver();
	
	}
	else if (BROWSER.equals("edge")) 
	{
		driver = new EdgeDriver();
		
	}
	else
	{
		driver = new ChromeDriver();
	}
	
	
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.get(URL);
	
	driver.findElement(By.name("user_name")).sendKeys(USERNAME);
	driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
	driver.findElement(By.id("submitButton")).click();
	
	driver.findElement(By.linkText("Organizations")).click();
	
	driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
	
	

	
	
	
	}

}
