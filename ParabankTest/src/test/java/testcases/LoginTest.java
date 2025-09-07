package testcases;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import base.BaseTest;
import org.testng.Assert;

import pages.DashboardPage;
import pages.LoginPage;
import utils.ExcelUtils;

public class LoginTest extends BaseTest {
	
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
	public void validLoginTest(String username, String password) {
		test = extent.createTest("Valid Login Test");
		
		LoginPage loginPage = new LoginPage(driver);
//		String username = ConfigReader.getProperty("username");
//		String password = ConfigReader.getProperty("password");
		
		loginPage.login(username, password);
		
		boolean result = loginPage.isLoginSuccessful();
		
		if(result) {
			test.log(Status.PASS, "✅ Login successful with valid credentials");
		}else {
			test.log(Status.FAIL, "❌ Login failed with valid credentails");
		}
		
		Assert.assertTrue(result,"Login failed with valid credentials.");
	}
	
	@Test(priority = 2,dataProvider="loginData")
	public void invalidLoginTest() {
        test = extent.createTest("Invalid Login Test");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrongUser", "wrongPass");

        String errorMsg = loginPage.getErrorMessage();

        if (errorMsg.contains("could not be verified")) {
            test.log(Status.PASS, "✅ Proper error message displayed for invalid login.");
        } else {
            test.log(Status.FAIL, "❌ Incorrect error handling for invalid login.");
        }

        Assert.assertTrue(errorMsg.contains("could not be verified"),
                "Error message not displayed for invalid login!");
    }
	
	@Test(priority = 3,dataProvider="loginData")
	public void dashboardValidationTest(String username, String password) {
	    LoginPage loginPage = new LoginPage(driver);
	    loginPage.login(username,password);

	    DashboardPage dashboard = new DashboardPage(driver);

	    Assert.assertTrue(dashboard.isDashboardDisplayed(), "❌ Dashboard not displayed after login");

	    System.out.println("Welcome Message: " + dashboard.getWelcomeMessage());
	    System.out.println("First Account Balance: " + dashboard.getFirstAccountBalance());

	    dashboard.logout();
	}
}
