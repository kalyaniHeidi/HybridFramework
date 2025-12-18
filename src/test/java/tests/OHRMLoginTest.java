package tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.OHRMPage;


public class OHRMLoginTest extends BaseTest {
	@Test
	 public void OHRMTest() throws InterruptedException {
		String user = "Admin";
        String pass = "admin123";
        OHRMPage login = new OHRMPage(driver);
        log.info("Entering username");
        login.enterUsername(user);
        log.info("Entering password");
        login.enterPassword(pass);
        log.info("Clicking login button");
        login.clickLogin();
        
      
	test = extent.createTest("orange HRM Login Test");
    log.info("Starting orange HRM Login Test");
	}
	@Test(enabled = false)
    public void Createpim() throws InterruptedException {
    	String name = "kalyani";
        String mname = "M";
        String lname = "kalyani";
       //String  EmplID = "0567";
    OHRMPage login = new OHRMPage(driver);
   
    // Validation
    Assert.assertEquals(driver.getTitle(), "OrangeHRM");
    test.pass("Login successful");
    log.info("Login successful");
    
    log.info("Clicking pim button");
    login.clickpim();
    
    log.info("Click add button");
    login.addButton();
    
    log.info("Entering fname");
    login.enterfirstName(name);
    
    log.info("Entering mname");
    login.entermiddleName(mname);
    
    log.info("Entering lname");
   
    login.enterlastName(lname);
    
//    log.info("Entering emp id");
//    
//    login.enterlastName(EmplID);
    
    Thread.sleep(5000);    
    log.info("clicking save");
    login.saveButton();
    Thread.sleep(5000);
	}
    @Test(priority = 2)
    public void verifyingresult() throws InterruptedException {
    OHRMPage login = new OHRMPage(driver);
    String lname = "kalyani";

    log.info("Clicking pim button");
    login.clickpim();
    
    log.info("Entering Employee name");
    login.EmployeenameInsearch(lname);
    Thread.sleep(5000);
	
    
    log.info("clicking search");
    login.searchButton();
    Thread.sleep(5000);
    
 // Validation
    //Assert.assertTrue(login.verifySearch(lname), "Employee search result not found!");
    
    //log.info("Search results displayed successfully!");
    login.verifySearch();

    } 
}

