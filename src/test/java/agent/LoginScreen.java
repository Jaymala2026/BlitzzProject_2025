package agent;

import java.io.IOException;
import java.util.ArrayList;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import pageObjects.LoginScreenPage;
import pageObjects.SignUpPage;
import resources.base;

public class LoginScreen extends base {
	public WebDriver driver;
	public static Logger log = LogManager.getLogger(base.class.getName());
	String languageList[] = { "Deutsch\nDeutschland", "English\nAustralia", "English\nCanada",
			"English\nUnited Kingdom", "English\nUnited States", "Español\nArgentina", "Español\nEspaña",
			"Español\nMexico", "Français\nCanada", "Français\nFrance", "Italian\nItaly", "日本\nJapan",
			"Português\nBrasil", "Português\nPortugal", "中国人\nChina" };
	private static ArrayList<String> languageListVariable = new ArrayList<String>(20);

	@BeforeTest
	public void initialize_LoginScreen() throws IOException {
		log.info("");
		log.info("***Validate Login Page Title starts here***");
		System.out.println("");
		System.out.println("Logs: ***Validate Login Page Title starts here***");

		driver = initializeDriver();

		log.info("Driver is initialized");
		System.out.println("Logs: ***Driver is initialized***");

		driver.get(prop.getProperty("url"));

		log.info("Navigated to Login Page");
		System.out.println("Logs: Navigated to Login Page");

		driver.manage().window().maximize();

		log.info("Window maximized");
		System.out.println("Logs: Window maximized");
	}

	@Test(priority = 2000)
	public void validateLoginPageTitle_LoginScreen() throws IOException, InterruptedException {
		log.info("");
		log.info("***Validate Login Page Title***");
		System.out.println("");
		System.out.println("Logs: ***Validate Login Page Title***");

		Thread.sleep(3000);
		LoginScreenPage loginScreenPageO = new LoginScreenPage(driver);
		Assert.assertEquals(driver.getTitle(), "Login");

		log.info("Verification of Page Title as 'Login'");
		System.out.println("Logs: Verification of Page Title as 'Login'");

		System.out.println("Login frame title is " + loginScreenPageO.getTitle().getText());

		log.info("Printing Login frame title");
		System.out.println("Logs: Printing Login frame title");

		log.info("***Validate Login Page Title Ends***");
		System.out.println("Logs: ***Validate Login Page Title Ends***");
	}

	@Test(priority = 4000)
	public void validateLoginPageText_LoginScreen() throws IOException, InterruptedException {
		log.info("");
		log.info("***Validate Login Page Text***");
		System.out.println("");
		System.out.println("Logs: ***Validate Login Page Text***");

		Thread.sleep(3000);
		LoginScreenPage loginScreenPageO = new LoginScreenPage(driver);
		Assert.assertEquals(loginScreenPageO.getTitle().getText(), "Sign In");

		log.info("Verification of Login section Title as 'Sign In'");
		System.out.println("Logs: Verification of Login section Title as 'Sign In'");

		log.info("***Validate Login Page Text Ends***");
		System.out.println("Logs: ***Validate Login Page Text Ends***");

	}

	@Test(priority = 6000)
	public void validateNewAccount_LoginScreen() throws IOException {
		log.info("");
		log.info("***Validate New Account Login Page Text***");
		System.out.println("");
		System.out.println("Logs: ***Validate New Account Login Page Text***");

		LoginScreenPage loginScreenPageO = new LoginScreenPage(driver);
		Assert.assertEquals(loginScreenPageO.getNavBar().getText(), "Don't have an account yet? Sign up");

		log.info("Verification of New Account section Text as 'Don't have an account yet?  Sign up'");
		System.out.println("Logs: Verification of New Account section Text as 'Don't have an account yet? Sign up'");

		log.info("***Validate New Account Login Page Text Ends***");
		System.out.println("Logs: ***Validate New Account Login Page Text Ends***");

	}

	@Test(priority = 8000)
	public void validateLanguageIcon_LoginScreen() {
		log.info("");
		log.info("***Validate Language Icon starts here***");
		System.out.println("");
		System.out.println("Logs: ***Validate Language Icon starts here***");

		LoginScreenPage loginScreenPageO = new LoginScreenPage(driver);
		Assert.assertEquals(loginScreenPageO.getLanguageButton().getText(), "Language");

		log.info("Verification of Language icon completed");
		System.out.println("Verification of Language icon completed");

		log.info("***Validate Language Icon Ends***");
		System.out.println("Logs: ***Validate Language Icon Ends***");
	}

