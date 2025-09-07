package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TransactionHistoryPage {

	WebDriver driver;
	
	//Locators
	private By accountsOverviewLink = By.linkText("Accounts Overview");
	private By accountLink = By.xpath("//*[@id=\"accountTable\"]/tbody/tr[1]/td[1]/a"); //first account link
	
	private By transactionsTable = By.id("transactionTable");
	private By transactionRows = By.xpath("//table[@id='transactionTable']//tr");
	
	
	//constructor
	public TransactionHistoryPage(WebDriver driver) {
		this.driver = driver;
	}
	
	//actions
	public void navigateToTransactionHistory() {
		driver.findElement(accountsOverviewLink).click();
		driver.findElement(accountLink).click();
	}
	
	public boolean isTransactionTableDisplayed() {
		try {
			WebElement table = driver.findElement(transactionsTable);
			return table.isDisplayed();
		}catch(Exception e) {
			return false;
		}
	}
	public int getTransactionCount() {
		try {
			List<WebElement> rows = driver.findElements(transactionRows);
			return rows.size()-1; //minus header row
			
		}catch(Exception e) {
			return 0;
		}
	}
	
	public String getLatestTransactionDetails() {
		try {
			WebElement latestRow = driver.findElement(By.xpath("//table[@id='transactionTable']//tr[2]"));
			return latestRow.getText();
		}catch(Exception e) {
			return "";
		}
	}
}
