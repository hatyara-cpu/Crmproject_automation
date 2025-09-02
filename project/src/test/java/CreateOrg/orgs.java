package CreateOrg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class orgs {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.get("http://localhost:8888/");
	
	
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("manager");
	
	driver.findElement(By.id("submitButton")).click();
	
	driver.findElement(By.linkText("Organizations")).click();
	driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
	
	String orgName = "qspiders_" + (int)(Math.random()*9999);
	WebElement orgField = driver.findElement(By.name("accountname"));
	orgField.sendKeys(orgName);
	
	driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	
	//driver.findElement(By.name("accountname")).sendKeys("Qspider");
	driver.findElement(By.id("phone")).sendKeys("7982146364");
	
	WebElement dropdown = driver.findElement(By.name("industry"));
	
	Select sel = new Select(dropdown);
	sel.selectByValue("Construction");
	
	
	WebElement profile = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
	
	Actions act = new Actions(driver);
	act.moveToElement(profile).build().perform();
	
	driver.findElement(By.linkText("Sign Out")).click();
			
	Thread.sleep(3000);
	driver.quit();
}
}


