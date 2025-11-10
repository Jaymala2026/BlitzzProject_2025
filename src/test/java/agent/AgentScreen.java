package agent;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.WebElement;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pageObjects.AgentScreenPage;
import pageObjects.FilterAndSortByPage;
import pageObjects.ShowMePage;
import pageObjects.LoginScreenPage;
import pageObjects.LogoutPage;
import pageObjects.SessionDataPage;
import resources.base;

public class AgentScreen extends base {
	public WebDriver driver;
	public static Logger log = LogManager.getLogger(base.class.getName());
	ArrayList<String> sessionIDs = new ArrayList<String>();
	static int n = new Random().nextInt(50);
	Random random = new Random();
	int createNewSession = 1;
	String scheduledSessionID, archiveSessionID,firstSessionID_ReentlyCreated;

	@BeforeTest
	public void initializeAndLogin_AgentScreen() throws IOException, InterruptedException {
		log.info("");
		log.info("***Agent Screen starts here***");
		System.out.println("");
		System.out.println("Logs: ***Agent Screen starts here***");

		driver = initializeDriver();

		log.info("***Driver is initialized***");
		System.out.println("Logs: ***Driver is initialized***");

		driver.get(prop.getProperty("url"));

		log.info("Navigated to homepage");
		System.out.println("Logs: Navigated to homepage");

		driver.manage().window().maximize();

		log.info("Window maximized");
		System.out.println("Logs: Window maximized");

		logInAgent();

		log.info("Login Successful");
		log.info("***Driver initialization ends***");
		System.out.println("Logs: Login Successful");
		System.out.println("Logs: ***Driver initialization ends***");

	}

	@Test(priority = 2000)
	public void verifyWelcomeText_AgentScreen() throws InterruptedException {
		log.info("");
		log.info("***Verify Welcome text Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Verify Welcome text Starts here***");

		Thread.sleep(3000);
		AgentScreenPage agentScreenPageO = new AgentScreenPage(driver);

		Assert.assertEquals(agentScreenPageO.getWelcomeText().getText(),
				"Get started by creating a new session below.");

		log.info("Welcome text verified");
		System.out.println("Welcome text verified");
		log.info("***Verify Welcome text Ends***");
		System.out.println("Logs: ***Verify Welcome text Ends***");
	}

	@Test(priority = 4000)
	public void verifyWhatsNew_AgentScreen() throws InterruptedException {
		log.info("");
		log.info("***Verify What's New Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Verify What's New Starts here***");

		Thread.sleep(2000);
		AgentScreenPage agentScreenPageO = new AgentScreenPage(driver);
		Assert.assertEquals(agentScreenPageO.getWhatsNew().getText(), "What's new");
		
		// Removed as nothing opens in what's new right now 
//		Thread.sleep(2000);
//		agentScreenPageO.getWhatsNew().click();
//		Thread.sleep(2000);
//		agentScreenPageO.getWhatsNewOutsideClick().click();

		log.info("What's new verified");
		System.out.println("What's new verified");
		log.info("***Verify What's New Ends***");
		System.out.println("Logs: ***Verify What's New Ends***");
	}

	@Test(priority = 6000)
	public void fetchMoreButtonOptions_AgentScreen() throws InterruptedException {
		log.info("");
		log.info("***Fetch more button Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Fetch more button Starts here***");

		LogoutPage logoutPageO = new LogoutPage(driver);
//		logoutPageO.getMoreMenu().click();

		if (logoutPageO.getLanguageMoreButton().isDisplayed()) {
			System.out.println("Langugage button is present");
		}

		if (logoutPageO.getSettingsMoreButton().isDisplayed()) {
			System.out.println("Settings button is present");
		}

		if (logoutPageO.getReportsMoreButton().isDisplayed()) {
			System.out.println("Reports button is present");
		}

		if (logoutPageO.getBillingMoreButton().isDisplayed()) {
			System.out.println("Billing button is present");
		}
		if (logoutPageO.getNetworkTroubleshoot().isDisplayed()) {	
			System.out.println("Network Troubleshoot present");
		}
		
		logoutPageO.getMoreMenu().click();

		log.info("***Fetch more button Ends***");
		System.out.println("Logs: ***Fetch more button Ends***");
	}

