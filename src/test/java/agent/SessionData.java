package agent;

import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pageObjects.FilterAndSortByPage;
import pageObjects.SessionDataPage;
import resources.base;

public class SessionData extends base {
	public WebDriver driver;
	public static Logger log = LogManager.getLogger(base.class.getName());

	@BeforeTest
	public void initializeAndLogin_SessionData() throws IOException, InterruptedException {
		log.info("");
		log.info("***SessionData starts here***");
		System.out.println("");
		System.out.println("Logs: ***SessionData starts here***");

		driver = initializeDriver();

		log.info("Driver is initialized");
		System.out.println("Driver is initialized");

		driver.get(prop.getProperty("url"));

		log.info("Navigated to homepage");
		System.out.println("Navigated to homepage");

		driver.manage().window().maximize();

		log.info("Window maximized");
		System.out.println("Window maximized");

		logInAgent();

		log.info("Login Successful");
		System.out.println("Login Successful");
	}

	@Test(priority = 1)
	public void sessionData_SessionData() throws InterruptedException {
		log.info("");
		log.info("***Fetch Session Data starts here***");
		System.out.println("");
		System.out.println("***Fetch Session Data starts here***");

		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
		filterAndSortByPageO.getSessionList().get(0).click();
		
		Thread.sleep(4000);

		log.info("Fetching Session Data of 1st Session");
		System.out.println("Fetching Session Data of 1st Session");

		detailsTabData();
		Thread.sleep(4000);

		imageTabData();
		Thread.sleep(4000);

		notesTabData();
		Thread.sleep(4000);

		filesTabData();
		Thread.sleep(4000);

		recordingsTabData();
		Thread.sleep(4000);

	}

	@Test(priority = 2)
	public void sessionDownloadImages_SessionData() throws InterruptedException {
		log.info("");
		log.info("***Download Images starts here***");
		System.out.println("");
		System.out.println("***Download Images starts here***");
		Thread.sleep(4000);
		SessionDataPage sessionDataPageO = new SessionDataPage(driver);
		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
		filterAndSortByPageO.getSessionList().get(0).click();		
		filterAndSortByPageO.getSessionBox().click();
		Thread.sleep(15000);
		
		boolean clickimagecount = sessionDataPageO.getSessionDownloadImages().isEnabled();
		if(clickimagecount == true)
		{
			System.out.println("Images are Available");

			WebElement clickimage = sessionDataPageO.getSessionDownloadImages();
			clickimage.click();
			
			Thread.sleep(14000);
			Thread.sleep(4000);

			log.info("I downloaded Images");
			System.out.println("I downloaded Images");
		}
		else
		{
			System.out.println("Images are not Available");
		}
	//	sessionDataPageO.getSessionDownloadImages().click();
	}

	@Test(priority = 3)
	public void sessionDownloadVideo_SessionData() throws InterruptedException {
		log.info("");
		log.info("***Download Video starts here***");
		SessionDataPage sessionDataPageO = new SessionDataPage(driver);
		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
		filterAndSortByPageO.getSessionList().get(0).click();
		Thread.sleep(4000);
		driver.navigate().refresh();
		Thread.sleep(10000);
		String videoCountElement = sessionDataPageO.getSessionDownloadVideoCount().getText();
		Thread.sleep(2000);
		int videocount = Integer.parseInt(videoCountElement.trim());
		if( videocount == 0)
		{
			System.out.println("Videos are not Available");
		}
		else
		{	
			System.out.println("Videos are Available");

			WebElement clickimage = sessionDataPageO.getsessionDownloadVideo();
			clickimage.click();
			
			Thread.sleep(10000);
			Thread.sleep(4000);
			System.out.println("I downloaded video");
			log.info("I downloaded video");
			
		}
		//sessionDataPageO.getsessionDownloadVideo().click();
	}

