package signUp;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pageObjects.CreditAndUserBasedSignUpPage;
import pageObjects.ShowMePage;
import resources.base;

public class CreditAndUserBased extends base {

	public WebDriver driver;
	public static Logger log = LogManager.getLogger(base.class.getName());
	String sampleEmail;
	public String iT;
	String sampleEmailSplit[], textSplit[], textFinalSplit[];
	String element, code;
	Random random = new Random();
	static int n = new Random().nextInt(50);

	@BeforeTest
	public void initialize_CreditAndUserBased() throws IOException {
		log.info("");
		log.info("***Credit And User Based starts here***");
		System.out.println("");
		System.out.println("Logs: ***Credit And User Based starts here***");

		driver = initializeDriver();

		log.info("***Driver is initialized***");
		System.out.println("Logs: ***Driver is initialized***");

		driver.get(prop.getProperty("selfSignUpUrl").concat(prop.getProperty("creditOrUser")));

		log.info("Navigated to Self SignUp page");
		System.out.println("Logs: Navigated to Self SignUp page");

		driver.manage().window().maximize();

		log.info("Window maximized");
		System.out.println("Logs: Window maximized");
		log.info("***Driver initialization ends***");
		System.out.println("Logs: ***Driver initialization ends***");
	}

	@Test(priority = 1)
	public void createCreditBasedSignUpFlow_CreditAndUserBased() throws InterruptedException {
		log.info("");
		log.info("***Credit based Sign Up flow***");
		System.out.println("");
		System.out.println("Logs: ***Credit based Sign Up flow***");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		CreditAndUserBasedSignUpPage creditAndUserBasedSignUpPageO = new CreditAndUserBasedSignUpPage(driver);

		sampleEmail = prop.getProperty("sampleEmailAddress");
		sampleEmailSplit = sampleEmail.split("@mailinator.com");
		creditAndUserBasedSignUpPageO.getStartFreeTrialEmail().sendKeys(sampleEmail);
		creditAndUserBasedSignUpPageO.getStartFreeTrialEmailContinueButton().click();

		log.info("Email entered and navigated to confirmation code screen");
		System.out.println("Logs: Email entered and navigated to confirmation code screen");

		driver.switchTo().newWindow(WindowType.TAB);
		driver.navigate().to(prop.getProperty("mailinatorURL"));
		creditAndUserBasedSignUpPageO.getMailinatorIDSearchField().clear();
		creditAndUserBasedSignUpPageO.getMailinatorIDSearchField().sendKeys(sampleEmailSplit[0]);
		Thread.sleep(3000);
		creditAndUserBasedSignUpPageO.getMailinatorIDSearchField().sendKeys(Keys.ENTER);
		Thread.sleep(7000);

		log.info("Confirmation code generated");
		System.out.println("Logs: Confirmation code generated");

		List<WebElement> blitzzEmailElements = creditAndUserBasedSignUpPageO.getMailinatorIDEmailsReceived();
		System.out.println("enter the for condition");
		for (int i = 0; i < blitzzEmailElements.size(); i++) {
			if (blitzzEmailElements.get(i).getText().contains("Blitzz")) {
				element = blitzzEmailElements.get(i).getText();
				
				textSplit = element.split("Blitzz Blitzz confirmation code ");
				textFinalSplit = textSplit[1].split(" ");

				code = textFinalSplit[0];
				i = blitzzEmailElements.size();
				System.out.println("code print" + code);
				}

		}

		log.info("Confirmation code fetched");
		System.out.println("Logs: Confirmation code fetched");

		ArrayList<String> windows = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(windows.get(0));
		Thread.sleep(2000);
		creditAndUserBasedSignUpPageO.getCodeEnterBox().sendKeys(code);
		Thread.sleep(5000);

		log.info("Confirmation code entered");
		System.out.println("Logs: Confirmation code entered");

		creditAndUserBasedSignUpPageO.getFirstName().sendKeys(prop.getProperty("firstName"));
		creditAndUserBasedSignUpPageO.getLastName().sendKeys(prop.getProperty("lastName"));
		creditAndUserBasedSignUpPageO.getPassword().sendKeys(prop.getProperty("newPassword"));
		creditAndUserBasedSignUpPageO.getTncCheckBox().click();
		creditAndUserBasedSignUpPageO.getUserInfoCompleteButton().click();

		log.info("User info details entered");
		System.out.println("Logs: User info details entered");

		Thread.sleep(4000);

		creditAndUserBasedSignUpPageO.getCompanyName().sendKeys(prop.getProperty("companyName"));
		creditAndUserBasedSignUpPageO.getCompanyName().sendKeys(Keys.TAB, String.valueOf(random.nextInt(1000)));

		log.info("Company info details entered");
		System.out.println("Logs: Company info details entered");

		/*
		 * if(prop.getProperty("creditOrUser")=="1") {
		 * System.out.println("I am inside if loop");
		 * ss.getNoOfEmployees().sendKeys(prop.getProperty("noOfInspections"));
		 * System.out.println("I am going out of if loop"); } else {
		 * ss.getNoOfInspections().sendKeys(prop.getProperty("noOfInspections")); }
		 */
		Thread.sleep(2000);
		//System.out.println(creditAndUserBasedSignUpPageO.getDomainURL().getText() + ".blitzz.app");
		creditAndUserBasedSignUpPageO.getCreateMyAccount().click();
		Thread.sleep(2000);

		//creditAndUserBasedSignUpPageO.getSkipSendInvitation().click();
		//Thread.sleep(4000);

		//log.info("Invitation skipped");
		//System.out.println("Logs: Invitation skipped");

		//creditAndUserBasedSignUpPageO.getCloseViewTutorial().click();
		//Thread.sleep(2000);

		creditAndUserBasedSignUpPageO.getAccountSuccessfullyCreatedBackToLoginButton().click();
		
		log.info("***Credit based Sign Up flow Ends***");
		System.out.println("Logs: ***Credit based Sign Up flow Ends***");
	}