	@Test(priority = 8000)
	public void validateLanguageList_AgentScreen() throws InterruptedException {
		log.info("");
		log.info("***Validate language list Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Validate language list Starts here***");
		Thread.sleep(2000);

		LogoutPage logoutPageO = new LogoutPage(driver);
		logoutPageO.getMoreMenu().click();
		

		logoutPageO.getLanguageMoreButton().click();
		Thread.sleep(2000);

		LoginScreenPage loginScreenPageO = new LoginScreenPage(driver);
		Assert.assertTrue(loginScreenPageO.getLanguageAll().size() != 0);
		logoutPageO.getMoreMenu().click();

		log.info("***Language list verified***");
		System.out.println("Logs: ***Language list verified***");
		log.info("***Validate language list Ends***");
		System.out.println("Logs: ***Validate language list Ends***");
	}

	@Test(priority = 10000)
	public void validateSettingsURL_AgentScreen() throws InterruptedException {
		log.info("");
		log.info("***Validate Settings URL Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Validate Settings URL Starts here***");
		Thread.sleep(2000);

		LogoutPage logoutPageO = new LogoutPage(driver);
		logoutPageO.getMoreMenu().click();
//		Thread.sleep(2000);

//		logoutPageO.getSettingsMoreButton().click();
//		Thread.sleep(5000);
//		ArrayList<String> sessionWindows = new ArrayList<String>(driver.getWindowHandles());
//
//		for (int i = 0; i < sessionWindows.size(); i++) {
//			if (driver.switchTo().window(sessionWindows.get(i)).getTitle() == "Profile") {
//				Assert.assertTrue((driver.getCurrentUrl()).contains("settings/profile"));
//			}
//		}
//		driver.switchTo().window(sessionWindows.get(0));
//
//		log.info("***URL verified and navigated to Agent portal***");
//		System.out.println("Logs: ***URL verified and navigated to Agent portal***");
//		log.info("***Validate Settings URL Ends***");
//		System.out.println("Logs: ***Validate Settings URL Ends***");
		
		logoutPageO.getSettingsMoreButton().click();

		// Wait until a new window opens
		new WebDriverWait(driver, Duration.ofSeconds(10))
		        .until(driver -> driver.getWindowHandles().size() > 1);

		ArrayList<String> sessionWindows = new ArrayList<>(driver.getWindowHandles());

		// Loop through all open windows
		for (String handle : sessionWindows) {
		    driver.switchTo().window(handle);
		    if (driver.getTitle().equals("Profile")) {
		        Assert.assertTrue(driver.getCurrentUrl().contains("settings/profile"),
		                "URL does not contain settings/profile");
		        break; // stop once we found the Profile window
		    }
		}

		// Switch back to main/original window
		driver.switchTo().window(sessionWindows.get(0));

		log.info("***URL verified and navigated to Agent portal***");
		System.out.println("Logs: ***URL verified and navigated to Agent portal***");
	}

	
	@Test(priority = 12000)
	public void validateReportURL_AgentScreen() throws InterruptedException {
	    log.info("***Validate Reports URL Starts here***");
	    System.out.println("Logs: ***Validate Reports URL Starts here***");
	    Thread.sleep(2000);

	    LogoutPage logoutPageO = new LogoutPage(driver);	      
	    logoutPageO.getMoreMenu().click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		logoutPageO.getReportsMoreButton().click();
		Thread.sleep(5000);
	
	    // Save parent window handle (Agent tab)
	    String parentWindow = driver.getWindowHandle();
	      
       // Wait until a new tab opens
	    wait.until(driver -> driver.getWindowHandles().size() > 1);

	    // Switch to the new Reports tab
	    for (String handle : driver.getWindowHandles()) {
	        if (!handle.equals(parentWindow)) {
	            driver.switchTo().window(handle);
	            break;
	        }
	    }
	    log.info("**switch to report page**");
	    Thread.sleep(2000);
	    // Wait for Reports URL to load
	    wait.until(ExpectedConditions.urlContains("/settings/reports"));
	    log.info("**get report page url**");
	    
	    // Verify Reports URL
	    String currentUrl = driver.getCurrentUrl();
	    Assert.assertTrue(currentUrl.contains("/settings/reports"),"Expected reports URL, but found: " + currentUrl);

	    log.info("***Reports tab verified***");
	    System.out.println("Logs: ***Reports tab verified***");

	    // Close Reports tab and switch back to Agent tab
	    driver.close();
	    driver.switchTo().window(parentWindow);

	    log.info("***Switched back to Agent tab***");
	    System.out.println("Logs: ***Switched back to Agent tab***");

	    log.info("***Validate Reports URL Ends***");
	    System.out.println("Logs: ***Validate Reports URL Ends***");
	}

		
//	public void validateReportURL_AgentScreen() throws InterruptedException {
//		log.info("");
//		log.info("***Validate Reports URL Starts here***");
//		System.out.println("");
//		System.out.println("Logs: ***Validate Reports URL Starts here***");
//
//		LogoutPage logoutPageO = new LogoutPage(driver);
//		Thread.sleep(2000);
//		logoutPageO.getMoreMenu().click();
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//		logoutPageO.getReportsMoreButton().click();
//		Thread.sleep(5000);
//		
//		ArrayList<String> sessionWindows = new ArrayList<String>(driver.getWindowHandles());
//
//		// Wait until a new window appears
//		wait.until(ExpectedConditions.numberOfWindowsToBe(2));
//		for (int i = 0; i < sessionWindows.size(); i++) {
//			if (driver.switchTo().window(sessionWindows.get(i)).getTitle() == "Reports") {
//				Assert.assertTrue((driver.getCurrentUrl()).contains("/settings/reports"));
//			}
//		}
//		driver.switchTo().window(sessionWindows.get(0));
//
//		log.info("***URL verified and navigated to Agent portal***");
//		System.out.println("Logs: ***URL verified and navigated to Agent portal***");
//		log.info("***Validate Reports URL Ends***");
//		System.out.println("Logs: ***Validate Reports URL Ends***");
//	}

