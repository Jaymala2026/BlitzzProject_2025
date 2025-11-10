package agent;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Random;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pageObjects.FilterAndSortByPage;
import pageObjects.LogoutPage;
import pageObjects.ShowMePage;
import resources.base;

public class ShowMe extends base {
	public WebDriver driver;
	public static Logger log = LogManager.getLogger(base.class.getName());
	public String iT;
	public String copyInvitation, copySessionCode, copyLinkToShare;
	static int n = new Random().nextInt(50);
	Random random = new Random();
	int createNewSession = 1;

	@BeforeTest
	public void initializeAndLogin_HomeScreen() throws IOException, InterruptedException {
		log.info("");
		log.info("***HomeScreen starts here***");
		System.out.println("");
		System.out.println("Logs: ***HomeScreen starts here***");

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
	public void createSession_HomeScreen() throws IOException, InterruptedException {
		log.info("");
		log.info("***Create Session***");
		System.out.println("");
		System.out.println("Logs: ***Create Session***");

		Thread.sleep(5000);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ShowMePage showMePageO = new ShowMePage(driver);

		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
		filterAndSortByPageO.getSessionFilter().click();

		log.info("Session Filter Clicked");
		System.out.println("Logs: Session Filter Clicked");

		filterAndSortByPageO.getSessionFilterOptionsActive().click();

		log.info("All Active Session list shown");
		System.out.println("Logs: All Active Session list shown");

		if (filterAndSortByPageO.getSessionList().size() > 0) {
			log.info("Checks for existing Active Session");
			System.out.println("Logs: Checks for existing Active Session");
			Thread.sleep(3000);

			createNewSession = 0;
			filterAndSortByPageO.getSessionList().get(0).click();
			log.info("click on the first active session");
			Thread.sleep(2000);
			showMePageO.getCopyGuestURL().click();
			
			Thread.sleep(2000);
			showMePageO.getCopyGuestURL().click();

			log.info("Guest URL copied");
			System.out.println("Logs: Guest URL copied");

			Thread.sleep(2000);
			showMePageO.getJoinSessionAgentSide().click();

			log.info("Joining Session At Agent side");
			System.out.println("Logs: Joining Session At Agent side");

		} else {
			showMePageO.getNewSessionButton().click();

			log.info("New Session button clicked");
			System.out.println("Logs: New Session button clicked");

			showMePageO.getReferenceField().sendKeys(ShowMe.getAlphaNumericString(n));

			log.info("Reference added");
			System.out.println("Logs: Reference added");

			showMePageO.getEnterSessionDetailsNextButton().click();
			fetchGuestURL();
			
//			invite_HomeScreen();
			
			log.info("New session created Successfully");
			log.info("Invite pop-up shown");
			System.out.println("Logs: New session created Successfully");
			System.out.println("Logs: Invite pop-up shown");
			}
	}

	@Test(priority = 4000)
		public void invite_HomeScreen() throws InterruptedException {
		log.info("");
		log.info("***Invite Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Invite Starts here***");
		ShowMePage showMePageO = new ShowMePage(driver);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		iT = prop.getProperty("inviteType");

		if (createNewSession == 1) {
			
			switch (iT) {
			case "sms":
				System.out.println("Logs: *** SMS Invite Starts here***");
				inviteGuestSMS();
				log.info("Invited via SMS");
				System.out.println("Logs: Invited via SMS");
				break;

			case "wa":
				System.out.println("Logs: *** WhatsApp Invite Starts here***");
				inviteGuestWA();
				log.info("Invited via WhatsApp");
				System.out.println("Logs: Invited via WhatsApp");
				break;

			case "email":
				System.out.println("Logs: *** Email Invite Starts here***");
				inviteGuestEmail();
				log.info("Invited via Email");
				System.out.println("Logs: Invited via Email");
				break;

			case "skipInvite":
				log.info("Skipping Invite as proceeding with existing Active Session");
				System.out.println("Logs: Skipping Invite as proceeding with existing Active Session");
				break;
			}

		}

		log.info("***Invite Ends***");
		System.out.println("Logs: ***Invite Ends***");
	}

	@Test(priority = 6000)
	public void joinGuestAndAgentGuestSide_HomeScreen() throws InterruptedException, AWTException {
		log.info("");
		log.info("***Join Guest and Agent Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Join Guest and Agent Starts here***");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.switchTo().newWindow(WindowType.TAB);

		log.info("Open new Tab window");
		System.out.println("Logs: Open new Tab window");

		if (createNewSession == 1) {
			Robot robot = new Robot();
			Toolkit.getDefaultToolkit().getSystemClipboard();

			log.info("Loading Guest URL");
			System.out.println("Logs: Loading Guest URL");

			robot.keyPress(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);

			robot.keyPress(KeyEvent.VK_A);
			Thread.sleep(1000);

			log.info("Key Pressed: Ctrl+A");
			System.out.println("Logs: Key Pressed: Crtl+A");

			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);

			robot.keyRelease(KeyEvent.VK_A);
			Thread.sleep(1000);

			log.info("Key Released: Ctrl+A");
			System.out.println("Logs: Key Released: Crtl+A");

			robot.keyPress(KeyEvent.VK_BACK_SPACE);
			Thread.sleep(1000);

			log.info("Key Pressed: Backspace");
			System.out.println("Logs: Key Pressed: Backspace");

			robot.keyRelease(KeyEvent.VK_BACK_SPACE);
			Thread.sleep(1000);

			log.info("Key Released: Backspace");
			System.out.println("Logs: Key Released: Backspace");

			robot.keyPress(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);

			robot.keyPress(KeyEvent.VK_V);
			Thread.sleep(1000);

			log.info("Key Pressed: Ctrl+V");
			System.out.println("Logs: Key Pressed: Crtl+V");

			robot.keyRelease(KeyEvent.VK_V);
			Thread.sleep(1000);

			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);

			log.info("Key Released: Ctrl+V");
			System.out.println("Logs: Key Released: Crtl+V");

			robot.keyPress(KeyEvent.VK_ENTER);
			Thread.sleep(1000);

			log.info("Key Pressed: Enter");
			System.out.println("Logs: Key Pressed: Enter");

			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(1000);

			log.info("Key Released: Enter");
			System.out.println("Logs: Key Released: Enter");

			Thread.sleep(60000);

		} else {
			driver.navigate().to(copyLinkToShare);

			log.info("Join as Guest");
			System.out.println("Logs: Join as Guest");

		}
		Thread.sleep(60000);

