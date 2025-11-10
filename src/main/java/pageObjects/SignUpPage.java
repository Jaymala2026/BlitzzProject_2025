package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SignUpPage {
	public WebDriver driver;

//	By signUp = By.cssSelector("a[href*='create_account']");
//	By signUpEmail = By.xpath("//input[@placeholder='Enter your work email or userid']");
//	By signUpEmailSubmit = By.xpath("/html/body/div[6]/div[2]/div[1]/div/div/div/div/form/div[3]/button");
//	By signUpEmailInvalidHeader = By.id("exampleModalLongTitle");
//	By signUpEmailInvalidHeaderDismissButton = By
//			.xpath("//*[@id='kt_modal_verify_account']/div/div/div[3]/button/span");
//	By signUpEmailAlreadyRegisteredContinueButton = By
//			.xpath("/html/body/div[6]/div[2]/div[2]/div/div/div[3]/button[2]");
//
//	By signUpEmailFirstName = By.name("firstname");
//	By signUpEmailLastName = By.name("lastname");
//	By signUpEmailPassword = By.name("password");
//	By signUpEmailContinueButton = By.xpath("//div[@class='kt-login__container']/form/div[8]/button[2]");
//	
//	By signInForgotPassword = By.xpath("//*[@id='kt_login']/div/div/div/form/div[5]/a/span");
//	By forgotPasswordResetPopUp = By.xpath("//*[@id='kt_modal_login']/div/div");
	//*[@id="kt_modal_login"]/div/div
//	By forgotPasswordResetPopUpCloseButton = By.xpath("//*[@id='kt_modal_login']/div/div/form/div[2]/button[1]");
//	By forgotPasswordResetPopUpSendButton = By.xpath("//*[@id='kt_modal_login']/div/div/form/div[2]/button[2]");

	
	By signUp = By.xpath("//a[text()='Sign up']");			//changed
	By signUpEmail = By.xpath("//input[@placeholder='Enter your work email or userid']");
	By signUpEmailSubmit = By.xpath("//*[@id=\"root\"]/div[2]/div[2]/div/div/form/div[3]/div");
	By signUpEmailInvalidHeader = By.xpath("//h5[normalize-space()='Invalid Email or User ID']");
	By signUpEmailInvalidHeaderDismissButton = By
			.xpath("//button[normalize-space()='Dismiss']");
	By signUpEmailAlreadyRegisteredContinueButton = By
			.xpath("/html/body/div[6]/div[2]/div[2]/div/div/div[3]/button[2]");

	By signUpEmailFirstName = By.name("firstname");
	By signUpEmailLastName = By.name("lastname");
	By signUpEmailPassword = By.name("password");
	By signUpEmailContinueButton = By.xpath("//div[@class='kt-login__container']/form/div[8]/button[2]");
	
	By signInForgotPassword = By.xpath("//*[text()='Forgot password?']");
	By forgotPasswordResetPopUp = By.xpath("//div[@class='modal-content']");
	By forgotPasswordResetPopUpCloseButton = By.xpath("//button[normalize-space()='Close']");
	//By forgotPasswordResetPopUpSendButton = By.xpath("//div[@class='modal-footer']//div[2]");

	public SignUpPage(WebDriver driver) {
		// TODO Auto-generated constructor stub

		this.driver = driver;
	}

	public WebElement getSignUp() {
		return driver.findElement(signUp);
	}

	public WebElement getSignUpEmail() {
		return driver.findElement(signUpEmail);
	}

	public WebElement getSignUpEmailSubmit() {
		return driver.findElement(signUpEmailSubmit);
	}

	public WebElement getSignUpEmailInvalidHeader() {
		return driver.findElement(signUpEmailInvalidHeader);
	}

	public WebElement getSignUpEmailInvalidHeaderDismissButton() {
		return driver.findElement(signUpEmailInvalidHeaderDismissButton);
	}

	public WebElement getSignUpEmailAlreadyRegisteredContinueButton() {
		return driver.findElement(signUpEmailAlreadyRegisteredContinueButton);
	}

	public WebElement getSignUpEmailFirstName() {
		return driver.findElement(signUpEmailFirstName);
	}

	public WebElement getSignUpEmailLastName() {
		return driver.findElement(signUpEmailLastName);
	}

	public WebElement getSignUpEmailPassword() {
		return driver.findElement(signUpEmailPassword);
	}

	public WebElement getSignUpEmailContinueButton() {
		return driver.findElement(signUpEmailContinueButton);
	}
	
	public WebElement getSignInForgotPassword() {
		return driver.findElement(signInForgotPassword);
	}
	
	public WebElement getForgotPasswordResetPopUp() {
		return driver.findElement(forgotPasswordResetPopUp);
	}
	
	public WebElement getForgotPasswordResetPopUpCloseButton() {
		return driver.findElement(forgotPasswordResetPopUpCloseButton);
	}
	
//	public WebElement getForgotPasswordResetPopUpSendButton() {
//		return driver.findElement(forgotPasswordResetPopUpSendButton);
//	}

}