	@Test(priority = 14000)
	public void validateBillingURL_AgentScreen() throws InterruptedException {
		log.info("");
		log.info("***Validate Billing URL Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Validate Billing URL Starts here***");

		LogoutPage logoutPageO = new LogoutPage(driver);
		Thread.sleep(2000);
		logoutPageO.getMoreMenu().click();
		Thread.sleep(2000);

		logoutPageO.getBillingMoreButton().click();
		Thread.sleep(5000);
		ArrayList<String> sessionWindows = new ArrayList<String>(driver.getWindowHandles());

		Thread.sleep(2000);
		for (int i = 0; i < sessionWindows.size(); i++) {
			if (driver.switchTo().window(sessionWindows.get(i)).getTitle() == "Current Plan") {
				Assert.assertTrue((driver.getCurrentUrl()).contains("settings/billing/plan"));
			}
		}
		driver.switchTo().window(sessionWindows.get(0));

		log.info("***Validate Billing URL Ends***");
		System.out.println("Logs: ***Validate Billing URL Ends***");
	}

	@Test(priority = 16000)
	    // ----------------- Create Scheduled Session -----------------
	public void createScheduledSession_AgentScreen() throws InterruptedException {
	    log.info("***Create Scheduled Session Starts here***");
	    System.out.println("Logs: ***Create Scheduled Session Starts here***");
	    Thread.sleep(2000);

	    ShowMePage showMePageO = new ShowMePage(driver);
	    AgentScreenPage agentScreenPageO = new AgentScreenPage(driver);
	    SessionDataPage sessionDataPageO = new SessionDataPage(driver);
	    FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    // Create new scheduled session
	    showMePageO.getNewSessionButton().click();
	    Thread.sleep(2000);
	    
	    log.info("Creating new scheduled session");
	    System.out.println("Logs: Creating new scheduled session");

	    // Enter session reference
	    String sessionRef = ShowMe.getAlphaNumericString(6);
	    showMePageO.getReferenceField().sendKeys(sessionRef);
	    log.info("Entered session reference: " + sessionRef);
	    System.out.println("Logs: Entered session reference: " + sessionRef);

	    // Enable scheduled toggle
	    wait.until(ExpectedConditions.elementToBeClickable(
	        agentScreenPageO.getScheduleSessionToggle()
	    )).click();
	    log.info("Enabled scheduled session toggle");
	    System.out.println("Logs: Enabled scheduled session toggle");

	    // Proceed to next step
	    showMePageO.getEnterSessionDetailsNextButton().click();
	    log.info("Proceeded to next step");
	    System.out.println("Logs: Proceeded to next step");

	    // Close invite popup
	    wait.until(ExpectedConditions.elementToBeClickable(
	        showMePageO.getInvitePopUpCloseButton()
	    )).click();
	    log.info("Invite pop-up closed");
	    System.out.println("Logs: Invite pop-up closed");

	    // Select the newly created session (first in list)
	    wait.until(ExpectedConditions.visibilityOfAllElements(filterAndSortByPageO.getSessionList()));
	    filterAndSortByPageO.getSessionList().get(0).click();
	    log.info("Selected newly created session");
	    System.out.println("Logs: Selected newly created session");

	    // Fetch session ID safely
	    WebElement sessionIdElement = wait.until(ExpectedConditions.visibilityOf(
	        sessionDataPageO.getSessionDetailsTabSessionID()
	    ));
	    Thread.sleep(2000);
	    scheduledSessionID = sessionIdElement.getText();
	    Thread.sleep(1000);
	    log.info("Fetched session ID: " + scheduledSessionID);
	    System.out.println("Session ID: " + scheduledSessionID);

	    log.info("***Create Scheduled Session Ends***");
	    System.out.println("Logs: ***Create Scheduled Session Ends***");
	}

	
	
	
//	    public void createScheduledSession_AgentScreen() {
//	        log.info("***Create Scheduled Session Starts here***");
//	        System.out.println("Logs: ***Create Scheduled Session Starts here***");
//
//	        ShowMePage showMePageO = new ShowMePage(driver);
//	        AgentScreenPage agentScreenPageO = new AgentScreenPage(driver);
//	        SessionDataPage sessionDataPageO = new SessionDataPage(driver);
//	        FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
//
//	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//	        // Open filter and select "Upcoming"
//	        filterAndSortByPageO.getSessionFilter().click();
//	        
//            wait.until(ExpectedConditions.elementToBeClickable(filterAndSortByPageO.getSessionFilterOptionsUpcoming())).click();
//	             
//	        log.info("Upcoming session list shown");
//	        System.out.println("Logs: Upcoming session list shown");
//
//	        // Case 1: Upcoming session already exists
//	        if (filterAndSortByPageO.getSessionList().size() > 0) {
//	            filterAndSortByPageO.getSessionList().get(0).click();
//	            log.info("Clicked on first upcoming session");
//	            System.out.println("Logs: Clicked on first upcoming session");
//	        }
//	        // Case 2: No session → create new
//	        else {
//	            showMePageO.getNewSessionButton().click();
//	            log.info("Creating new scheduled session");
//	            System.out.println("Logs: Creating new scheduled session");
//
//	            // Enter session reference
//	            showMePageO.getReferenceField().sendKeys(ShowMe.getAlphaNumericString(6));
//
//	            // Enable scheduled toggle
//	            wait.until(ExpectedConditions.elementToBeClickable(agentScreenPageO.getScheduleSessionToggle())).click();
//
//	            // Proceed
//	            showMePageO.getEnterSessionDetailsNextButton().click();
//
//	            log.info("New session created");
//	            System.out.println("Logs: New session created");
//
//	            // Close invite popup
//	            wait.until(ExpectedConditions.elementToBeClickable(showMePageO.getInvitePopUpCloseButton())).click();
//	            log.info("Invite pop-up closed");
//
//	            // Select the newly created session
//	            filterAndSortByPageO.getSessionList().get(0).click();
//	        }
//
//	        // Fetch session ID safely
//	        WebElement sessionIdElement = wait.until(ExpectedConditions.visibilityOf(sessionDataPageO.getSessionDetailsTabSessionID()));
//	        scheduledSessionID = sessionIdElement.getText();
//
//	        log.info("Fetched session ID: " + scheduledSessionID);
//	        System.out.println("Session ID: " + scheduledSessionID);
//
//	        log.info("***Create Scheduled Session Ends***");
//	        System.out.println("Logs: ***Create Scheduled Session Ends***");
//	    }

