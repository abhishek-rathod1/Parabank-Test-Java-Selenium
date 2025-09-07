package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class FundTransferPage {
	
	WebDriver driver;
	
	//Locators
	private By amountField = By.id("amount");
	private By fromAccountDropdown = By.id("fromAccountId");
	private By toAccountDropdown = By.id("toAccountId");
	private By transferButton = By.xpath("//input[@value='Transfer']");
    private By successMessage = By.xpath("//h1[contains(text(),'Transfer Complete')]");
    private By transferDetails = By.xpath("//div[@id='rightPanel']//p");
    
    //constructor
    public FundTransferPage(WebDriver driver) {
    	this.driver = driver;
    }
    
    //actions
    public void enterAmount(String amount) {
    	driver.findElement(amountField).clear();
    	driver.findElement(amountField).sendKeys(amount);
    	
    }
    
    public void selectFromAccount() {
    	WebElement fromDropdown = driver.findElement(fromAccountDropdown);
    	Select selFromAc = new Select(fromDropdown);
    	selFromAc.selectByIndex(2);
    }
    
    public void selectToAccount() {
    	WebElement toDropdown = driver.findElement(toAccountDropdown);
    	Select selToAcc = new Select(toDropdown);
    	selToAcc.selectByIndex(1);
    }
    
    public void clickTransfer() {
    	driver.findElement(transferButton).click();
    }
    
    //combined method
    public void transferFunds(String amount) {
    	enterAmount(amount);
    	selectFromAccount();
    	selectToAccount();
    	clickTransfer();
    }
    
    //validations
    public boolean isTransferSuccessful() {
    	try {
    		WebElement ele = driver.findElement(successMessage);
    		return ele.isDisplayed();
    	}catch(Exception e) {
    		return false;
    	}
    }
    
    public String getTransferDetails() {
    	try {
    		return driver.findElement(transferDetails).getText();
    	}catch(Exception e) {
    		return "";
    	}
    }

}
