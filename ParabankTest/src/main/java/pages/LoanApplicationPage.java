package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class LoanApplicationPage {

	WebDriver driver;

    // 🔹 Locators
    private By loanAmountField = By.id("amount");
    private By downPaymentField = By.id("downPayment");
    private By fromAccountDropdown = By.id("fromAccountId");
    private By applyNowButton = By.xpath("//input[@value='Apply Now']");

    // Result messages
    private By loanResponseMessage = By.xpath("//h1[contains(text(),'Loan Request Processed')]");
    private By loanStatus = By.id("loanStatus");

    // 🔹 Constructor
    public LoanApplicationPage(WebDriver driver) {
        this.driver = driver;
    }

    // 🔹 Actions
    public void enterLoanAmount(String amount) {
        driver.findElement(loanAmountField).clear();
        driver.findElement(loanAmountField).sendKeys(amount);
    }

    public void enterDownPayment(String downPayment) {
        driver.findElement(downPaymentField).clear();
        driver.findElement(downPaymentField).sendKeys(downPayment);
    }

    public void selectFromAccount() {
        WebElement dropdown = driver.findElement(fromAccountDropdown);
        Select select = new Select(dropdown);
        select.selectByIndex(0);  //change here if error occured
    }

    public void clickApplyNow() {
        driver.findElement(applyNowButton).click();
    }

    // Combined method
    public void applyForLoan(String amount, String downPayment) {
        enterLoanAmount(amount);
        enterDownPayment(downPayment);
        selectFromAccount();
        clickApplyNow();
    }

    // 🔹 Validations
    public boolean isLoanProcessed() {
        try {
            WebElement element = driver.findElement(loanResponseMessage);
            System.out.println("isLoanProcessed:"+element.isDisplayed());
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getLoanStatus() {
        try {
            return driver.findElement(loanStatus).getText();
        } catch (Exception e) {
            return "";
        }
    }
}