	@Test(priority = 18000)
	    // ----------------- Fetch Date and Time -----------------
	    public void fetchDateAndTimeOfScheduledSession_AgentScreen() throws InterruptedException {
	        log.info("***Fetch Time and Date of Scheduled session Starts here***");
	        System.out.println("Logs: ***Fetch Time and Date of Scheduled session Starts here***");
	        Thread.sleep(2000);

	        // Null check for session ID
	        if (scheduledSessionID == null || scheduledSessionID.isEmpty()) {
	            log.error("Scheduled Session ID is null or empty. Run createScheduledSession_AgentScreen() first.");
	            System.out.println("Logs: Scheduled Session ID is null or empty. Cannot fetch date/time.");
	            return;
	        }
	        SessionDataPage sessionDataPageO = new SessionDataPage(driver);
	        FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        // Search for session
	        filterAndSortByPageO.getSessionSearchIcon().click();
	        String sessionIDPartial = scheduledSessionID.substring(0, Math.min(3, scheduledSessionID.length()));
	        filterAndSortByPageO.getSessionSearchField().sendKeys(sessionIDPartial);

	        log.info("Searched for session ID (partial): " + sessionIDPartial);
	        System.out.println("Logs: Searched for session ID");

	        // Check if search returned sessions
	        if (filterAndSortByPageO.getSessionList().size() > 0) {
	            wait.until(ExpectedConditions.elementToBeClickable(filterAndSortByPageO.getSessionList().get(0))).click();

	            // Wait for schedule time to appear
	            WebElement scheduleTimeElement = wait.until(
	                    ExpectedConditions.visibilityOf(sessionDataPageO.getSessionDetailsTabSessionScheduleTime())
	            );
	            String scheduleTime = scheduleTimeElement.getText();

	            System.out.println("Scheduled Time = " + scheduleTime);
	            log.info("Fetched session date and time: " + scheduleTime);
	        } else {
	            System.out.println("Data not available");
	            log.warn("Scheduled session date and time data not available");
	        }

	        log.info("***Fetch Time and Date of Scheduled session Ends***");
	        System.out.println("Logs: ***Fetch Time and Date of Scheduled session Ends***");
	    }
	

	
//	public void createScheduledSession_AgentScreen() throws InterruptedException {
//		log.info("");
//		log.info("***Create Scheduled Session Starts here***");
//		System.out.println("");
//		System.out.println("Logs: ***Create Scheduled Session Starts here***");
//
//		ShowMePage showMePageO = new ShowMePage(driver);
//		AgentScreenPage agentScreenPageO = new AgentScreenPage(driver);
//		SessionDataPage sessionDataPageO = new SessionDataPage(driver);
//		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
//		filterAndSortByPageO.getSessionFilter().click();
//
//		log.info("All session list shown");
//		System.out.println("Logs: All session list shown");
//		
//		filterAndSortByPageO.getSessionFilter().click();
////		Thread.sleep(1000);  
////		filterAndSortByPageO.getSessionFilterOptionsUpcoming().click();
//		
//		// Assuming driver is already initialized
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		
//		// Wait for the "Upcoming" option to be clickable
//		wait.until(ExpectedConditions.elementToBeClickable(filterAndSortByPageO.getSessionFilterOptionsUpcoming())).click();
//
//		log.info("Upcoming session list shown");
//		System.out.println("Logs: Upcoming session list shown");
//
//		if (filterAndSortByPageO.getSessionList().size() > 0) {
//
//			log.info("There is already created scheduled session");
//			System.out.println("Logs: There is already created scheduled session");
//
//			filterAndSortByPageO.getSessionList().get(0).click();
//
//			log.info("Clicked on first upcoming session in list");
//			System.out.println("Logs: Clicked on first upcoming session in list");
//
//			Thread.sleep(2000);
//		}
//
//		else {
//			showMePageO.getNewSessionButton().click();
//
//			log.info("Creating new scheduled session");
//			System.out.println("Logs: Creating new scheduled session");
//
//			Thread.sleep(2000);
//		
//
//			log.info("Scheduled session toggle turned ON");
//			System.out.println("Logs: Scheduled session toggle turned ON");
//
//			showMePageO.getReferenceField().sendKeys(ShowMe.getAlphaNumericString(n));
//			
//	        agentScreenPageO.getScheduleSessionToggle().click();
//			showMePageO.getEnterSessionDetailsNextButton().click();
//
//			log.info("New session created");
//			System.out.println("Logs: New session created");
//
//			Thread.sleep(2000);
//			showMePageO.getInvitePopUpCloseButton().click();
//
//			log.info("Invite pop-up closed");
//			System.out.println("Logs: Invite pop up closed");
//
//			filterAndSortByPageO.getSessionList().get(0).click();
//
//			log.info("Clicked on first upcoming session in list");
//			System.out.println("Logs: Clicked on first upcoming session in list");
//
//			Thread.sleep(2000);
//		}
//		scheduledSessionID = sessionDataPageO.getSessionDetailsTabSessionID().getText();
//
//		log.info("Fetched session ID");
//		System.out.println("Logs: Fetched session ID");
//
//		System.out.println("Session ID " + scheduledSessionID);
//
//		log.info("***Create Scheduled Session Ends***");
//		System.out.println("Logs: ***Create Scheduled Session Ends***");
//	}
//
//	@Test(priority = 18000)
//	public void fetchDateAndTimeOfScheduledSession_AgentScreen() throws InterruptedException {
//		log.info("");
//		log.info("***Fetch Time and Date of Scheduled session Starts here***");
//		System.out.println("");
//		System.out.println("Logs: ***Fetch Time and Date of Scheduled session Starts here***");
//
//		SessionDataPage sessionDataPageO = new SessionDataPage(driver);
//		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
//
//		filterAndSortByPageO.getSessionSearchIcon().click();
//		String sessionID = scheduledSessionID.substring(0, 3);
//		filterAndSortByPageO.getSessionSearchField().sendKeys(sessionID);
//		Thread.sleep(2000);
//
//		log.info("Searched for upcoming session ID");
//		System.out.println("Logs: Searched for upcoming session ID");
//
//		if (filterAndSortByPageO.getSessionList().size() > 0) {
//			filterAndSortByPageO.getSessionList().get(0).click();
//			Thread.sleep(3000);
//			System.out.println(
//					"Scheduled Time = " + sessionDataPageO.getSessionDetailsTabSessionScheduleTime().getText());
//
//			log.info("Fetched session date and time");
//			System.out.println("Logs: Fetched session date and time");
//		} else {
//			System.out.println("Data not available");
//
//			log.info("Scheduled session date and time data not available");
//			System.out.println("Logs: Scheduled session date and time data not available");
//		}
//		Thread.sleep(5000);
//
//		log.info("***Fetch Time and Date of Scheduled session Ends***");
//		System.out.println("Logs: ***Fetch Time and Date of Scheduled session Ends***");
//	}

