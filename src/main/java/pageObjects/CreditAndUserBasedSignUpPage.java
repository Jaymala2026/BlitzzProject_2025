package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CreditAndUserBasedSignUpPage {
	public WebDriver driver;

//	By startFreeTrialEmail = By.id("email");
//	By startFreeTrialEmailContinueButton = By.xpath("//div[@class='new-signup-white-box']/div[2]/form/div[2]/button");
//	By mailinatorIDSearchField = By.id("inbox_field");
//	By mailinatorIDEmailsReceived = By.xpath("//tr[@ng-repeat='email in emails']");
//	By codeEnterBox = By.id("1");
//	By firstName = By.name("firstname");
//	By lastName = By.name("lastname");
//	By password = By.name("upassword");
//	By tncCheckBox = By.xpath("/html/body/div[6]/div[2]/div/div/div[2]/form/div/div[4]/label/span[1]");
//	// By tncCheckBox = By.name("termscheckbox");
//	By userInfoCompleteButton = By.xpath("/html/body/div[6]/div[2]/div/div/div[2]/form/div/div[5]/button");
//	By companyName = By.name("companyname");
//	By noOfInspections = By.name("noInspections");
//	// By noOfEmployees = By.name("noEmployees");
//	// By noOfEmployees =
//	// By.xpath("/html/body/div[6]/div[2]/div/div/div[2]/form/div[1]/div[1]/div[1]/div[2]/div/input");
//	By noOfEmployees = By.xpath("//input[@ng-model='$parent.noEmployees']");
//	By domainURL = By.name("userCompany");
//	By createMyAccount = By.xpath("/html/body/div[6]/div[2]/div/div/div[2]/form/div[1]/div[2]/button");
//	By skipSendInvitation = By.className("flow-signin-btn");
//	By closeViewTutorial = By.xpath("//*[@id='first-welcome-modal']/div/div/div[1]/button");
//	// By closeViewtutorial = By.className("close");
//	
//	By accountSuccessfullyCreatedBackToLoginButton = By.xpath("/html/body/div[6]/div[2]/div[2]/div/div/div[2]/div[1]");
//	By accountSuccessfullyCreatedContactUsButton = By.xpath("/html/body/div[6]/div[2]/div[2]/div/div/div[2]/div[2]");
//	
	By startFreeTrialEmail = By.id("email");
	By startFreeTrialEmailContinueButton = By.xpath("//*[@id=\"root\"]/div[2]/div[2]/div/div/div[2]/div/form/div[2]/div");
	By mailinatorIDSearchField = By.id("inbox_field");
	By mailinatorIDEmailsReceived = By.xpath("//tr[@ng-repeat='email in emails']");
	By codeEnterBox = By.id("//div[@class='otp-frm']");
	By firstName = By.name("firstname");
	By lastName = By.name("lastname");
	By password = By.name("upassword");
	By tncCheckBox = By.xpath("/html/body/div[6]/div[2]/div/div/div[2]/form/div/div[4]/label/span[1]");
	// By tncCheckBox = By.name("termscheckbox");
	By userInfoCompleteButton = By.xpath("/html/body/div[6]/div[2]/div/div/div[2]/form/div/div[5]/button");
	By companyName = By.name("companyname");
	By noOfInspections = By.name("noInspections");
	// By noOfEmployees = By.name("noEmployees");
	// By noOfEmployees =
	// By.xpath("/html/body/div[6]/div[2]/div/div/div[2]/form/div[1]/div[1]/div[1]/div[2]/div/input");
	By noOfEmployees = By.xpath("//input[@ng-model='$parent.noEmployees']");
	By domainURL = By.name("userCompany");
	By createMyAccount = By.xpath("/html/body/div[6]/div[2]/div/div/div[2]/form/div[1]/div[2]/button");
	By skipSendInvitation = By.className("flow-signin-btn");
	By closeViewTutorial = By.xpath("//*[@id='first-welcome-modal']/div/div/div[1]/button");
	// By closeViewtutorial = By.className("close");
	
	By accountSuccessfullyCreatedBackToLoginButton = By.xpath("/html/body/div[6]/div[2]/div[2]/div/div/div[2]/div[1]");
	By accountSuccessfullyCreatedContactUsButton = By.xpath("/html/body/div[6]/div[2]/div[2]/div/div/div[2]/div[2]");

	public CreditAndUserBasedSignUpPage(WebDriver driver) { // TODO Auto-generated constructor stub

		this.driver = driver;
	}

	public WebElement getStartFreeTrialEmail() {
		return driver.findElement(startFreeTrialEmail);
	}

	public WebElement getStartFreeTrialEmailContinueButton() {
		return driver.findElement(startFreeTrialEmailContinueButton);
	}

	public WebElement getMailinatorIDSearchField() {
		return driver.findElement(mailinatorIDSearchField);
	}

	public List<WebElement> getMailinatorIDEmailsReceived() {
		return driver.findElements(mailinatorIDEmailsReceived);
	}

	public WebElement getCodeEnterBox() {
		return driver.findElement(codeEnterBox);
	}

	public WebElement getFirstName() {
		return driver.findElement(firstName);
	}

	public WebElement getLastName() {
		return driver.findElement(lastName);
	}

	public WebElement getPassword() {
		return driver.findElement(password);
	}

	public WebElement getTncCheckBox() {
		return driver.findElement(tncCheckBox);
	}

	public WebElement getUserInfoCompleteButton() {
		return driver.findElement(userInfoCompleteButton);
	}

	public WebElement getCompanyName() {
		return driver.findElement(companyName);
	}

	public WebElement getNoOfInspections() {
		return driver.findElement(noOfInspections);
	}

	public WebElement getNoOfEmployees() {
		return driver.findElement(noOfEmployees);
	}

	public WebElement getDomainURL() {
		return driver.findElement(domainURL);
	}

	public WebElement getCreateMyAccount() {
		return driver.findElement(createMyAccount);
	}

	public WebElement getSkipSendInvitation() {
		return driver.findElement(skipSendInvitation);
	}

	public WebElement getCloseViewTutorial() {
		return driver.findElement(closeViewTutorial);
	}
	
	public WebElement getAccountSuccessfullyCreatedBackToLoginButton() {
		return driver.findElement(accountSuccessfullyCreatedBackToLoginButton);
	}
	
	public WebElement getAccountSuccessfullyCreatedContactUsButton() {
		return driver.findElement(accountSuccessfullyCreatedContactUsButton);
	}

}