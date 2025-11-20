package WebPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage 
{
	 WebDriver driver;

    private By username = By.id("username");
    private By password = By.id("password");
    private By submitBtn = By.id("submit");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open(String url) {
        driver.get(url);
    }

    public void enterUsername(String uname) {
        driver.findElement(username).sendKeys(uname);
    }

    public void enterPassword(String pwd) {
        driver.findElement(password).sendKeys(pwd);
    }

    public void clickSubmit() {
        driver.findElement(submitBtn).click();
    }
	
	
	
	
	
	
}