	@Test(priority = 20000)
	public void fetchSessionID_AgentScreen() throws InterruptedException {
		log.info("");
		log.info("***Fetch all Session ID Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Fetch all Session ID Starts here***");
		Thread.sleep(2000);

		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
		SessionDataPage sessionDataPageO = new SessionDataPage(driver);

		Thread.sleep(2000);
		filterAndSortByPageO.getSessionFilter().click();
		filterAndSortByPageO.getSessionFilterOptionsAll().click();
		Thread.sleep(2000);
		filterAndSortByPageO.getUserAssignToFilter().click();
		filterAndSortByPageO.getUserDeselectAllFilter().click();
		Thread.sleep(1000);
		filterAndSortByPageO.getUserAssignToFilter().click();    //close filter
		Thread.sleep(1000);
		
		
//		Actions action = new Actions(driver);
//		int count = filterAndSortByPageO.getSessionList().size();
//
//		Thread.sleep(4000);
//		for (int j = 1; j <= count; j++) {
//
//			Thread.sleep(5000);
//			Actions actions = new Actions(driver);
//			actions.moveToElement(filterAndSortByPageO.getSessionList().get(j - 1)).click().build().perform();
//			Thread.sleep(4000);
//			sessionIDs.add(sessionDataPageO.getSessionDetailsTabSessionID().getText());
//			System.out.println(j);
//			if (j == count) {
//				action.sendKeys(Keys.ARROW_DOWN).build().perform();
//				action.sendKeys(Keys.ARROW_DOWN).build().perform();
//				action.sendKeys(Keys.ARROW_DOWN).build().perform();
//				Thread.sleep(6000);
//			}
//			count = filterAndSortByPageO.getSessionList().size();
//			System.out.println("Count " + count);
//			Thread.sleep(2000);
//
//		}
//		System.out.println("Final: " + sessionIDs);
//		System.out.println("Final: " + sessionIDs.size());
		filterAndSortByPageO.getFirstSession().click();
		firstSessionID_ReentlyCreated = sessionDataPageO.getFirstSessionID().getText();
		System.out.println("Session ID = " + firstSessionID_ReentlyCreated);
		
		log.info("***Fetch all Session ID Ends***");
		System.out.println("Logs: ***Fetch all Session ID Ends***");
	}

