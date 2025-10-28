package quickstart.Pages;

import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import Constants.TimeOuts;

public class ZoomcareSchedulePageResultPage {

	WebDriver driver;

	public ZoomcareSchedulePageResultPage(WebDriver driver) {
		this.driver=driver;
	}

	public  void isElementNotDisplayed(WebElement element) {

		try {
			Wait<WebDriver> gWait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(100))
			        .pollingEvery(Duration.ofMillis(6000)).ignoring(NoSuchElementException.class);
			
			gWait.until(ExpectedConditions.invisibilityOf(element));
		}catch(Exception e) {
			
		}
		
	}
	
	public void doWait(int duration) throws InterruptedException {
		Thread.sleep(duration);
	  }
}
