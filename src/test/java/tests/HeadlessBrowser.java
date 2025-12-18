package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessBrowser {
	
	 public static void main(String[] args) {
	  // Automatically setup Chrome driver
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--headless=new");      // modern headless mode
	options.addArguments("--window-size=1920,1080");

	WebDriver driver = new ChromeDriver(options);
	driver.get("https://www.google.com");
	 System.out.println("page load successfully");
}
}