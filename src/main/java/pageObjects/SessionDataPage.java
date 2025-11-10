package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SessionDataPage {
	public WebDriver driver;


	By sessionAllData = By.id("showSessionDetails");
	By sessionDetailsTab = By.xpath("//span[normalize-space()='Details']");
	By sessionDetailsTabID = By.xpath("//div[@class='session-detail-top-code']");
	
	By firstSessionID = By.xpath("//*[@class=\"session-detail-top-code\"]");
	
	By sessionDetailsTabReference = By.xpath("//div[@class='session-reference']");
	By sessionDetailsTabCP = By.xpath("//*[@id=\"session-detail\"]/div/div[1]/div[2]/div/div[1]/p");
	By sessionDetailsTabAssignTo = By.id("session-user-filter");
	By sessionDetailsTabDuration = By.xpath("//*[@id=\"session-detail\"]/div/div[1]/div[2]/div/div[3]/p/span");
	By sessionDetailsTabCreatedOn = By.xpath("//*[@id=\"session-detail\"]/div/div[1]/div[2]/div/div[4]/p/span");
	By sessionDetailsEndSessionButton = By.xpath("//*[@class=\"btn btn-light-grey\"]");
	By sessionDetailsTabSessionID = By.xpath("//div[@class='session-detail-top-code']");
	By sessionDetailsTabSessionScheduleTime = By.xpath("//*[@id=\"session-detail\"]/div/div[1]/div[2]/div/div[4]/p/span");
	By sessionDetailsTabSessionArchiveButton = By.xpath("//*[@id=\"session-detail\"]/div/div[2]/div/div[1]");
	By sessionDetailsTabSessionArchivePopUpArchiveButton = By.xpath("//button[normalize-space()='Archive Session']");

	By sessionNotesTab = By.xpath("//*[@id=\"myTab\"]/li[2]/button");
	By sessionNotes = By.xpath("//div[@id='session-note']");

	By sessionImagesTab = By.xpath("//button[@data-bs-target='#session-image']");
	By sessionImages = By.xpath("//*[@id='session-image']");

	By sessionFilesTab = By.xpath("//*[@id=\"myTab\"]/li[5]/button");
	By sessionFiles = By.xpath("//*[@id=\"session-file\"]");

	By sessionRecordingsTab = By.xpath("//button[@data-bs-target='#session-recordings']");
	By sessionRecordings = By.xpath("//div[@id='session-recordings']//div[@class='no-session-data-in']");

	By sessionDownloadImages = By.xpath("/html[1]/body[1]/div[1]/div[4]/div[2]/div[1]/div[3]/div[2]/div[1]/div[1]/div[3]/div[1]/ul[1]/li[1]/div[1]/button[1]");
	By sessionDownloadImagesCount = By.xpath("//div[@class='action-link-box']//span[2]");
    //By sessionDownloadImages = By.xpath("/html/body/div[6]/div[2]/div/div[2]/div[1]/div/div[3]/div/div/div[2]/div[1]/div/div[1]/div[3]/div[2]/ul/li[1]/a/span");
	By sessionDownloadVideoCount = By.xpath("//div[@title='Download Recording']//span[2]");
	By sessionDownloadVideo = By.xpath("//button[@data-testid='downloadRecBtn']//span[@class='btn-icon icon-download']");
	By sessionDownloadReport = By.xpath("//button[@data-testid='downloadWordBtn']");

//	By sessionAllData = By.id("showSessionDetails");
//	By sessionDetailsTab = By.xpath("//*[@id='showSessionDetails']/div/div[3]/div/div/div[1]/ul/li[1]/a");
//	By sessionDetailsTabID = By.xpath("//*[@id='showSessionDetails']/div/div[1]");
//	By sessionDetailsTabReference = By.xpath("//span[@ng-show='sessionDetails.REFERENCEID']");
//	By sessionDetailsTabCP = By.xpath("//*[@id='chat-details']/div/div[1]/div[1]/div/div[2]/div[1]/p");
//	By sessionDetailsTabAssignTo = By.className("assign-user");
//	By sessionDetailsTabDuration = By.xpath("//*[@id='chat-details']/div/div[1]/div[1]/div/div[2]/div[3]/p");
//	By sessionDetailsTabCreatedOn = By.xpath("//*[@id='chat-details']/div/div[1]/div[1]/div/div[2]/div[4]/div/div/p");
//	By sessionDetailsEndSessionButton = By.xpath("//*[@id='chat-details']/div/div[2]/a[2]/div");
//	By sessionDetailsTabSessionID = By.xpath("//*[@id='showSessionDetails']/div/div[1]");
//	By sessionDetailsTabSessionScheduleTime = By.xpath("//*[@id='chat-details']/div/div[1]/div[1]/div/div[2]/div[4]/p/span[1]");
//	By sessionDetailsTabSessionArchiveButton = By.xpath("//*[@id='chat-details']/div/div[2]/a[3]/div");
//	By sessionDetailsTabSessionArchivePopUpArchiveButton = By.xpath("//*[@id='kt_modal_11']/div/div/div[3]/button[2]");
//
//	By sessionNotesTab = By.xpath("//*[@id='showSessionDetails']/div/div[3]/div/div/div[1]/ul/li[2]/a");
//	By sessionNotes = By.xpath("//*[@id='notes-list']");
//
//	By sessionImagesTab = By.xpath("//*[@id='showSessionDetails']/div/div[3]/div/div/div[1]/ul/li[3]/a");
//	By sessionImages = By.xpath("//*[@id='saved-images']");
//
//	By sessionFilesTab = By.xpath("//*[@id='showSessionDetails']/div/div[3]/div/div/div[1]/ul/li[5]/a");
//	By sessionFiles = By.xpath("//*[@id='chat-files']");
//
//	By sessionRecordingsTab = By.xpath("//*[@id='showSessionDetails']/div/div[3]/div/div/div[1]/ul/li[4]/a");
//	By sessionRecordings = By.xpath("//*[@id='saved-recordings']/div/div[2]");
//
//	By sessionDownloadImages = By.xpath("//*[@id='chat-details']/div/div[1]/div[3]/div[2]/ul/li[1]/a/span");
//    //By sessionDownloadImages = By.xpath("/html/body/div[6]/div[2]/div/div[2]/div[1]/div/div[3]/div/div/div[2]/div[1]/div/div[1]/div[3]/div[2]/ul/li[1]/a/span");
//	By sessionDownloadVideo = By.xpath("//*[@id='chat-details']/div/div[1]/div[3]/div[2]/ul/li[2]/a[1]/span");
//	By sessionDownloadReport = By.xpath("//*[@id='chat-details']/div/div[1]/div[3]/div[2]/ul/li[3]/a/span");

	public SessionDataPage(WebDriver driver) { // TODO Auto-generated constructor stub

		this.driver = driver;
	}

	public WebElement getSessionAllData() {
		return driver.findElement(sessionAllData);
	}

	public WebElement getSessionDetailsTab() {
		return driver.findElement(sessionDetailsTab);
	}

	public WebElement getSessionDetailsTabID() {
		return driver.findElement(sessionDetailsTabID);
	}
	
	public WebElement getFirstSessionID() {
		return driver.findElement(firstSessionID);
	}

	public WebElement getSessionDetailsTabReference() {
		return driver.findElement(sessionDetailsTabReference);
	}

	public WebElement getSessionDetailsTabCP() {
		return driver.findElement(sessionDetailsTabCP);
	}

	public WebElement getSessionDetailsTabAssignTo() {
		return driver.findElement(sessionDetailsTabAssignTo);
	}

	public WebElement getSessionDetailsTabDuration() {
		return driver.findElement(sessionDetailsTabDuration);
	}

	public WebElement getSessionDetailsTabCreatedOn() {
		return driver.findElement(sessionDetailsTabCreatedOn);
	}
	
	public WebElement getSessionDetailsEndSessionButton() {
		return driver.findElement(sessionDetailsEndSessionButton);
	}
	
	public WebElement getSessionDetailsTabSessionID() {
		return driver.findElement(sessionDetailsTabSessionID);
	}
	
	public WebElement getSessionDetailsTabSessionScheduleTime() {
		return driver.findElement(sessionDetailsTabSessionScheduleTime);
	}
	
	public WebElement getSessionDetailsTabSessionArchiveButton() {
		return driver.findElement(sessionDetailsTabSessionArchiveButton);
	}
	
	public WebElement getsessionDetailsTabSessionArchivePopUpArchiveButton() {
		return driver.findElement(sessionDetailsTabSessionArchivePopUpArchiveButton);
	}

	public WebElement getSessionNotesTab() {
		return driver.findElement(sessionNotesTab);
	}

	public WebElement getSessionNotes() {
		return driver.findElement(sessionNotes);
	}

	public WebElement getSessionImagesTab() {
		return driver.findElement(sessionImagesTab);
	}

	public WebElement getSessionImages() {
		return driver.findElement(sessionImages);
	}

	public WebElement getSessionFilesTab() {
		return driver.findElement(sessionFilesTab);
	}

	public WebElement getSessionFiles() {
		return driver.findElement(sessionFiles);
	}

	public WebElement getSessionRecordingsTab() {
		return driver.findElement(sessionRecordingsTab);
	}

	public WebElement getSessionRecordings() {
		return driver.findElement(sessionRecordings);
	}

	public WebElement getSessionDownloadImages() {
		return driver.findElement(sessionDownloadImages);
	}
	
	public WebElement getSessionDownloadImagesCount() {
		return driver.findElement(sessionDownloadImagesCount);
	}
	
	public WebElement getsessionDownloadVideo() {
		return driver.findElement(sessionDownloadVideo);
	}
	
	public WebElement getSessionDownloadVideoCount() {
		return driver.findElement(sessionDownloadVideoCount);
	}

	public WebElement getSessionDownloadReport() {
		return driver.findElement(sessionDownloadReport);
	}
	
}
