
package AppTestDemo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;




public class AppTest {
	WebDriver driver;
	ExtentReports reports;
	ExtentTest logger;
	@BeforeTest
	public void setUp() {
		reports = new ExtentReports("./target/ExtentReports/Login.html");
		driver = new ChromeDriver();
	}
	@Test(dataProvider = "dp")
	public void validateLogin(String user,String pass) throws Throwable {
		logger= reports.startTest("Validate Login");
		logger.assignAuthor("Ranga");
		driver.manage().window().maximize();
		driver.get("http://orangehrm.qedgetech.com/");
		driver.findElement(By.name("txtUsername")).sendKeys(user);
		driver.findElement(By.name("txtPassword")).sendKeys(pass);
		driver.findElement(By.name("Submit")).click();
		Thread.sleep(2000);
		String Expected ="dashboard";
		String Actual =driver.getCurrentUrl();
		logger.log(LogStatus.INFO,Expected+"==========="+ Actual);
		if(Actual.contains(Expected))
		{
			Reporter.log("Login Success  "+Expected+"-------"+Actual,true);
			logger.log(LogStatus.PASS, "Login Success");
		}
		else
		{
			String Error_mess= driver.findElement(By.id("spanMessage")).getText();
			logger.log(LogStatus.FAIL, Error_mess);
			Reporter.log(Error_mess+"-------"+Expected+"--------"+Actual,true);
		}
		}
	@DataProvider
	public Object[][] dp() {
		Object login[][]= 
			   {{"Admin","Qedge123!@#"},
				{"test","Qedge123!@#"},
				{"","Qedge123!@#"},
				{"Admin","Qeddge"},
				{"Admin",""},
				{"test","qedge"},
				{"test","qedge"}};
		return login;
	}


	@AfterTest
	public void tearDown() {
		reports.endTest(logger);
		reports.flush();
		driver.quit();
	}
}
