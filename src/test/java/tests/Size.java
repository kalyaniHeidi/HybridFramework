package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Size {
WebDriver driver;
	
	@BeforeClass
	public void setup() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
	}
	@Test
	public void counts() throws InterruptedException   {
		// Login
    	driver.findElement(By.name("username")).sendKeys("Admin");
    	driver.findElement(By.name("password")).sendKeys("admin123");
    	driver.findElement(By.xpath("//button[@type='submit']")).click();
    	Thread.sleep(5000);
    	
    	List<WebElement> Heading = driver.findElements( By.cssSelector(".oxd-text.oxd-text--span.oxd-main-menu-item--name"));
    	Assert.assertEquals(Heading.size(), 12,"Menu item does NOT match!");
    	System.out.println(Heading.size());

		
	}
	@AfterClass
	public void teardown() {
		driver.quit();	
	
}
	
	
}
