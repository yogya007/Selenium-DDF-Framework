package WebPages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoggedInPage 
{
	   WebDriver driver;

    private By heading = By.tagName("h1");
    private By message = By.cssSelector("div.post-content > p");
    private By logoutBtn = By.xpath("//a[text()='Log out']");

    public LoggedInPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getHeadingText()
    {
    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    	
    	WebElement h1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
    	
        return h1.getText();
    }
    
    public String getMessageText()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement p = wait.until(ExpectedConditions.visibilityOfElementLocated(message));
        return p.getText();
    }

    public boolean isLogoutDisplayed() {
        return driver.findElement(logoutBtn).isDisplayed();
    }
	
	
	
	
	
	
}
