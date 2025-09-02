package CreateOrg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Orgnisation {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("http://localhost:8888/");

		WebElement username = driver.findElement(By.name("user_name"));
		WebElement password = driver.findElement(By.name("user_password"));
		username.sendKeys("admin");
		password.sendKeys("manager");

		driver.findElement(By.id("submitButton")).click();
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		
		String orgName = "qspiders_" + (int)(Math.random()*9999);
		WebElement orgField = driver.findElement(By.name("accountname"));
		orgField.sendKeys(orgName);
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
		
		driver.findElement(By.xpath("//input[@name=\'accountname\']")).sendKeys("qspider");
		driver.findElement(By.cssSelector("input[name='phone']")).sendKeys("45654545235");
		
		WebElement dropdawn = driver.findElement(By.name("industry"));
		Select sel = new Select(dropdawn);
		sel.selectByValue("Technology");
		
driver.findElement(By.xpath("//input[@accesskey='S']")).click();
		
		 

		WebElement ad = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		Actions act = new Actions(driver);
		act.moveToElement(ad).build().perform();

		driver.findElement(By.linkText("Sign Out")).click();

	}

}
