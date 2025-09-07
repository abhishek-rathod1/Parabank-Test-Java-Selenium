package testcases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoanApplicationPage;
import pages.LoginPage;
import utils.ExcelUtils;

public class LoanApplicationTest extends BaseTest {
	
	@DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        String path = "src/test/resources/testdata/loginData.xlsx";
        ExcelUtils.loadExcel(path);

        int rows = ExcelUtils.getRowCount("Login");
        Object[][] data = new Object[rows][2];

        for (int i = 1; i <= rows; i++) { // start from row 1 (skip header)
            String username = ExcelUtils.getCellValue("Login", i, 0);
            String password = ExcelUtils.getCellValue("Login", i, 1);
            data[i - 1][0] = username;
            data[i - 1][1] = password;
        }
        return data;
    }


	@Test(priority = 1,dataProvider="loginData")
	public void applyLoan_ValidDetails_ShouldApprove(String username, String password) throws InterruptedException {
		test = extent.createTest("Loan Application - Valid Details");
		
		//step 1: Login
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(username,password);
		
		//ste2: Navigate to Loan Page
		DashboardPage dashboardPage = new DashboardPage(driver);
		dashboardPage.navigateToLoanPage();
		
		//step3: Apply for Loan
		LoanApplicationPage loanpage = new LoanApplicationPage(driver);
		loanpage.applyForLoan("2000", "200");
		
		Thread.sleep(2000);
		//step4: Verify Loan Approval
		boolean processed = loanpage.isLoanProcessed();
		String status = loanpage.getLoanStatus();
		
		if (processed && status.equalsIgnoreCase("Approved")) {
            test.log(Status.PASS, "✅ Loan approved successfully.");
        } else {
            test.log(Status.FAIL, "❌ Loan not approved. Status: " + status);
        }
		
		Assert.assertTrue(processed,"Loan was not processed.");
		Assert.assertEquals(status, "Approved","Loan was not approved.");
		
	}
	
	@Test(priority = 2,dataProvider="loginData")
	public void applyLoan_HighAmount_ShouldDeny(String username, String password) throws InterruptedException {
		test = extent.createTest("Loan Application - High Amount (Negative Test)");

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        // Step 2: Navigate to Loan Page
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToLoanPage();

        // Step 3: Apply for Loan with very high amount
        LoanApplicationPage loanPage = new LoanApplicationPage(driver);
        loanPage.applyForLoan("500000", "10000"); // unrealistic loan

        Thread.sleep(2000);
        // Step 4: Verify Loan Rejection
        boolean processed = loanPage.isLoanProcessed();
        String status = loanPage.getLoanStatus();

        if (processed && status.equalsIgnoreCase("Denied")) {
            test.log(Status.PASS, "✅ Loan denied as expected for high amount.");
        } else {
            test.log(Status.FAIL, "❌ Unexpected loan status. Status: " + status);
        }

        Assert.assertTrue(processed, "Loan was not processed.");
        Assert.assertEquals(status, "Denied", "Loan should have been denied.");
    }
		
	
}