	//Removing this test case as per the changes in application
	//@Test(priority = 2)
	public void createSession_CreditAndUserBased() throws IOException, InterruptedException {
		log.info("");
		log.info("***Create Session***");
		System.out.println("");
		System.out.println("Logs: ***Create Session***");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ShowMePage homeScreenPageO = new ShowMePage(driver);

		homeScreenPageO.getNewSessionButton().click();

		log.info("New Session button clicked");
		System.out.println("Logs: New Session button clicked");

		homeScreenPageO.getReferenceField().sendKeys(CreditAndUserBased.getAlphaNumericString(n));

		log.info("Reference added");
		System.out.println("Logs: Reference added");

		homeScreenPageO.getEnterSessionDetailsNextButton().click();

		log.info("New session created Successfully");
		log.info("Invite pop-up shown");
		System.out.println("Logs: New session created Successfully");
		System.out.println("Logs: Invite pop-up shown");
	}

	//Removing this test case as per the changes in application
	//@Test(priority = 3)
	public void invite_CreditAndUserBased() throws InterruptedException {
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

	@AfterTest
	public void tearDown_CreditAndUserBased() throws IOException {
		//logOutAgent();
		//Removing this test case as per the changes in application

		log.info("Logout Successful");
		System.out.println("Logs: Logout Successful");

		driver.quit();

		log.info("Window closed");
		System.out.println("Logs: Window closed");
		log.info("");
		log.info("***Credit And User Based Ends here***");
		System.out.println("");
		System.out.println("Logs: ***Credit And User Based Ends here***");
	}

	public void inviteGuestSMS() {
		ShowMePage homeScreenPageO = new ShowMePage(driver);

		homeScreenPageO.getInviteSmsTab().click();
		homeScreenPageO.getSmsCountryDropDown().click();
		homeScreenPageO.getSmsCountry().click();
		homeScreenPageO.getSmsNumber().sendKeys(prop.getProperty("number"));
		homeScreenPageO.getSmsSendLink().click();

	}

	public void inviteGuestWA() {
		ShowMePage homeScreenPageO = new ShowMePage(driver);

		homeScreenPageO.getInviteWaTab().click();
		homeScreenPageO.getWaCountryDropDown().click();
		homeScreenPageO.getWaCountry().click();
		homeScreenPageO.getWaNumber().sendKeys(prop.getProperty("number"));
		homeScreenPageO.getWaSendLink().click();

	}

	public void inviteGuestEmail() throws InterruptedException {
		ShowMePage homeScreenPageO = new ShowMePage(driver);

		homeScreenPageO.getInviteMoreTab().click();
		homeScreenPageO.getInviteEmailTab().click();
		homeScreenPageO.getEmailField().sendKeys(prop.getProperty("guestEmail"));
		homeScreenPageO.getEmailField().sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		homeScreenPageO.getEmailSendLink().click();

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
