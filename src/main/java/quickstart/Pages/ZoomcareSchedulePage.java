package quickstart.Pages;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Sleeper;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Constants.TimeOuts;
import functionLibrary.ReportLog;

public class ZoomcareSchedulePage  {

	WebDriver driver;
	ZoomcareSchedulePageResultPage schedulePageResults;

    @FindBy(xpath="//*[@id=\"quickSelectorRefinerContainer\"]/div[contains(@data-testid,'locationSelector')]")
    WebElement locationSelector;
    
    @FindBy(xpath="//div[text()='Portland, OR']")
    WebElement locationPortland_OR;
	
    @FindBy(xpath="//*[@id=\"quickSelectorRefinerContainer\"]/div[contains(@data-testid,'serviceSelector')]")
    WebElement serviceSelector;
   
    @FindBy(xpath="//div[text()='Mental Health Meds & More']")
    WebElement mentalHealth;
    
    @FindBy(xpath="//*[@id=\"quickSelectorRefinerContainer\"]/div[contains(@data-testid,'dateSelector')]")
    WebElement dateSelector;

    @FindBy(xpath="//div[@id=\"popover\"]/div/div/div/div[4]/div/div[not(contains(@aria-disabled, 'true'))][2]")
    WebElement dateAvailable;
    
    @FindBy(xpath="//div[text()='Search']")
    WebElement searchButton;
    
    @FindBy(xpath="//h1")
    WebElement pageHeader;
    
    @FindBy(xpath="//div[text()='Info | $']")
    WebElement infoLink;
    
    @FindBy(xpath="//div[text()='Map']")
    WebElement mapLink;
    
    @FindBy(xpath="//div[text()='//div[text()='View Clinic Services']']")
    WebElement viewClinicServices;
    
    @FindBy(xpath="//a[contains(@data-testid,'ProviderName')]")
    WebElement providerName;
    
    @FindBy(xpath="//div[text()='VideoCare™']")
    WebElement vedioCare;
    
    @FindBy(xpath="//div[text()='Clinic Care']")
    WebElement clinicCare;
    
    @FindBy(xpath="//div[text()='ChatCare™']")
    WebElement chatCare;
  
    
    @FindBy(xpath="//div[text()='Hang tight—finding your care.']")
    WebElement loading;
    
    @FindBy(xpath="//div[contains(@data-testid,'ServiceLine.1.Clinic.1.LocationRow')]/div/div/div[1]/div")
   List< WebElement> ClinicAddress;
    
	/**
	 * Constructor of the Page class to set the driver.
	 * It is also used to initialize all the elements.
	 * @param driver
	 */
	public ZoomcareSchedulePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	
	
	public void scheduleAppointment(String location, String service) throws InterruptedException, IOException {

		schedulePageResults= new ZoomcareSchedulePageResultPage(driver);		
		schedulePageResults.doWait(10000);
		schedulePageResults.isElementNotDisplayed(loading);
		locationSelector.click();
		schedulePageResults.doWait(5000);
		String searchResultLink="//div[text()='"+location+"']";
		
		driver.findElement(By.xpath(searchResultLink)).click();
		schedulePageResults.doWait(5000);
		
		serviceSelector.click();
		schedulePageResults.doWait(7000);
		String searchResultLink1="//div[contains(text(),'"+service+"')]";
		driver.findElement(By.xpath(searchResultLink1)).click();
		schedulePageResults.doWait(10000);
		
		dateSelector.click();
		schedulePageResults.doWait(15000);
		dateAvailable.click();
		schedulePageResults.doWait(5000);
		
		searchButton.click();
		schedulePageResults.isElementNotDisplayed(loading);
		String pageHeading = pageHeader.getText();
		Assert.assertTrue(pageHeader.getText().contains(service));
	}

	public void ValidateMaps() throws InterruptedException {
		
		schedulePageResults.doWait(5000);
		// Store the current window handle
		String winHandleBefore = driver.getWindowHandle();

		// Perform the click operation that opens new window
		String address1 = ClinicAddress.get(0).getText().replace(' ', '+');
		if(address1.contains("Street")) {
			address1 = address1.replace("Street", "St");
		}
		else if(address1.contains("Boulevard")){
			address1 = address1.replace("Boulevard", "Blvd");
		}
		String address2 = ClinicAddress.get(1).getText().replace(' ', '+');
		String address = address1 + ",+" + address2 + ",+USA";
		
		mapLink.click();
		schedulePageResults.doWait(5000);
		
		// Switch to new window opened
		for(String winHandle : driver.getWindowHandles()){
		    driver.switchTo().window(winHandle);
		}

		// Perform the actions on new window
		schedulePageResults.doWait(5000);
		String childWindow_url = driver.getCurrentUrl();
		Assert.assertTrue(childWindow_url.contains(address));
		
		// Close the new window, if that window no more required
		driver.close();

		// Switch back to original browser (first window)
		driver.switchTo().window(winHandleBefore);

		// Continue with original browser (first window)
		String mainWindow_url = driver.getCurrentUrl();
		Assert.assertTrue(mainWindow_url.contains("zoomcare.com"));
	}



	public void validateConsultationMedium() throws InterruptedException {
		schedulePageResults.doWait(5000);
		Assert.assertTrue(vedioCare.isDisplayed());
		Assert.assertTrue(clinicCare.isDisplayed());
		Assert.assertTrue(chatCare.isDisplayed());
		
	}

}
