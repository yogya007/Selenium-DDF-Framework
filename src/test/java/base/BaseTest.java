package base;

import org.openqa.selenium.WebDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ConfigReader;

public class BaseTest
{
	protected WebDriver driver;
	@Parameters({"browser", "env"})
	@BeforeClass
	public void setUp(String browser, String env) {

	    // Load config.properties
	    ConfigReader.loadProperties(env);

	    // Initialize browser
	    if (browser.equalsIgnoreCase("chrome")) {
	        driver = new ChromeDriver();
	    }
	    driver.manage().window().maximize();

	    // Optional wait
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
   
       
}
