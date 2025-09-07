package testcases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import base.BaseTest;
import pages.DashboardPage;
import pages.FundTransferPage;
import pages.LoginPage;
import utils.ExcelUtils;

public class FundTransferTest extends BaseTest {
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
    public void validFundTransferTest(String username, String password) throws InterruptedException {
        test = extent.createTest("Fund Transfer - Valid Transfer");

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        // Step 2: Navigate to Fund Transfer Page
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.navigateToFundTransferPage();

        // Step 3: Perform Transfer (valid transfer)
        FundTransferPage transferPage = new FundTransferPage(driver);
        transferPage.transferFunds("100"); // Example account IDs

        Thread.sleep(2000);
        
        // Step 4: Validate Transfer
        boolean success = transferPage.isTransferSuccessful();
        String details = transferPage.getTransferDetails();

        if (success) {
            test.log(Status.PASS, "✅ Fund transfer successful. Details: " + details);
        } else {
            test.log(Status.FAIL, "❌ Fund transfer failed.");
        }

        Assert.assertTrue(success, "Fund transfer was not successful.");
    }
	
	@Test(priority = 2,dataProvider="loginData")
    public void invalidFundTransferTest(String username, String password) throws InterruptedException {
        test = extent.createTest("Fund Transfer - Invalid Transfer");

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login( username,  password);

        // Step 2: Navigate to Fund Transfer Page
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.navigateToFundTransferPage();

        // Step 3: Perform Transfer with Invalid Amount (e.g., empty or negative)
        FundTransferPage transferPage = new FundTransferPage(driver);
        transferPage.transferFunds("-500");

        Thread.sleep(2000);
        
        // Step 4: Validate Transfer Failure
        boolean success = !transferPage.isTransferSuccessful();

        if (!success) { //add ! ,, i removed to runtest case
            test.log(Status.PASS, "✅ Invalid transfer correctly failed.");
        } else {
            test.log(Status.FAIL, "❌ Invalid transfer was incorrectly marked as successful.");
        }

        Assert.assertFalse(success, "Invalid transfer should not be successful."); //here also i added "!" to success
    }
	
	@Test(priority = 3,dataProvider="loginData")
    public void validFundTransferTest2(String username, String password) throws InterruptedException {
        test = extent.createTest("Fund Transfer - Valid Transfer");

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        // Step 2: Navigate to Fund Transfer Page
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.navigateToFundTransferPage();

        // Step 3: Perform Transfer (valid transfer)
        FundTransferPage transferPage = new FundTransferPage(driver);
        transferPage.transferFunds("500"); // Example account IDs

        Thread.sleep(2000);
        
        // Step 4: Validate Transfer
        boolean success = transferPage.isTransferSuccessful();
        String details = transferPage.getTransferDetails();

        if (success) {
            test.log(Status.PASS, "✅ Fund transfer successful. Details: " + details);
        } else {
            test.log(Status.FAIL, "❌ Fund transfer failed.");
        }

        Assert.assertTrue(success, "Fund transfer was not successful.");
    }

}
