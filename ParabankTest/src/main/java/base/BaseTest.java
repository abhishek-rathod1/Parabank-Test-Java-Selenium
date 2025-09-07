package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import utils.ConfigReader;

public class BaseTest {
	
	public static WebDriver driver;
	public static ExtentReports extent;
	public static ExtentTest test;
	
	@BeforeSuite
	public void startReport() {
		ExtentSparkReporter reporter = new ExtentSparkReporter("reports/ExtentReport.html");
		reporter.config().setTheme(Theme.DARK);
		reporter.config().setDocumentTitle("Banking Automation Report");
		reporter.config().setReportName("Banking Loan & Transaction Automation");
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		
	}
	
	@BeforeMethod
	public void setup() {
		String browser = ConfigReader.getProperty("browser");
		String url = ConfigReader.getProperty("url");
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
			
		}else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}else {
			throw new RuntimeException("Browser not supported");
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
	}
	
	
	 @AfterMethod
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }

	    @AfterSuite
	    public void flushReport() {
	        if (extent != null) {
	            extent.flush();
	        }
	    }
	

}
