package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginScreenPage {

	public WebDriver driver;

//	By signUp = By.cssSelector("a[href*='login']");
//	By title = By.xpath("//*[@id='kt_login']/div/div/div/div/h3/span");
//	By navBar = By.xpath("//*[@id='kt_login']/div/div/div/form/div[4]/span");
	
//	By languageButton = By.id("dropdownMenu1");
//	By languageAll = By.xpath("//*[@id='style-1']/li");
	
	By signUp = By.cssSelector("a[href*='login']");
	By title = By.xpath("//h3[text()='Sign In']");				//changed
	By navBar = By.xpath("(//div[@class='have-an-account text-center'])[1]");	//changed
	By languageButton = By.id("dropdownMenuButton1");
	By languageAll = By.xpath("//div[@class='dropdown-menu-in available-language-list custom-scroll-div-thin']");

	public LoginScreenPage(WebDriver driver) {
		// TODO Auto-generated constructor stub

		this.driver = driver;
	}

	public LoginPage getLogin() {
		driver.findElement(signUp).click();
		LoginPage lp = new LoginPage(driver);
		return lp;
	}

	public WebElement getTitle() {
		return driver.findElement(title);
	}

	public WebElement getNavBar() {
		return driver.findElement(navBar);
	}

	public WebElement getLanguageButton() {
		return driver.findElement(languageButton);
	}

	public List<WebElement> getLanguageAll() {
		return driver.findElements(languageAll);
	}

}