	@Test(priority = 10000)
	public void fetchAvailableLanguageList_LoginScreen() {
		log.info("");
		log.info("***Fetch available language list starts here***");
		System.out.println("");
		System.out.println("Logs: ***Fetch available language list starts here***");

		LoginScreenPage loginScreenPageO = new LoginScreenPage(driver);
		loginScreenPageO.getLanguageButton().click();

		System.out.println(loginScreenPageO.getLanguageAll().size());
		System.out.println("Below is the list of all available languages:");
		for (int i = 0; i < loginScreenPageO.getLanguageAll().size(); i++) {
			languageListVariable.add(loginScreenPageO.getLanguageAll().get(i).getText());
			System.out.println(languageListVariable.get(i) + "\n");
		}

		log.info("***Fetch available language list Ends***");
		System.out.println("Logs: ***Fetch available language list Ends***");
	}

	@Test(priority = 12000)
	public void compareLanguageList_LoginScreen() {
		log.info("");
		log.info("***Compare language list starts here***");
		System.out.println("");
		System.out.println("Logs: ***Compare language list starts here***");

		LoginScreenPage loginScreenPageO = new LoginScreenPage(driver);
		for (int i = 0; i < loginScreenPageO.getLanguageAll().size(); i++) {
			if ((languageListVariable.get(i)).equals(languageList[i])) {
				System.out.println("Language no " + (i + 1) + " matches and is correct");
			}
		}

		log.info("***Compare language list Ends***");
		System.out.println("Logs: ***Compare language list Ends***");
	}

	@Test(priority = 14000)
	public void validateSignInButton_LoginScreen() {
		log.info("");
		log.info("***Validate SignIn button starts here***");
		System.out.println("");
		System.out.println("Logs: ***Validate SignIn button starts here***");

		LoginPage loginPageO = new LoginPage(driver);
		Assert.assertEquals(loginPageO.getLogin().getText(), "Sign In");

		log.info("SignIn button validated");
		System.out.println("SignIn button validated");
		log.info("***Validate SignIn button Ends***");
		System.out.println("Logs: ***Validate SignIn button Ends***");
	}
	
	@Test(priority = 16000)
	public void validateSignUpURL_LoginScreen() throws InterruptedException {
		log.info("");
		log.info("***Validate SignUp URL starts here***");
		System.out.println("");
		System.out.println("Logs: ***Validate SignUp URL starts here***");

		SignUpPage signUpPageO = new SignUpPage(driver);
		
		signUpPageO.getSignUp().click();
		
		log.info("Navigated to SignUp flow");
		System.out.println("Navigated to SignUp flow");
		
		Thread.sleep(2000);
		Assert.assertTrue((driver.getCurrentUrl()).contains("/create_account"));

		log.info("URL validated");
		System.out.println("URL validated");
		
		driver.navigate().back();
		
		log.info("Navigated back to Login page");
		System.out.println("Navigated back to Login page");
		log.info("***Validate SignUp URL Ends***");
		System.out.println("Logs: ***Validate SignUp URL Ends***");
	}

	@Test(priority = 18000)
	public void validateForgotPasswordURL_LoginScreen() throws InterruptedException {
		log.info("");
		log.info("***Validate Forgot password URL starts here***");
		System.out.println("");
		System.out.println("Logs: ***Validate Forgot password URL starts here***");

		SignUpPage signUpPageO = new SignUpPage(driver);
		
		signUpPageO.getSignInForgotPassword().click();
		Thread.sleep(2000);
		log.info("Navigated to forgot password flow");
		System.out.println("Navigated to forgot password flow");
		
		
		Assert.assertTrue(signUpPageO.getForgotPasswordResetPopUp().isDisplayed());
		Thread.sleep(2000);
		log.info("Forgot password popUp validated");
		System.out.println("Forgot password popUp validated");	
		//driver.navigate().back();
		signUpPageO.getForgotPasswordResetPopUpCloseButton().click();
		
		log.info("Navigated back to Login page");
		System.out.println("Navigated back to Login page");
		log.info("***Validate Forgot password URL Ends***");
		System.out.println("Logs: ***Validate Forgot password URL Ends***");
	}
	
	@Test(priority = 20000)
	public void validateSignInLink_LoginScreen() throws IOException, InterruptedException {
		log.info("");
		log.info("***Validate SignIn link starts here***");
		System.out.println("");
		System.out.println("Logs: ***Validate SignIn link starts here***");

		logInAgent();
		Thread.sleep(4000);
		Assert.assertEquals(driver.getTitle(), "Session History | Blitzz");
		
		log.info("SignIn link validated and logged IN");
		System.out.println("SignIn link validated and logged IN");
		
		logOutAgent();
		
		log.info("SignOut successfull");
		System.out.println("SignOut successfull");
		log.info("***Validate SignIn link Ends***");
		System.out.println("Logs: ***Validate SignIn link Ends***");
	}

	
	@AfterTest
	public void teardown_LoginScreen() {
		driver.quit();

		log.info("Window closed");
		System.out.println("Logs: Window closed");
	}

}