package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DashboardPage {
	WebDriver driver;
	
	//Locators
	private By accountOverviewTitle = By.xpath("//h1[contains(text(),'Accounts Overview')]");

	private By welcomeMessage = By.xpath("//h2[contains(text(),'Welcome')]");
	private By balanceTable = By.id("accountTable");
	
	//Navigation Links
	private By requestLoanLink = By.linkText("Request Loan");
    private By transferFundsLink = By.linkText("Transfer Funds");
    private By transactionHistoryLink = By.linkText("Accounts Overview"); // Parabank lists accounts → then transactions
    private By logoutLink = By.linkText("Log Out");

    //constructor
    public DashboardPage(WebDriver driver) {
    	this.driver = driver;
    	
    }
    
    //actions
    public boolean isDashboardDisplayed() {
    	try {
    		WebElement element = driver.findElement(accountOverviewTitle);
    		return element.isDisplayed();
    	}catch(Exception e) {
    		return false;
    	}
    }
    
    public String getWelcomeMessage() {
    	try {
    		return driver.findElement(welcomeMessage).getText();
    	}catch(Exception e) {
    		return "";
    	}
    }
    
    public String getFirstAccountBalance() {
    	try {
    		WebElement table = driver.findElement(balanceTable);
    		WebElement balanceCell = table.findElement(By.xpath(".//tr[2]/td[2]"));
    		return balanceCell.getText();
    	}catch(Exception e) {
    		return "";
    	}
    }
    
    public void navigateToLoanPage() {
    	driver.findElement(requestLoanLink).click();
    }
    public void navigateToFundTransferPage() {
        driver.findElement(transferFundsLink).click();
    }

    public void navigateToTransactionHistory() {
        driver.findElement(transactionHistoryLink).click();
    }

    public void logout() {
        driver.findElement(logoutLink).click();
    }
    
    

}
