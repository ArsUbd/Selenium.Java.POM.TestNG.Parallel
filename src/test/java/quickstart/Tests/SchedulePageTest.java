package quickstart.Tests;

import java.io.IOException;
import java.lang.reflect.Method;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import functionLibrary.ReportLog;
import functionLibrary.TestData;
import io.github.bonigarcia.wdm.WebDriverManager;
import quickstart.Pages.ZoomcareSchedulePage;
import quickstart.Pages.ZoomcareSchedulePageResultPage;


public class SchedulePageTest {
	WebDriver driver;
	ZoomcareSchedulePage schedulePage ;
	ReportLog logger;
	TestData testdata;

	@BeforeMethod
	public void startTest(Method m) {
		WebDriverManager.chromedriver().setup();
		String chromeDriverPath= System.getProperty("user.dir")+ "/Drivers/chromedriver.exe";
		System.setProperty("webdriver.chrome.driver", chromeDriverPath);	
		driver= new ChromeDriver();
		logger= new ReportLog(driver);
		String currDir= System.getProperty("user.dir");
		try {
			testdata= new TestData(currDir+"\\TestData\\searchData.xlsx");
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("Issue in Test data file opening; you can do some operation here, may be exit test");
		}
		logger.startTest(m.getName());
		driver.get("https://www.zoomcare.com/schedule");
		driver.manage().window().maximize();
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

	@AfterMethod
	public void endTest() {
		logger.endTest();
		driver.quit();

	}

	@Test
	public  void schedulePageSearchResults() throws IOException, InterruptedException {

		schedulePage= new ZoomcareSchedulePage(driver);				
		schedulePage.scheduleAppointment(testdata.getTestData("2", "Location"),testdata.getTestData("2", "Service"));	
	}

	@Test
	public  void schedulePageMapNavigation() throws IOException, InterruptedException {

		schedulePage= new ZoomcareSchedulePage(driver);		
		schedulePage.scheduleAppointment(testdata.getTestData("1", "Location"),testdata.getTestData("1", "Service"));	
		schedulePage.ValidateMaps();
	}
	
	@Test
	public  void schedulePageMediumsOfConsultation() throws IOException, InterruptedException {

		schedulePage= new ZoomcareSchedulePage(driver);		
		schedulePage.scheduleAppointment(testdata.getTestData("3", "Location"),testdata.getTestData("3", "Service"));	
		schedulePage.validateConsultationMedium();
	}
}
