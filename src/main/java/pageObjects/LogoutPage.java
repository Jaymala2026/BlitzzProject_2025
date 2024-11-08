package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LogoutPage {

	public WebDriver driver;

	By moreMenu = By.className("kt-header__topbar-user");
	By languageMoreButton = By.xpath("//*[@id='dropdownMenu1']");
	By settingsMoreButton = By.xpath("//*[@id='languageContainer']/div/a[1]");
	By reportsMoreButton = By.xpath("//*[@id='languageContainer']/div/a[2]");
	By billingMoreButton = By.xpath("//*[@id='languageContainer']/div/a[3]");
	By logout = By.partialLinkText("Sign out");

	public LogoutPage(WebDriver driver) {
		// TODO Auto-generated constructor stub

		this.driver = driver;
	}

	public WebElement getMoreMenu() {
		return driver.findElement(moreMenu);
	}
	
	public WebElement getLanguageMoreButton() {
		return driver.findElement(languageMoreButton);
	}
	
	public WebElement getSettingsMoreButton() {
		return driver.findElement(settingsMoreButton);
	}
	
	public WebElement getReportsMoreButton() {
		return driver.findElement(reportsMoreButton);
	}
	
	public WebElement getBillingMoreButton() {
		return driver.findElement(billingMoreButton);
	}

	public WebElement getLogout() {
		return driver.findElement(logout);
	}

}