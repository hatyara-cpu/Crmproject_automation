package CreateOrg;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class test_excal {
	public static void main(String[] args) throws IOException {
		
		FileInputStream fis = new FileInputStream("C:\\Users\\Mukes\\OneDrive\\Desktop\\selenium_new\\project\\src\\test\\resources\\Commondata.properties");
		Properties po = new Properties();
		po.load(fis);
		
		String BROWSER = po.getProperty("dro");
		String URL = po.getProperty("url");
		String USERNAME = po.getProperty("un");
		String PASSWORD = po.getProperty("pwd");
		
		FileInputStream fis2 = new FileInputStream("C:\\Users\\Mukes\\OneDrive\\Desktop\\selenium_new\\project\\src\\test\\resources\\test_data.xlsx");
		
		Workbook we = WorkbookFactory.create(fis2);
		
		Sheet sh = we.getSheet("Testdata");
		
		String orgName = sh.getRow(7).getCell(0).getStringCellValue() +(int) (Math.random()*9999);
		
		System.out.println(orgName);
		
		WebDriver driver = null;
		
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
			
		}
		else if (BROWSER.equals("firefox")) {
			
			driver = new FirefoxDriver();
			
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
			}
		else {
			driver = new EdgeDriver();
			}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get(URL);
		
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		
		driver.findElement(By.id("submitButton")).click();
		
		
		
	}

}