		log.info("***Join Guest and Agent Ends***");
		System.out.println("Logs: ***Join Guest and Agent Ends***");
	}

	@Test(priority = 8000)
	public void performTakePhotoFromVideoGuestSide_HomeScreen() throws InterruptedException {
		log.info("");
		log.info("***Perform Take Photo from Video Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Perform Take Photo from Video Starts here***");

		Thread.sleep(3000);
		ShowMePage showMePageO = new ShowMePage(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		System.out.println("Current session time: " + showMePageO.getSessionTimer().getText());
		if (showMePageO.getSessionTimer().getText() != "0") {
			showMeVideo();
			if (showMePageO.getShowMeShareYourVideoStopScreenShare().isDisplayed()) {
				showMePageO.getShowMeShareYourVideoStopScreenShareYesButton().click();

				log.info("Overide popup handled");
				System.out.println("Logs: Overide popup handled");
			}
			log.info("Video started");
			System.out.println("Logs: Video started");

			showMetakePhoto();
			showMeVideo();

			log.info("Video ended");
			System.out.println("Logs: Video ended");
		}
		log.info("***Perform Take Photo from Video Ends***");
		System.out.println("Logs: ***Perform Take Photo from Video Ends***");
	}

	@Test(priority = 10000)
	public void performTakePhotoFromScreenShareGuestSide_HomeScreen() throws InterruptedException {
		log.info("");
		log.info("***Perform Take Photo from ScreenShare Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Perform Take Photo from ScreenShare Starts here***");

		ShowMePage showMePageO = new ShowMePage(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		if (showMePageO.getSessionTimer().getText() != "0") {
			showMeScreenShare();
			if (showMePageO.getShowMeShareYourScreenStopVideoPopUp().isDisplayed()) {
				showMePageO.getShowMeShareYourScreenStopVideoPopUpYesButton().click();

				log.info("Overide popup handled");
				System.out.println("Logs: Overide popup handled");
			}
			if (showMePageO.getShowMeScreenShareIgnore().isDisplayed()) {
				showMePageO.getShowMeScreenShareIgnore().click();
			}
			log.info("ScreenShare started");
			System.out.println("Logs: ScreenShare started");

			showMetakePhoto();
			showMeScreenShare();

			log.info("ScreenShare ended");
			System.out.println("Logs: ScreenShare ended");
		}
		log.info("***Perform Take Photo from ScreenShare Ends***");
		System.out.println("Logs: ***Perform Take Photo from ScreenShare Ends***");
	}

	@Test(priority = 12000)
	public void performChat_HomeScreen() throws InterruptedException {
		log.info("");
		log.info("***Perform Chat Starts***");
		System.out.println();
		System.out.println("Logs: ***Perform Chat Starts***");

		Thread.sleep(4000);
		showMeChat();

		log.info("Chat sent");
		System.out.println("Logs: Chat sent");

		log.info("***Perform Chat Ends***");
		System.out.println("Logs: ***Perform Chat Ends***");
	}

	@Test(priority = 14000)
	public void performUploadPhotoFromDeviceGuestSide_HomeScreen()
			throws InterruptedException, AWTException, IOException {
		log.info("");
		log.info("***Perform Image Upload from Device starts here***");
		System.out.println();
		System.out.println("Logs: ***Perform Image Upload from Device starts here***");

		Thread.sleep(3000);
		ShowMePage showMePageO = new ShowMePage(driver);
		System.out.println("Current session time: " + showMePageO.getSessionTimer().getText());
		if (showMePageO.getSessionTimer().getText() != "0") {
			showMePageO.getShowMeUploadButton().click();
			Thread.sleep(2000);
			showMePageO.getShowMeUploadFromDeviceButton().click();
			Thread.sleep(2000);
			
			getUploadFile();
			getUploadPerformMarkUp();
			Thread.sleep(3000);
			//xpath issue...
			showMePageO.getShowMeUploadMarkUpUploadButton().click();
			new WebDriverWait(driver, Duration.ofMinutes(1)).until(ExpectedConditions.elementToBeClickable(
					By.xpath("//button[.//span[text()='Done']]")));
			showMePageO.getShowMeUploadMarkUpDoneButton().click();
		}
		log.info("***Perform Image Upload from Device ends***");
		System.out.println("Logs: ***Perform Image Upload from Device ends***");
	}

	@Test(priority = 16000)
	public void performUploadPhotoFromCameraGuestSide_HomeScreen() throws InterruptedException {
		log.info("");
		log.info("***Perform Image Upload from Camera starts***");
		System.out.println("");
		System.out.println("Logs: ***Perform Image Upload from Camera starts***");

		Thread.sleep(5000);
		ShowMePage showMePageO = new ShowMePage(driver);
		if (showMePageO.getSessionTimer().getText() != "0") {
			showMePageO.getShowMeUploadButton().click();

			log.info("Upload button clicked");
			System.out.println("Logs: Upload button clicked");

			showMePageO.getShowMeUploadFromCameraButton().click();

			log.info("Uploading from Camera");
			System.out.println("Logs: Uploading from Camera");

			Thread.sleep(3000);
			showMePageO.getShowMeUploadCameraImageButton().click();

			log.info("Image captured");
			System.out.println("Logs: Image captured");

			showMePageO.getShowMeUploadNextButton().click();
			getUploadPerformMarkUp();

			log.info("Markup performed");
			System.out.println("Logs: Markup performed");

			showMePageO.getShowMeUploadMarkUpUploadButton().click();
			new WebDriverWait(driver, Duration.ofMinutes(1)).until(ExpectedConditions.elementToBeClickable(
					By.xpath("//button[.//span[text()='Done']]")));
			showMePageO.getShowMeUploadMarkUpDoneButton().click();

			log.info("***Perform Image Upload from Camera ends***");
			System.out.println("Logs: ***Perform Image Upload from Camera ends***");
		}
	}

//	@Test(priority = 18000)
	public void performMarkUpFromVideo_HomeScreen() throws InterruptedException {
		log.info("");
		log.info("***Perform MarkUp from Video starts here***");
		System.out.println("");
		System.out.println("Logs: ***Perform MarkUp from Video starts here***");

		Thread.sleep(5000);
		ShowMePage showMePageO = new ShowMePage(driver);
		if (showMePageO.getSessionTimer().getText() != "0") {
			showMeVideo();
			if (showMePageO.getShowMeShareYourVideoStopScreenShare().isDisplayed()) {
				showMePageO.getShowMeShareYourVideoStopScreenShareYesButton().click();

				log.info("Overide popup handled");
				System.out.println("Logs: Overide popup handled");
			}
			log.info("Video Starts");
			System.out.println("Logs: Video Starts");

			ArrayList<String> sessionWindows = new ArrayList<String>(driver.getWindowHandles());
			driver.switchTo().window(sessionWindows.get(0));

			log.info("Window switched");
			System.out.println("Logs: Window switched");

			Thread.sleep(2000);
			getPerformMarkUp();

			log.info("Markup performed");
			System.out.println("Logs: Markup performed");

			showMePageO.getShowMeMarkUpDownload().click();

			log.info("Markup image downloaded");
			System.out.println("Logs: Markup image downloaded");

			showMePageO.getShowMeMarkUpDisconnect().click();

			log.info("Markup exited");
			System.out.println("Logs: Markup exited");

			driver.switchTo().window(sessionWindows.get(1));
		}
		log.info("***Perform MarkUp from Video Ends***");
		System.out.println("Logs: ***Perform MarkUp from Video Ends***");
	}

//	@Test(priority = 20000)
	public void performMarkUpFromScreenShare_HomeScreen() throws InterruptedException {
		log.info("");
		log.info("***Perform MarkUp from Screenshare starts here***");
		System.out.println("");
		System.out.println("Logs: ***Perform MarkUp from Screenshare starts here***");

		Thread.sleep(5000);
		ShowMePage showMePageO = new ShowMePage(driver);
		if (showMePageO.getSessionTimer().getText() != "0") {
			showMeScreenShare();
			if (showMePageO.getShowMeShareYourScreenStopVideoPopUp().isDisplayed()) {
				showMePageO.getShowMeShareYourScreenStopVideoPopUpYesButton().click();

				log.info("Overide popup handled");
				System.out.println("Logs: Overide popup handled");
			}
			log.info("Screenshare starts");
			System.out.println("Logs: Screenshare starts");

			ArrayList<String> sessionWindows = new ArrayList<String>(driver.getWindowHandles());
			driver.switchTo().window(sessionWindows.get(0));

			log.info("Window switched");
			System.out.println("Logs: Window switched");

			Thread.sleep(2000);
			getPerformMarkUp();

			log.info("Markup performed");
			System.out.println("Logs: Markup performed");

			// hs.getShowMeMarkUpDownload().click();

			log.info("Markup image downloaded");
			System.out.println("Logs: Markup image downloaded");

			showMePageO.getShowMeMarkUpDisconnect().click();

			log.info("Markup exited");
			System.out.println("Logs: Markup exited");

			driver.switchTo().window(sessionWindows.get(1));

			log.info("Window switched");
			System.out.println("Logs: Window switched");

			showMeScreenShare();
			log.info("Screenshare stopped");
			System.out.println("Logs: Screenshare stopped");
		}
		log.info("***Perform MarkUp from Screenshare Ends***");
		System.out.println("Logs: ***Perform MarkUp from Screenshare Ends***");
	}

	@Test(priority = 22000)
	public void disconnectSession_HomeScreen() throws InterruptedException {
		log.info("");
		log.info("***Disconnect Session Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Disconnect Session Starts here***");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ShowMePage showMePageO = new ShowMePage(driver);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement disconnectBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@data-testid='endCallBtn']")));
		// Use JS to click to bypass intercept issues
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", disconnectBtn);
		showMePageO.getShowMeDisconnectSession().click();

		log.info("Session disconnected");
		System.out.println("Logs: Session disconnected");
		
		 // Switch to parent window
	    ArrayList<String> sessionWindows = new ArrayList<>(driver.getWindowHandles());
	    driver.switchTo().window(sessionWindows.get(0));
	    
	    // Wait for home screen button to be ready before clicking
	    wait.until(ExpectedConditions.elementToBeClickable(showMePageO.getHomescreenButtonSessionEnd())).click();

	    // showMePageO.getHomescreenButtonSessionEnd().click();

		log.info("HomeScreen shown");
		log.info("***Disconnect Session Ends***");
		System.out.println("Logs: HomeScreen shown");
		System.out.println("Logs: ***Disconnect Session Ends***");
	}

	@AfterTest
	public void tearDown_HomeScreen() throws IOException {
		// click Home Sreen button...
		ShowMePage showMePage0 = new ShowMePage(driver);
		showMePage0.getHomescreenButtonAgent_AfterSessionEnd().click();
		logOutAgent();

		log.info("Logout Successful");
		System.out.println("Logs: Logout Successful");

		driver.quit();

		log.info("Window closed");
		System.out.println("Logs: Window closed");
		log.info("");
		log.info("***HomeScreen Ends here***");
		System.out.println("");
		System.out.println("Logs: ***HomeScreen Ends here***");
	}

	public void inviteGuestSMS() throws InterruptedException {
		ShowMePage showMePageO = new ShowMePage(driver);

		fetchGuestURL();
		Thread.sleep(10000);
		showMePageO.getInviteSmsTab().click();
		Thread.sleep(20000);
//		showMePageO.getSmsCountryDropDown().click();
//		Thread.sleep(30000);
//		
//		showMePageO.getSmsCountry().click();
		showMePageO.getSmsNumber().sendKeys(prop.getProperty("number"));
		showMePageO.getSmsInviteAndJoinButton().click();
		}

	private By getSmsCountry() {
		// TODO Auto-generated method stub
		return null;
	}

	public void inviteGuestWA() throws InterruptedException {
		ShowMePage showMePageO = new ShowMePage(driver);

		fetchGuestURL();
		showMePageO.getInviteWaTab().click();
		showMePageO.getWaCountryDropDown().click();
		showMePageO.getWaCountry().click();
		showMePageO.getWaNumber().sendKeys(prop.getProperty("number"));
		showMePageO.getWaInviteAndJoinButton().click();

	}

	public void inviteGuestEmail() throws InterruptedException {
		ShowMePage showMePageO = new ShowMePage(driver);

		fetchGuestURL();
		showMePageO.getInviteMoreTab().click();
		showMePageO.getInviteEmailTab().click();
		WebElement element = showMePageO.getEmailField();
		element.sendKeys(prop.getProperty("guestEmail"));
		Thread.sleep(2000);
		showMePageO.getEmailInviteAndJoinButton().click();

	}

	public void fetchGuestURL() throws InterruptedException {
		ShowMePage showMePageO = new ShowMePage(driver);
		Thread.sleep(2000);
		showMePageO.getInviteMoreTab().click();
		showMePageO.getInviteOtherTab().click();

		//copyInvitation = showMePageO.getInviteOtherTabCopyInvitation().getText();
//		copySessionCode = showMePageO.getInviteOtherTabCopySessionCode().getText();
//		copyLinkToShare = showMePageO.getInviteOtherTabCopyLinkToShare().getText();
		showMePageO.getInviteOtherTabCopyLinkToShare().click();
	}

	public void showMeVideo() throws InterruptedException {
		ShowMePage showMePageO = new ShowMePage(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		if (showMePageO.getSessionTimer().getText() != "0") {
			showMePageO.getShowMeVideoButton().click();
		}
		Thread.sleep(3000);

	}

	public void showMeScreenShare() throws InterruptedException {
		ShowMePage showMePageO = new ShowMePage(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		Thread.sleep(3000);
		if (showMePageO.getSessionTimer().getText() != "0") {
			showMePageO.getShowMeScreenShareButton().click();
		}
		Thread.sleep(3000);
	}

	public void showMetakePhoto() throws InterruptedException {
		ShowMePage showMePageO = new ShowMePage(driver);

		for (int iterator = 1; iterator <= random.nextInt(5) + 1; iterator++) {
			Thread.sleep(3000);
			showMePageO.getShowMeTakePhotoButton().click();

			log.info("Photo " + iterator + " taken");
			System.out.println("Logs: Photo " + iterator + " taken");

			Thread.sleep(6000);
		}
	}

	public void showMeChat() throws InterruptedException {
		ShowMePage showMePageO = new ShowMePage(driver);
		if (showMePageO.getShowMeChatButton().isDisplayed()) {
			Thread.sleep(3000);
			showMePageO.getShowMeChatButton().click();

			log.info("Clicked on Bottom toolbar Chat button");
			System.out.println("Logs: Clicked on Bottom toolbar Chat button");
		}

		else if (showMePageO.getShowMeChatButtonSmall().isDisplayed()) {
			Thread.sleep(3000);
			showMePageO.getShowMeChatButtonSmall().click();

			log.info("Clicked on Top Chat button of small screen");
			System.out.println("Logs: Clicked on Top Chat button of small screen");
		}
		Thread.sleep(3000);
		for (int iterator = 1; iterator <= random.nextInt(5) + 2; iterator++) {
			showMePageO.getShowMeChatTextBox().sendKeys(getAlphaNumericString(n));
			Thread.sleep(3000);

			log.info("Chat " + iterator + "sent");
			System.out.println("Logs: Chat " + iterator + " sent");

			showMePageO.getShowMeChatSendButton().click();
			Thread.sleep(3000);
		}
	}

	static String getAlphaNumericString(int n) {
		String AlphaNumericString = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "0123456789" + "abcdefghijklmnopqrstuvxyz"
				+ "``!@#$%^&*()_+-={}|[|];:'<>,.?/";
		StringBuilder stringBuilder = new StringBuilder(n);

		for (int iterator = 0; iterator < n; iterator++) {
			int index = (int) (AlphaNumericString.length() * Math.random());
			stringBuilder.append(AlphaNumericString.charAt(index));
		}
		return stringBuilder.toString();
	}

	public void getUploadFile() throws AWTException, InterruptedException, IOException {
		Robot robot = new Robot();
		StringSelection filePath = new StringSelection("C:\\Users\\LF-144\\OneDrive\\Logo.png");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePath, null);
		
		Thread.sleep(1000);

		robot.keyPress(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);

		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);

		log.info("Key Pressed: Ctrl+V");
		System.out.println("Logs: Key Pressed: Crtl+V");

		robot.keyRelease(KeyEvent.VK_V);
		Thread.sleep(1000);

		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);

		log.info("Key Released: Ctrl+V");
		System.out.println("Logs: Key Released: Crtl+V");

		robot.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);

		log.info("Key Pressed: Enter");
		System.out.println("Logs: Key Pressed: Enter");

		robot.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(3000);

		log.info("Key Released: Enter");
		System.out.println("Logs: Key Released: Enter");

		getScreenShotPath("3", driver);
	}

	public void getArrowMarkUp() throws InterruptedException {
		Thread.sleep(1000);
		ShowMePage showMePageO = new ShowMePage(driver);
		showMePageO.getShowMeMarkUpArrow().click();
		Thread.sleep(1000);
		Actions action = new Actions(driver);
		int x = random.nextInt(650) - 325;
		int y = random.nextInt(480) - 240;
		System.out.println("Arrow Coordinates= " + x + " ," + y);
		action.dragAndDropBy(showMePageO.getShowMeMarkUpImage(), x, y).build().perform();
		Thread.sleep(1000);
	}

	public void getRectMarkUp() throws InterruptedException {
		Thread.sleep(1000);
		ShowMePage showMePageO = new ShowMePage(driver);
		showMePageO.getShowMeMarkUpRect().click();
		Thread.sleep(1000);
		Actions action = new Actions(driver);
		int x = random.nextInt(650) - 325;
		int y = random.nextInt(480) - 240;
		System.out.println("Rect Coordinates= " + x + " ," + y);
		action.dragAndDropBy(showMePageO.getShowMeMarkUpImage(), x, y).build().perform();
		Thread.sleep(1000);
	}

	public void getPenMarkUp() throws InterruptedException {
		Thread.sleep(1000);
		ShowMePage showMePageO = new ShowMePage(driver);
		showMePageO.getShowMeMarkUpPen().click();
		Thread.sleep(1000);
		Actions action = new Actions(driver);
		int x = random.nextInt(650) - 325;
		int y = random.nextInt(480) - 240;
		System.out.println("Pen Coordinates= " + x + " ," + y);
		action.dragAndDropBy(showMePageO.getShowMeMarkUpImage(), x, y).click().build().perform();
		// action.clickAndHold(hs.getShowMeMarkUpImage()).moveByOffset(x, y)
		// .click().build().perform();
		// action.click().keyDown(Keys.SHIFT).dragAndDropBy(hs.getShowMeMarkUpImage(),
		// x, y).click().build().perform();
		Thread.sleep(1000);
	}

	public void getMaskMarkUp() throws InterruptedException {
		Thread.sleep(1000);
		ShowMePage showMePageO = new ShowMePage(driver);
		showMePageO.getShowMeMarkUpMask().click();
		Thread.sleep(1000);
		Actions action = new Actions(driver);
		int x = random.nextInt(650) - 325;
		int y = random.nextInt(480) - 240;
		System.out.println("Mask Coordinates= " + x + " ," + y);
		action.dragAndDropBy(showMePageO.getShowMeMarkUpImage(), x, y).build().perform();
		Thread.sleep(1000);
	}

	public void getTextMarkUp() throws InterruptedException {
		Thread.sleep(1000);
		ShowMePage showMePageO = new ShowMePage(driver);
		showMePageO.getShowMeMarkUpText().click();
		Thread.sleep(1000);
		Actions action = new Actions(driver);
		int x = random.nextInt(650) - 325;
		int y = random.nextInt(480) - 240;
		System.out.println("Text Coordinates= " + x + " ," + y);
		action.dragAndDropBy(showMePageO.getShowMeMarkUpImage(), x, y).sendKeys("testing this").build().perform();
		Thread.sleep(1000);
	}

	public void getPerformMarkUp() throws InterruptedException {
		ShowMePage showMePageO = new ShowMePage(driver);
		showMePageO.getShowMeMarkUpButton().click();
		Thread.sleep(5000);
		// new WebDriverWait(driver, Duration.ofSeconds(50))
		// .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='docbody']/div[2]")));

		getPenMarkUp();
		Thread.sleep(1000);
		showMePageO.getShowMeMarkUpDownload().click();
		Thread.sleep(1000);

		getMaskMarkUp();
		Thread.sleep(1000);
		showMePageO.getShowMeMarkUpDownload().click();
		Thread.sleep(1000);

		getArrowMarkUp();
		Thread.sleep(1000);
		showMePageO.getShowMeMarkUpDownload().click();
		Thread.sleep(1000);

		getRectMarkUp();
		Thread.sleep(1000);
		showMePageO.getShowMeMarkUpDownload().click();
		Thread.sleep(1000);

		getTextMarkUp();
		Thread.sleep(1000);
		showMePageO.getShowMeMarkUpDownload().click();
		Thread.sleep(1000);

	}

	public void getUploadArrowMarkUp() throws InterruptedException {
		Thread.sleep(1000);
		ShowMePage showMePageO = new ShowMePage(driver);
		showMePageO.getShowMeUploadMarkUpArrow().click();
		Thread.sleep(1000);
		Actions action = new Actions(driver);
		int x = random.nextInt(400) - 200;
		int y = random.nextInt(300) - 150;
		System.out.println("Arrow Coordinates= " + x + " ," + y);
		action.dragAndDropBy(showMePageO.getShowMeUploadMarkUpImage(), x, y).build().perform();
		Thread.sleep(1000);
	}

	public void getUploadRectMarkUp() throws InterruptedException {
		Thread.sleep(1000);
		ShowMePage showMePageO = new ShowMePage(driver);
		showMePageO.getShowMeUploadMarkUpRect().click();
		Thread.sleep(1000);
		Actions action = new Actions(driver);
		int x = random.nextInt(400) - 200;
		int y = random.nextInt(300) - 150;
		System.out.println("Rect Coordinates= " + x + " ," + y);
		action.dragAndDropBy(showMePageO.getShowMeUploadMarkUpImage(), x, y).build().perform();
		Thread.sleep(1000);
	}

	public void getUploadPenMarkUp() throws InterruptedException {
		Thread.sleep(1000);
		ShowMePage showMePageO = new ShowMePage(driver);
		showMePageO.getShowMeUploadMarkUpPen().click();
		Thread.sleep(1000);
		Actions action = new Actions(driver);
		int x = random.nextInt(400) - 200;
		int y = random.nextInt(300) - 150;
		System.out.println("Pen Coordinates= " + x + " ," + y);
		action.dragAndDropBy(showMePageO.getShowMeUploadMarkUpImage(), x, y).build().perform();
		Thread.sleep(1000);
	}

	public void getUploadMaskMarkUp() throws InterruptedException {
		Thread.sleep(1000);
		ShowMePage showMePageO = new ShowMePage(driver);
		showMePageO.getShowMeUploadMarkUpMask().click();
		Thread.sleep(1000);
		Actions action = new Actions(driver);
		int x = random.nextInt(400) - 200;
		int y = random.nextInt(300) - 150;
		System.out.println("Mask Coordinates= " + x + " ," + y);
		action.dragAndDropBy(showMePageO.getShowMeUploadMarkUpImage(), x, y).build().perform();
		Thread.sleep(1000);
	}

	public void getUploadTextMarkUp() throws InterruptedException {
		Thread.sleep(1000);
		ShowMePage showMePageO = new ShowMePage(driver);
		showMePageO.getShowMeUploadMarkUpText().click();
		Thread.sleep(1000);
		Actions action = new Actions(driver);
		int x = random.nextInt(400) - 200;
		int y = random.nextInt(300) - 150;
		System.out.println("Text Coordinates= " + x + " ," + y);
		action.dragAndDropBy(showMePageO.getShowMeUploadMarkUpImage(), x, y).sendKeys("testing this").build().perform();
		Thread.sleep(1000);
	}

	public void getUploadPerformMarkUp() throws InterruptedException {
		Thread.sleep(5000);
		// new WebDriverWait(driver, Duration.ofSeconds(50)).until(
		// ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='upload-image-markup']/div[3]/div")));
		getUploadMaskMarkUp();
		Thread.sleep(1000);
		getUploadArrowMarkUp();
		Thread.sleep(1000);
		getUploadRectMarkUp();
		Thread.sleep(1000);
		getUploadTextMarkUp();
		Thread.sleep(1000);
		getUploadPenMarkUp();
		Thread.sleep(1000);

	}

}