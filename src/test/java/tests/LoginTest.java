package tests;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import WebPages.LoggedInPage;
import WebPages.LoginPage;
import base.BaseTest;
import utilities.ConfigReader;


public class LoginTest extends BaseTest
{
	@Test
    public void verifyLoginUsingPropertiesFile() {

        LoginPage login = new LoginPage(driver);
        LoggedInPage logged = new LoggedInPage(driver);

        // Getting input from properties file (DDF)
        String url = ConfigReader.get("url");
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");
        String expectedUrlPart = ConfigReader.get("expectedUrlPart");
        String expectedHeading = ConfigReader.get("expectedHeading");

        // Test Steps
        login.open(url);
        login.enterUsername(username);
        login.enterPassword(password);
        login.clickSubmit();

        // Assertions
        Assert.assertTrue(driver.getCurrentUrl().contains(expectedUrlPart),
                "URL verification failed!");

        Assert.assertTrue(logged.getHeadingText().contains(expectedHeading),
                "Heading verification failed!");

        Assert.assertTrue(logged.isLogoutDisplayed(),
                "Logout button not displayed!");
        
        
    }
	
	
   
}
