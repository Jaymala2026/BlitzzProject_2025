package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

	public WebDriver driver;
	
	By email = By.name("email");
	By password = By.name("password");
	By login = By.id("SignIn");
//	By nPSContainer = By.xpath("/html/body/div");
//	By nPSContainerCloseButton = By.id("closeNPS");

//	By email = By.name("emailid");
//	By password = By.name("password1");
//	By login = By.id("user_login");
//	By nPSContainer = By.xpath("/html/body/div");
//	By nPSContainerCloseButton = By.id("closeNPS");

	public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub

		this.driver = driver;
	}

	public WebElement getEmail() {
		return driver.findElement(email);
	}

	public WebElement getPassword() {
		return driver.findElement(password);
	}

	public WebElement getLogin() {
		return driver.findElement(login);
	}
	
//	public WebElement getNPSContainer() {
//		return driver.findElement(nPSContainer);
//	}
//	
//	public WebElement getNPSContainerCloseButton() {
//		return driver.findElement(nPSContainerCloseButton);
//	}

}