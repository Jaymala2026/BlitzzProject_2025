package agent;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import pageObjects.FilterAndSortByPage;
import resources.base;

public class FilterAndSortBy extends base {

	public WebDriver driver;
	public static Logger log = LogManager.getLogger(base.class.getName());

	@BeforeTest
	public void initializeAndLogin_FilterAndSortBy() throws IOException, InterruptedException {
		log.info("");
		log.info("***FilterAndSortBy starts here***");
		System.out.println("");
		System.out.println("Logs: ***FilterAndSortBy starts here***");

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

	@Test(priority = 2)
	public void sessionFilter_FilterAndSortBy() throws InterruptedException {

		log.info("");
		log.info("***Session Filter starts***");
		System.out.println("");
		System.out.println("***Session Filter starts***");
		Thread.sleep(2000);

//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
		filterAndSortByPageO.getSessionFilter().click();
		List<WebElement> sessionFilterOptions = filterAndSortByPageO.getSessionFilterAllOptions();

		String[] dropDownValues = sessionFilterOptions.get(0).getText().split("\n");

		for (int i = 0; i < dropDownValues.length; i++) {
			Thread.sleep(3000);
			log.info("Session filter loads");
			System.out.println("***Session filter loads***");
			filterAndSortByPageO.getSessionFilter().click();

			Thread.sleep(2000);

			if (dropDownValues[i].equals("All")) {

				log.info("Session Filter ALL: IN");
				System.out.println("***Session Filter ALL: IN***");

				
				filterAndSortByPageO.getSessionFilter().click();
				System.out.println("***Open Session Filter***");
				filterAndSortByPageO.getSessionFilterOptionsAll().click();
				log.info("All session filter clicked");
				Thread.sleep(2000);
				infiniteScroll();

				log.info("ALL Infinite Scroll Completed");
				System.out.println("ALL Infinite Scroll Completed");

				Thread.sleep(2000);

				System.out.println("Total number of Sessions = " + filterAndSortByPageO.getSessionList().size());
				log.info("Session Filter ALL: OUT");
				System.out.println("***Session Filter ALL: OUT***");

			}

			if (dropDownValues[i].equals("Active")) {

				log.info("Session Filter ACTIVE: IN");
				System.out.println("Session Filter ACTIVE: IN");

				Thread.sleep(8000);
				filterAndSortByPageO.getSessionFilter().click();
				filterAndSortByPageO.getSessionFilterOptionsActive().click();
				infiniteScroll();

				log.info("ACTIVE Infinite Scroll Completed");
				System.out.println("ACTIVE Infinite Scroll Completed");

				Thread.sleep(2000);

				System.out.println("Total number of Active Sessions = " + filterAndSortByPageO.getSessionList().size());
				log.info("Session Filter ACTIVE: OUT");
				System.out.println("Session Filter ACTIVE: OUT");
			}

			if (dropDownValues[i].equals("Upcoming")) {

				System.out.println("Session Filter UPCOMING: IN");
				log.info("Session Filter UPCOMING: IN");

				Thread.sleep(8000);
				filterAndSortByPageO.getSessionFilter().click();
				filterAndSortByPageO.getSessionFilterOptionsUpcoming().click();
				infiniteScroll();

				log.info("UPCOMING Infinite Scroll Completed");
				System.out.println("UPCOMING Infinite Scroll Completed");

				Thread.sleep(2000);

				System.out.println("Total number of Upcoming Sessions = " + filterAndSortByPageO.getSessionList().size());
				log.info("Session Filter UPCOMING: OUT");
				// System.out.println("Session Filter UPCOMING: OUT");
			}

			if (dropDownValues[i].equals("Closed")) {

				log.info("Session Filter CLOSED: IN");
				System.out.println("Session Filter CLOSED: IN");

				Thread.sleep(8000);
				filterAndSortByPageO.getSessionFilter().click();
				filterAndSortByPageO.getSessionFilterOptionsClosed().click();
				infiniteScroll();

				log.info("CLOSED Infinite Scroll Completed");
				System.out.println("CLOSED Infinite Scroll Completed");

				Thread.sleep(2000);

				System.out.println("Total number of Closed Sessions = " + filterAndSortByPageO.getSessionList().size());
				log.info("Session Filter CLOSED: OUT");
				System.out.println("Session Filter CLOSED: OUT");
			}

			if (dropDownValues[i].equals("Archived")) {

				log.info("Session Filter ARCHIVED: IN");
				System.out.println("Session Filter ARCHIVED: IN");

				Thread.sleep(8000);
				filterAndSortByPageO.getSessionFilter().click();
				filterAndSortByPageO.getSessionFilterOptionsArchived().click();
				infiniteScroll();

				log.info("ARCHIVED Infinite Scroll Completed");
				 System.out.println("ARCHIVED Infinite Scroll Completed");

				Thread.sleep(2000);

				System.out.println("Total number of Archived Sessions = " + filterAndSortByPageO.getSessionList().size());
				log.info("Session Filter ARCHIVED: OUT");
				System.out.println("Session Filter ARCHIVED: OUT");
			}

		}
		filterAndSortByPageO.getSessionFilter().click();
		filterAndSortByPageO.getSessionFilterOptionsAll().click();
	}

	@Test(priority = 4)
	public void sortBy_FilterAndSortBy() throws Exception {
		log.info("");
		log.info("***Sort By***");
		System.out.println("");
		System.out.println("***Sort By***");
		Thread.sleep(2000);

		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
		filterAndSortByPageO.getSessionFilter().click();
		filterAndSortByPageO.getSessionFilterOptionsAll().click();
		Thread.sleep(2000);

		filterAndSortByPageO.getSortBy().click();
		filterAndSortByPageO.getSortByCreated().click();

		System.out.println("I sorted by created");
		log.info("I sorted by created");

		Thread.sleep(2000);
		filterAndSortByPageO.getSortBy().click();
		filterAndSortByPageO.getSortByReference().click();

		System.out.println("I sorted by reference");
		log.info("I sorted by reference");

		Thread.sleep(2000);
		filterAndSortByPageO.getSortBy().click();
		filterAndSortByPageO.getSortByDuration().click();

		System.out.println("I sorted by duration");
		log.info("I sorted by duration");

	}

	@Test(priority = 6)
	public void assignedTo_FilterAndSortBy() throws InterruptedException {
		log.info("");
		log.info("***Assigned To Starts***");
		System.out.println("");
		System.out.println("***Assigned To Starts***");

		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
		filterAndSortByPageO.getUserAssignToFilter().click();
		Thread.sleep(2000);

		filterAndSortByPageO.getUserNameList().get(0).click();
		filterAndSortByPageO.getUserAssignToFilter().click();
		Thread.sleep(2000);
		// System.out.println(fs.getUserNameList().get(0).getText() + ", "+
		// fs.getUserNameList().get(1).getText() + ": ");
		sessionFilter_FilterAndSortBy();
		Thread.sleep(2000);
		System.out.println();
		Thread.sleep(2000);

		filterAndSortByPageO.getUserAssignToFilter().click();
		Thread.sleep(2000);
		filterAndSortByPageO.getUserNameList().get(7).click();
		filterAndSortByPageO.getUserAssignToFilter().click();
		Thread.sleep(2000);
		// System.out.println(fs.getUserNameList().get(0).getText() + ", "+
		// fs.getUserNameList().get(1).getText() + ", "
		// +fs.getUserNameList().get(7).getText() +": ");
		sessionFilter_FilterAndSortBy();
		Thread.sleep(2000);

		log.info("");
		log.info("***Assigned To Ends***");
		System.out.println("");
		System.out.println("***Assigned To Ends***");

	}

	@Test(priority = 8)
	public void search_FilterAndSortBy() throws InterruptedException {
		log.info("");
		log.info("***Search***");
		System.out.println("");
		System.out.println("***Search***");

		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);

		filterAndSortByPageO.getUserAssignToFilter().click();
		filterAndSortByPageO.getUserDeselectAllFilter().click();
		System.out.println("***Search functionality***");
		filterAndSortByPageO.getSessionSearchIcon().click();

		if (prop.getProperty("sessionID").length() > 9) {
			String sessionID = prop.getProperty("sessionID").replaceAll("\\-", "");
			System.out.println(sessionID);
			filterAndSortByPageO.getSessionSearchField().sendKeys(sessionID);
			System.out.println("I have completed searching after formatting sessionID");

			log.info("I have completed searching after formatting sessionID");
			System.out.println("I have completed searching after formatting sessionID");

			Thread.sleep(5000);
			filterAndSortByPageO.getSessionSearchX().click();
		}

		if (prop.getProperty("sessionID").length() == 9) {
			filterAndSortByPageO.getSessionSearchField().sendKeys(prop.getProperty("sessionID"));
			System.out.println("I have completed searching");

			log.info("I have completed searching");
			System.out.println("I have completed searching");

			Thread.sleep(5000);
			filterAndSortByPageO.getSessionSearchX().click();
		}

		if (prop.getProperty("sessionID").length() < 9) {
			// String sessionID = prop.getProperty("sessionID").replace(/\D/g, "");

			System.out.println("SessionID not valid");
			log.info("SessionID not valid");
		}

	}

	@AfterTest
	public void tearDown_FilterAndSortBy() throws IOException {
		logOutAgent();

		log.info("Logout Successful");
		System.out.println("Logs: Logout Successful");

		driver.quit();

		log.info("");
		log.info("Window closed");
		log.info("***FilterAndSortBy ends here***");
		System.out.println("");
		System.out.println("Window closed");
		System.out.println("Logs: ***FilterAndSortBy Ends here***");
	}
}
