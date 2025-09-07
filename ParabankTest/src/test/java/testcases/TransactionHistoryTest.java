package testcases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import pages.TransactionHistoryPage;
import utils.ExcelUtils;

public class TransactionHistoryTest extends BaseTest {

	/*This test will:

		Login to Parabank (john/demo).

		Navigate to Transaction History (via Accounts Overview → First Account).

		Verify that the transaction table is displayed.

		Check that at least one transaction is recorded.

		Capture the latest transaction details.

		Log results into Extent Report.
		*/
	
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
    public void verifyTransactionHistoryAfterLogin(String username, String password) throws InterruptedException {
        test = extent.createTest("Transaction History - Verify After Login");

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        // Step 2: Navigate to Transaction History
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToTransactionHistory();

        TransactionHistoryPage historyPage = new TransactionHistoryPage(driver);
        historyPage.navigateToTransactionHistory();

        Thread.sleep(2000);
        // Step 3: Verify transaction table
        boolean tableDisplayed = historyPage.isTransactionTableDisplayed();
        int transactionCount = historyPage.getTransactionCount();
        String latestTransaction = historyPage.getLatestTransactionDetails();

        if (tableDisplayed && transactionCount > 0) {
            test.log(Status.PASS, "✅ Transactions are recorded. Latest Transaction: " + latestTransaction);
        } else {
            test.log(Status.FAIL, "❌ No transactions found in history.");
        }

        Assert.assertTrue(tableDisplayed, "❌ Transaction table not displayed.");
        Assert.assertTrue(transactionCount > 0, "❌ No transactions recorded in history.");
    }
}
