package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


public class OHRMPage {
	
	WebDriver driver;
    public OHRMPage(WebDriver driver){
        this.driver = driver;
    }
    
    By username = By.name("username");
    By password = By.name("password");
    By loginBtn = By.xpath("//button[@type='submit']");
    By pim = By.xpath("//span[text()='PIM']");
    By addButton = By.xpath("//button[@type='button' and contains(@class, 'oxd-button oxd-button')]");
    By firstName = By.xpath("//input[@placeholder='First Name']");
    By middleName = By.xpath("//input[@placeholder='Middle Name']");
    By lastName =  By.xpath("//input[@placeholder='Last Name']");
    //By empid =  By.xpath("//input[@class='oxd-input oxd-input--active'][1]");
    By save = By.xpath("//button[@type='submit']");
    By Empname = By.xpath("//input[@placeholder='Type for hints...']");
    By searchbtn = By.xpath("//button[@type='submit']");
    By searchResultName = By.xpath("//div[text()='kalyani']"); 
   // By searchResultName = By.xpath("//div[@class='oxd-table-cell oxd-padding-cell'][2]");
   // By searchResultName = By.xpath("//div[@class='oxd-table-cell oxd-padding-cell'][2]");
    
    
    public void enterUsername(String user){
        driver.findElement(username).sendKeys(user);
    }
    public void enterPassword(String pass){
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin(){
        driver.findElement(loginBtn).click();
    }
    public void clickpim(){
        driver.findElement(pim).click();
    }
    public void addButton(){
        driver.findElement(addButton).click();
    }
    public void enterfirstName(String name ){
        driver.findElement(firstName).sendKeys(name); 
    }
    public void entermiddleName(String mname){ 
        driver.findElement(middleName).sendKeys(mname);
    }
    public void enterlastName(String lname){ 
    	
        driver.findElement(lastName).sendKeys(lname);
    }
// public void empID(String EmplID){ 
//    	
//        driver.findElement(empid).clear();
//        driver.findElement(empid).sendKeys(EmplID);
//        
//    }
    public void saveButton(){
        
    	driver.findElement(save).click();
    }
   public void EmployeenameInsearch(String lname){
        
    	driver.findElement(Empname).sendKeys(lname);
    }
    public void searchButton(){
    
	driver.findElement(searchbtn).click();
    }
    public void verifySearch() {
        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(searchResultName));
        WebElement result = driver.findElement(searchResultName);    
        if(result.isDisplayed()) {
            System.out.println("Search results are displayed");
        } else {
            System.out.println("No search results found");
        }
    }
   

}
