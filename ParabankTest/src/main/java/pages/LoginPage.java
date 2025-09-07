package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
	WebDriver driver;
	
	//locators
	private By usernameField = By.name("username");
	private By passwordField = By.name("password");
	private By loginButton = By.xpath("//input[@value='Log In']");
	private By errorMessage = By.cssSelector("p.error");
	private By welcomeText = By.xpath("//h1[contains(text(),'Accounts Overview')]");
	
	//Constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	//Actions
	public void enterUsername(String username) {
		driver.findElement(usernameField).clear();
		driver.findElement(usernameField).sendKeys(username);
	}
	
	public void enterPassword(String password) {
		driver.findElement(passwordField).clear();
		driver.findElement(passwordField).sendKeys(password);
	}
	
	public void clickLogin() {
		driver.findElement(loginButton).click();
	}
	
	//combined login method
	public void login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		clickLogin();
	}
	
	//validations
	 public boolean isLoginSuccessful() {
	        try {
	            WebElement element = driver.findElement(welcomeText);
	            return element.isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public String getErrorMessage() {
	        try {
	            return driver.findElement(errorMessage).getText();
	        } catch (Exception e) {
	            return "";
	        }
	    }

}
