package signUp;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pageObjects.SignUpPage;
import pageObjects.ShowMePage;
import resources.base;

public class SelfSignUpFlow extends base {
	public WebDriver driver;
	public static Logger log = LogManager.getLogger(base.class.getName());
	String email, emailFinal, header;
	public String iT;
	String[] emailSplit;
	static int n = new Random().nextInt(50);

	@BeforeTest
	public void initialize_SelfSignUpFlow() throws IOException {
		log.info("");
		log.info("***SelfSignUpFlow starts here***");
		System.out.println("");
		System.out.println("Logs: ***SelfSignUpFlow starts here***");

		driver = initializeDriver();

		log.info("Driver is initialized");
		System.out.println("Logs: ***Driver is initialized***");

		driver.get(prop.getProperty("url"));

		log.info("Navigated to homepage");
		System.out.println("Logs: Navigated to homepage");

		driver.manage().window().maximize();

		log.info("Window maximized");
		System.out.println("Logs: Window maximized");
	}

	@Test(priority = 1)
	public void signUpFlow_SelfSignUpFlow() throws InterruptedException {
		log.info("");
		log.info("***Sign Up Flow Session***");
		System.out.println("");
		System.out.println("Logs: ***Sign Up Flow***");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		SignUpPage signUpPageO = new SignUpPage(driver);

		signUpPageO.getSignUp().click();

		log.info("Clicked on SignUp");
		System.out.println("Logs: Clicked on SignUp");

		Thread.sleep(3000);

		email = prop.getProperty("guestEmail1");

		log.info("Fetching Self SignUp email");
		System.out.println("Logs: Fetching Self SignUp email");

		emailFinal = email;

		int i = 100;

		do {
			signUpPageO.getSignUpEmail().clear();

			log.info("Clearing Email field");
			System.out.println("Logs: Fetching Self SignUp email");

			signUpPageO.getSignUpEmail().sendKeys(emailFinal);
			
			System.out.println("***" + emailFinal +"***");

			log.info("Typing email");
			System.out.println("Logs: Typing email");

			signUpPageO.getSignUpEmailSubmit().click();

			log.info("Clicked SignUp");
			System.out.println("Logs: Clicked SignUp");

			Thread.sleep(2000);
			header = signUpPageO.getSignUpEmailInvalidHeader().getText();
			
			System.out.println("***" + header + "***");

			log.info("Fetching header text");
			System.out.println("Logs: Fetching header text");

			switch (header) {
			// Case for Invalid email/ID
			case "Invalid Email or User ID":
				signUpPageO.getSignUpEmailInvalidHeaderDismissButton().click();
				emailSplit = email.split("@");
				emailFinal = emailSplit[0] + "+" + i + "@" + emailSplit[1];
				i++;

				log.info("Header text is 'Invalid Email or User ID'");
				System.out.println("Logs: Header text is 'Invalid Email or User ID'");

				break;

			// Case for Existing user
			case "Already registered":
				signUpPageO.getSignUpEmailAlreadyRegisteredContinueButton().click();

				log.info("Header text is 'Already registered'");
				System.out.println("Header text is 'Already registered'");

				break;

			// Case for invited user
			default:
				signUpPageO.getSignUpEmailFirstName().sendKeys(prop.getProperty("firstName"));
				signUpPageO.getSignUpEmailLastName().sendKeys(prop.getProperty("lastName1"));
				signUpPageO.getSignUpEmailPassword().sendKeys(prop.getProperty("newPassword"));
				signUpPageO.getSignUpEmailContinueButton().click();

				log.info("Enters details for valid user");
				System.out.println("Logs: Enters details for valid user");

				break;

			}

		} while (signUpPageO.getSignUpEmailInvalidHeader().isDisplayed());
	}

