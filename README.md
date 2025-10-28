# Part 1:

## Test Scenario
1. Verify that upon selecting a specific location, the services to be availed and the date, all available doctors information present in the selected area offering the chosen services should get displayed.
2.Verify that the "Map" link would open the Google maps listing the exact location of the clinic.
3. Verify that depending upon the services we select the Different possible options from Clinic care, Video care or/and chat care would get displayed.
4. Verify that the "View Clinic Services" link shows all services offered by the specific clinic. 
5. Verify that upon clicking on a specific doctors name link all possible services that is offered by the doctor are getting displayed.
6. Verify that the search result content for a clinic Visit displays clinic, doctors details and the available Date time slots .
7. Verify that the search result content for a Video care displays doctors details and the available Date time slots .
8. Verify that the "info" link displays a summary of the information related to the data displayed on the page.
9. Verify that by using "Use My Location" link would display all possible services available near your location.
10. Verify that only current day or future date appointments could be scheduled, scheduling past day appointments is not possible.

### Scenario 1 Test Steps:
		1. Open Zoomcare application Schedule Page: url- https://www.zoomcare.com/schedule
		2. Select a location.
		3. Select a service.
		4. Select a Date and click Refresh button
		5. Verify that the all clinics available in selected location offering selected Service gets displayed. 
	
### Scenario 2 Test Steps:
		1. Open Zoomcare application Schedule Page: url- https://www.zoomcare.com/schedule
		2. Select a location.
		3. Select a service.
		4. Select a Date and click Refresh button
		5. Click on Map link.
		6. Verify that Google page gets opened in a new window for the corresponding address.

### Scenario 3 Test Steps:
		1. Open Zoomcare application Schedule Page: url- https://www.zoomcare.com/schedule
		2. Select a location.
		3. Select a service.
		4. Select a Date and click Refresh button
		5. Verify that Clinic care, vedio care and chat care services are available for selected locatio/services.


# Part 2:

## Introduction
This is a automation framework based on **Page Object Model** design pattern for **Selenium WebDriver** with *Java*, *maven* and *TestNG*. It also integrates Extent Reports for reporting.

Note :
> This framework uses **PageFactory** method to store the WebElements in the page objects. The elements are initialized in the constructors of their respective  page objects with the help of **PageFactory.initElements**

## Plugins

 1. **Eclipse Plugin** - If you want to run your tests from Eclipse as *TestNG Suite*, you need to download TestNG in Eclipse through *available software site*-  [TestNG](https://dl.bintray.com/testng-team/testng-eclipse-release/).

2. **Maven Dependencies** - This framework has been designed with following maven dependencies as defined further in the *pom.xml*.
	| Dependency | Version | Purpose |
	|--|--|--|
	| Selenium WebDriver|3.141| It automates the testing of web application.|
	| TestNG|7.3.0|To run the tests as a suite.|
	| Extent Reports|5.0.6|To genarate Enhanced html reports after test run.|
	| APACHE Commons IO|2.8.0|To perform file opeartions.|
	| webdrivermanager|4.3.1| WebDriverManager is a library which allows to automate the management of the drivers (e.g. _chromedriver_, _geckodriver_, etc.) required by Selenium WebDriver. 
	| Apache POI|5.0.0|To read and write .xls excel files (e.g. test data files)
	| POI-OOXML|5.0.0| To read and write .xlsx excel files (e.g. test data files)

## How to use

 1. ### Download Dependencies
 
	First of all, you need to download your maven depenedencies using any of the maven commands such as 
	Go to-
		 1. *Eclipse> Project Explorer*
		 2. Right click on the project.
		 3. *Maven> Update Project*.
 

 2. ### Project structure
	The automation framework is built to address following 4 major requirements through it's components.

	1. **Setup the WebDriver** to automate actions on browser.
	2. **Read test data** from test data file(formats such as .xls, .json, .xml etc.)
	3. **Page Classes** for each page containing locators of their respective WebElements and methods to operate on them.		 
	4. **Test Classes** containing Test cases in the form of methods with annotation @Test.
	5. **Execution control**- We are executing our tests through *testng.xml*. It can be other options such as through mvn test or command line.
	6. **Create a readable html report** after test execution.
		 
3. ### Test Classes		
	Every Test method has annotation *@test*. This is the place where we have all the checkpoints.	This class utilizes TestNG annotations to handle the flow of test execution in the given order.
	
	1. **@BeforeSuite**- 
		 - Setup the chromedriver binaries using below: 
			`WebDriverManager.chromedriver().setup();`			
		 - Initialize the WebDriver *driver*
		 - Initialize the Logger *logger*
		 - loads the test data file and initialize it in *testdata*
		 
	2. **@BeforeMethod**- 			
		 - Create a test in Extent Report before each test.
		 - Navigate a urland maximize the window.

	3. **@Test**- 
		
		 - Initialize the page objects.
		 - Validation steps by calling the page objects.

	4. **@AfterMethod**	

		 - End the logging for the test.

	5. **@AfterSuite**	

		 - End the test suite in logging
		 - Quit the WebDriver instance


3. ### Page classes
	We create page classes for each of the pages of our application. 

	Each page class contains two components as below.
	1. Locators are written as below
	```java
		@FindBy(xpath="//div[@class='g']//h3/span")
		WebElement firstResult;
	```
	2. Page class methods for tests steps
	3. Page class constructor sets the driver and initializes the webelements through 
	```java
		PageFactory.initElements(driver, this);
	```

 5. ### Run tests through testng.xml
	 If you want to run your tests through *testng.xml* , You can perform following steps.

	 1. Eclipse>Project Explorer
	 2. Open/Expand the project
	 3. Right click on the *testng.xml*
	 4. *Run As> TestNG Suite*

	It will run all the tests as per defined classes in the the file.
	 
 6. ### Run tests through maven
	 If you want to run your tests through maven, You can perform following steps.
	1. *Eclipse> Project Explorer*
	2. Right click on the project.
	3. *Run As> Maven test*.

			 
	It will automatically run all the tests as per below convention.
	
	 1. Classes under src/test/java
	 2. Class name with text *Test* in the beginneing or end
	 3. Test methods with annotation @test

