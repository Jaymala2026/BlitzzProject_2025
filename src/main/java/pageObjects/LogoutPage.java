package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LogoutPage {

	public WebDriver driver;

//	By moreMenu = By.className("kt-header__topbar-user");
//	By languageMoreButton = By.xpath("//*[@id='dropdownMenu1']");
//	By settingsMoreButton = By.xpath("//*[@id='languageContainer']/div/a[1]");
//	By reportsMoreButton = By.xpath("//*[@id='languageContainer']/div/a[2]");
//	By billingMoreButton = By.xpath("//*[@id='languageContainer']/div/a[3]");
//	By logout = By.partialLinkText("Sign out");
	
//	By languageMoreButton = By.id("dropdownMenuButton1");
//	By settingsMoreButton = By.xpath("//*[@id=\"root\"]/div[2]/div[2]/div[2]/div/div/div/ul/li[2]/a/div/span[2]");
//	By reportsMoreButton = By.xpath("//*[@id=\"root\"]/div[2]/div[2]/div[2]/div/div/div/ul/li[3]/a/div/span[2]");
//	By billingMoreButton = By.xpath("//*[@id=\"root\"]/div[2]/div[2]/div[2]/div/div/div/ul/li[4]/a/div");
//	By logout = By.xpath("//span[normalize-space()='Sign out']");
	
	By moreMenu = By.xpath("//div[@class='dropdown']");
	By languageMoreButton = By.xpath("//div[text()=\"Language\"]");
	By settingsMoreButton = By.xpath("//span[text()=\"Settings\"]");
	By reportsMoreButton = By.xpath("//span[text()=\"Reports\"]");
	By billingMoreButton = By.xpath("//span[text()=\"Billing\"]");
	By networkTroubleshootButton = By.xpath("//span[text()=\"Network Troubleshoot\"]");
	By logout = By.xpath("//span[text()=\"Sign out\"]");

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
	
	public WebElement getNetworkTroubleshoot() {
		return driver.findElement(networkTroubleshootButton);
	}

	public WebElement getLogout() {
		return driver.findElement(logout);
	}

}