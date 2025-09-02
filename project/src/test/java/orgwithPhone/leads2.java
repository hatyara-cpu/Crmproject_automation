package orgwithPhone;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class leads2 {
	
	public static void main(String[] args) throws InterruptedException, IOException  {
		FileInputStream fis = new FileInputStream("C:\\Users\\Mukes\\OneDrive\\Desktop\\selenium_new\\project\\src\\test\\resources\\Commondata.properties");
		
		Properties po = new Properties();
		po.load(fis);
		
		String BROWSER = po.getProperty("bro");
		String URL = po.getProperty("url");
		String USERNAME = po.getProperty("un");
		String PASSWORD = po.getProperty("pwd");
		
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
		    driver = new ChromeDriver();
		}
		    
		else if(BROWSER.equals("firefox")) {
			driver= new FirefoxDriver();
			
		}
		else if(BROWSER.equals("edge")) {
			driver= new EdgeDriver();
		}
		else {
			driver= new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		
	 WebElement username = driver.findElement(By.name("user_name"));
	 WebElement password = driver.findElement(By.name("user_password"));
	 
	 username.sendKeys(USERNAME);
	 password.sendKeys(PASSWORD);
	 
	 driver.findElement(By.id("submitButton")).click();
	 
	 driver.findElement(By.xpath("//a[@href='index.php?module=Leads&action=index']")).click();
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
		
		WebElement cldd = driver.findElement(By.name("salutationtype"));
		Select sel = new Select(cldd);
		sel.selectByValue("Mr.");
		
		driver.findElement(By.name("firstname")).sendKeys("Chris");
		driver.findElement(By.name("lastname")).sendKeys("Morris");
		driver.findElement(By.name("company")).sendKeys("GenzCricket");
		
		WebElement clidd = driver.findElement(By.name("leadstatus"));
		Select sel1 = new Select(clidd);
		sel1.selectByValue("Contact in Future");
		
		WebElement ra = driver.findElement(By.name("rating"));
		Select sel2 = new Select(ra);
		sel2.selectByValue("Active");
		
		
		driver.findElement(By.id("mobile")).sendKeys("9550359539");
		 driver.findElement(By.xpath("//input[@class='crmButton small save']")).click();
		
		
			
		}
		
	}