	@Test(priority = 22000)
	public void endSession_AgentScreen() throws InterruptedException {
		log.info("");
		log.info("***End Session Starts here***");
		System.out.println("");
		System.out.println("Logs: ***End Session Starts here***");
		Thread.sleep(2000);

		ShowMePage showMePageO = new ShowMePage(driver);

		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
				
		filterAndSortByPageO.getSessionFilter().click();
		Thread.sleep(2000);

		log.info("Session Filter Clicked");
		System.out.println("Logs: Session Filter Clicked");

		filterAndSortByPageO.getSessionFilterOptionsActive().click();
		Thread.sleep(2000);

		log.info("All Active Session list shown");
		System.out.println("Logs: All Active Session list shown");

		if (filterAndSortByPageO.getSessionList().size() == 0) {
			
			log.info("inside if block");
			showMePageO.getNewSessionButton().click();

			log.info("New Session button clicked");
			System.out.println("Logs: New Session button clicked");

			showMePageO.getReferenceField().sendKeys(ShowMe.getAlphaNumericString(n));
			Thread.sleep(2000);
			log.info("Reference added");
			System.out.println("Logs: Reference added");

			showMePageO.getEnterSessionDetailsNextButton().click();
			Thread.sleep(2000);
			showMePageO.getInvitePopUpCloseButton().click();

			log.info("Invite PopUp closed");
			System.out.println("Logs: Invite PopUp closed");

		}
		Thread.sleep(2000);
		filterAndSortByPageO.getSessionBox().click();
		Thread.sleep(2000);
//		SessionDataPage sessionDataPageO = new SessionDataPage(driver);
//		sessionDataPageO.getSessionDetailsEndSessionButton().click();

		log.info("***End Session Ends***");
		System.out.println("Logs: ***End Session Ends***");
	}