	@Test(priority = 4)
	public void sessionDownloadReport_SessionData() throws InterruptedException {
		log.info("");
		log.info("***Download Report starts here***");
		System.out.println("");
		System.out.println("***Download Report starts here***");

		SessionDataPage sessionDataPageO = new SessionDataPage(driver);
		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
		filterAndSortByPageO.getSessionList().get(0).click();
		Thread.sleep(4000);
		driver.navigate().refresh();
		Thread.sleep(10000);
	//	sessionDataPageO.getSessionDownloadReport().click();
		boolean clickreportO = sessionDataPageO.getSessionDownloadReport().isEnabled();
		if(clickreportO == true)
		{
			WebElement clickreport = sessionDataPageO.getSessionDownloadReport();
			clickreport.click();
			System.out.println("Report is Available");
			Thread.sleep(10000);
			Thread.sleep(4000);
			log.info("I downloaded report");
			System.out.println("I downloaded report");
		}
		else
		{
			System.out.println("Report is not Available");
		}
	}

	@AfterTest
	public void tearDown_SessionData() throws IOException, InterruptedException {
		logOutAgent();

		log.info("Logout Successful");
		System.out.println("Logs: Logout Successful");

		driver.quit();

		log.info("Window closed");
		System.out.println("Logs: Window closed");
		log.info("");
		log.info("***Session Data Ends here***");
		System.out.println("");
		System.out.println("***Session Data Ends here***");

	}

	public void detailsTabData() throws InterruptedException {
		SessionDataPage sessionDataPageO = new SessionDataPage(driver);
		Thread.sleep(3000);
		sessionDataPageO.getSessionDetailsTab().click();
		Thread.sleep(3000);
		System.out.println("Session ID= " + sessionDataPageO.getSessionDetailsTabID().getText());
		log.info("Session ID= " + sessionDataPageO.getSessionDetailsTabID().getText());
		System.out.println("Session Reference= " + sessionDataPageO.getSessionDetailsTabReference().getText());
		log.info("Session Reference= " + sessionDataPageO.getSessionDetailsTabReference().getText());
		System.out.println("Session Collaboration Profile= " + sessionDataPageO.getSessionDetailsTabCP().getText());
		log.info("Session Collaboration Profile= " + sessionDataPageO.getSessionDetailsTabCP().getText());
		System.out.println("Session Assign To= " + sessionDataPageO.getSessionDetailsTabAssignTo().getText());
		log.info("Session Assign To= " + sessionDataPageO.getSessionDetailsTabAssignTo().getText());
		System.out.println("Session Duration= " + sessionDataPageO.getSessionDetailsTabDuration().getText());
		log.info("Session Duration= " + sessionDataPageO.getSessionDetailsTabDuration().getText());
		System.out.println("Session Created On= " + sessionDataPageO.getSessionDetailsTabCreatedOn().getText());
		log.info("Session Created On= " + sessionDataPageO.getSessionDetailsTabCreatedOn().getText());

	}

	public void imageTabData() throws InterruptedException {
		SessionDataPage sessionDataPageO = new SessionDataPage(driver);
		Thread.sleep(3000);
		sessionDataPageO.getSessionImagesTab().click();
		Thread.sleep(3000);
		System.out.println("Images= " + sessionDataPageO.getSessionImages().getText());
		log.info("Images= " + sessionDataPageO.getSessionImages().getText());
		System.out.println();
	}

	public void notesTabData() throws InterruptedException {
		SessionDataPage sessionDataPageO = new SessionDataPage(driver);
		Thread.sleep(3000);
		sessionDataPageO.getSessionNotesTab().click();
		Thread.sleep(3000);
		System.out.println("Notes= " + sessionDataPageO.getSessionNotes().getText());
		log.info("Notes= " + sessionDataPageO.getSessionNotes().getText());
		System.out.println();
	}

	public void filesTabData() throws InterruptedException {
		SessionDataPage sessionDataPageO = new SessionDataPage(driver);
		Thread.sleep(3000);
		sessionDataPageO.getSessionFilesTab().click();
		Thread.sleep(3000);
		System.out.println("Files= " + sessionDataPageO.getSessionFiles().getText());
		log.info("Files= " + sessionDataPageO.getSessionFiles().getText());
		System.out.println();
	}

	public void recordingsTabData() throws InterruptedException {
		SessionDataPage sessionDataPageO = new SessionDataPage(driver);
		Thread.sleep(3000);
		sessionDataPageO.getSessionRecordingsTab().click();
		Thread.sleep(3000);
		System.out.println("Recordings= " + sessionDataPageO.getSessionRecordingsTab().getText());
		log.info("Recordings= " + sessionDataPageO.getSessionRecordingsTab().getText());
		System.out.println();
	}
}