	@Test(priority = 2)
	public void createSession_SelfSignUpFlow() throws IOException, InterruptedException {
		log.info("");
		log.info("***Create Session***");
		System.out.println("");
		System.out.println("Logs: ***Create Session***");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ShowMePage homeScreenPageO = new ShowMePage(driver);

		homeScreenPageO.getNewSessionButton().click();

		log.info("New Session button clicked");
		System.out.println("Logs: New Session button clicked");

		homeScreenPageO.getReferenceField().sendKeys(SelfSignUpFlow.getAlphaNumericString(n));

		log.info("Reference added");
		System.out.println("Logs: Reference added");

		Thread.sleep(2000);
		homeScreenPageO.getEnterSessionDetailsNextButton().click();

		log.info("New session created Successfully");
		log.info("Invite pop-up shown");
		System.out.println("Logs: New session created Successfully");
		System.out.println("Logs: Invite pop-up shown");

	}

	@Test(priority = 3)
	public void invite_SelfSignUpFlow() throws InterruptedException {
		log.info("");
		log.info("***Invite Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Invite Starts here***");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		iT = prop.getProperty("inviteType1");

		switch (iT) {
		case "sms":
			inviteGuestSMS();
			log.info("Invited via SMS");
			System.out.println("Logs: Invited via SMS");
			break;

		case "wa":
			inviteGuestWA();
			log.info("Invited via WhatsApp");
			System.out.println("Logs: Invited via WhatsApp");
			break;

		case "email":
			inviteGuestEmail();
			log.info("Invited via Email");
			System.out.println("Logs: Invited via Email");
			break;
		}
		log.info("***Invite Ends***");
		System.out.println("Logs: ***Invite Ends***");
	}

	@Test(priority = 4)
	public void disconnectSession_SelfSignUpFlow() throws InterruptedException {
		log.info("");
		log.info("***Disconnect Session Starts here***");
		System.out.println("");
		System.out.println("Logs: ***Disconnect Session Starts here***");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(60000);
		ShowMePage homeScreenPageO = new ShowMePage(driver);
		homeScreenPageO.getShowMeDisconnectSession().click();

		log.info("Session disconnected");
		System.out.println("Logs: Session disconnected");

		homeScreenPageO.getHomescreenButtonSessionEnd().click();

		log.info("HomeScreen shown");
		log.info("***Disconnect Session Ends***");
		System.out.println("Logs: HomeScreen shown");
		System.out.println("Logs: ***Disconnect Session Ends***");
	}

	@AfterTest
	public void tearDown_SelfSignUpFlow() throws IOException {
		logOutAgent();

		log.info("Logout Successful");
		System.out.println("Logs: Logout Successful");

		driver.quit();

		log.info("Window closed");
		System.out.println("Logs: Window closed");
		log.info("");
		log.info("***SelfSignUpFlow Ends here***");
		System.out.println("");
		System.out.println("Logs: ***SelfSignUpFlow Ends here***");
	}

	public void inviteGuestSMS() {
		ShowMePage homeScreenPageO = new ShowMePage(driver);

		homeScreenPageO.getInviteSmsTab().click();
		homeScreenPageO.getSmsCountryDropDown().click();
		homeScreenPageO.getSmsCountry().click();
		homeScreenPageO.getSmsNumber().sendKeys(prop.getProperty("number"));
		homeScreenPageO.getSmsInviteAndJoinButton().click();
		// hs.getInvitePopUpCloseButton().click();

	}

	public void inviteGuestWA() {
		ShowMePage homeScreenPageO = new ShowMePage(driver);

		homeScreenPageO.getInviteWaTab().click();
		homeScreenPageO.getWaCountryDropDown().click();
		homeScreenPageO.getWaCountry().click();
		homeScreenPageO.getWaNumber().sendKeys(prop.getProperty("number"));
		homeScreenPageO.getWaInviteAndJoinButton().click();
		// hs.getInvitePopUpCloseButton().click();

	}

	public void inviteGuestEmail() throws InterruptedException {
		ShowMePage homeScreenPageO = new ShowMePage(driver);

		homeScreenPageO.getInviteMoreTab().click();
		homeScreenPageO.getInviteEmailTab().click();
		homeScreenPageO.getEmailField().sendKeys(prop.getProperty("guestEmail"));
		Thread.sleep(2000);
		homeScreenPageO.getEmailInviteAndJoinButton().click();
		// hs.getInvitePopUpCloseButton().click();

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

}