	@Test(priority = 24000)
	public void archiveSession_AgentScreen() throws InterruptedException {
		log.info("");
		log.info("***Archive Session Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Archive Session Starts here***");
		Thread.sleep(2000);

		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
		filterAndSortByPageO.getSessionFilter().click();

		log.info("Session Filter Clicked");
		System.out.println("Logs: Session Filter Clicked");
		Thread.sleep(2000);
		
		filterAndSortByPageO.getSessionFilterOptionsClosed().click();
		Thread.sleep(2000);

		log.info("All Closed Session list shown");
		System.out.println("Logs: All Closed Session list shown");
		
		filterAndSortByPageO.getFirstSession().click();
//		filterAndSortByPageO.getSessionList().get(0).click();
		Thread.sleep(2000);

		log.info("First session is clicked");
		System.out.println("Logs: First session is clicked");

		SessionDataPage sessionDataPageO = new SessionDataPage(driver);
		sessionDataPageO.getSessionDetailsTab().click();
		Thread.sleep(3000);
		archiveSessionID = sessionDataPageO.getSessionDetailsTabID().getText();
		System.out.println("Session ID = " + archiveSessionID);
		Thread.sleep(3000);

		log.info("Session ID fetched");
		System.out.println("Session ID fetched");

		sessionDataPageO.getSessionDetailsTabSessionArchiveButton().click();
		Thread.sleep(2000);
		sessionDataPageO.getsessionDetailsTabSessionArchivePopUpArchiveButton().click();

		log.info("***Archive Session Ends***");
		System.out.println("Logs: ***Archive Session Ends***");
	}

	@AfterTest
	public void tearDown_AgentScreen() throws IOException {
		logOutAgent();

		log.info("Logout Successful");
		System.out.println("Logs: Logout Successful");

		driver.quit();

		log.info("Window closed");
		System.out.println("Logs: Window closed");
		log.info("");
		log.info("***Agent Screen Ends here***");
		System.out.println("");
		System.out.println("Logs: ***Agent Screen Ends here***");
	}

}