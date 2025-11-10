package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AgentScreenPage {
	public WebDriver driver;
	
	By welcomeText = By.cssSelector("div[class='session-welcome-text'] p");
//	By whatsNew = By.xpath("//button[@data-testid='whatsNewButton']");
	
	By whatsNew = By.xpath("//*[text()=\"What's new\"]");
	By whatsNewCloseButton = By.xpath("/html/body/div/div[1]/div[3]");
	By whatsNewOutsideClick = By.id("beamerOverlay");
	By languageList = By.xpath("//*[@id='style-1']");
	By scheduleSessionToggle = By.xpath("(//div[@class='on-off-switch collapsed disable-on-off-switch1'])[1]");
	By scheduleSessionDateAndTime = By.xpath("//*[@id='kt_modal_10']/div/div/form/div[1]/div[4]/div[2]/div[2]");
	By scheduleSessionStartDate = By.id("session-start-date");
	By scheduleSessionStartDateIcon = By.id("fromdate");
	By scheduleSessionStartDateContainer = By.xpath("//*[@id='session-start-date-container']/div/div/table/tbody/tr"); 
	By scheduleSessionStartTime = By.id("session-start-time");
	By scheduleSessionStartTimeIcon = By.id("fromtime");
	By scheduleSessionStartTimeContainer = By.id("session-start-time-container");
	By scheduleSessionStartDateCurrentDate = By.xpath("//*[@class='active day']");
	By scheduleSessionStartDateFutureDate = By.xpath("//*[@class='day']");
	By scheduleSessionEndDate = By.id("session-end-date");
	By scheduleSessionEndDateIcon = By.id("todate");
	By scheduleSessionEndDateContainer = By.id("session-start-time-container");
	By scheduleSessionEndTime = By.id("session-end-time");
	By scheduleSessionEndTimeIcon = By.id("totime");
	By scheduleSessionEndTimeContainer = By.id("session-end-time-container");
	

//	By welcomeText = By.cssSelector("div[class='session-welcome-text'] p");
//	By whatsNew = By.xpath("//button[@data-testid='whatsNewButton']");
//	By whatsNewCloseButton = By.xpath("/html/body/div/div[1]/div[3]");
//	By whatsNewOutsideClick = By.id("beamerOverlay");
//	By languageList = By.xpath("//*[@id='style-1']");
//	By scheduleSessionToggle = By.xpath("//*[@id='kt_modal_10']/div/div/form/div[1]/div[4]/div[1]/div[2]");
//	By scheduleSessionDateAndTime = By.xpath("//*[@id='kt_modal_10']/div/div/form/div[1]/div[4]/div[2]/div[2]");
//	By scheduleSessionStartDate = By.id("session-start-date");
//	By scheduleSessionStartDateIcon = By.id("fromdate");
//	By scheduleSessionStartDateContainer = By.xpath("//*[@id='session-start-date-container']/div/div/table/tbody/tr"); 
//	By scheduleSessionStartTime = By.id("session-start-time");
//	By scheduleSessionStartTimeIcon = By.id("fromtime");
//	By scheduleSessionStartTimeContainer = By.id("session-start-time-container");
//	By scheduleSessionStartDateCurrentDate = By.xpath("//*[@class='active day']");
//	By scheduleSessionStartDateFutureDate = By.xpath("//*[@class='day']");
//	By scheduleSessionEndDate = By.id("session-end-date");
//	By scheduleSessionEndDateIcon = By.id("todate");
//	By scheduleSessionEndDateContainer = By.id("session-start-time-container");
//	By scheduleSessionEndTime = By.id("session-end-time");
//	By scheduleSessionEndTimeIcon = By.id("totime");
//	By scheduleSessionEndTimeContainer = By.id("session-end-time-container");
	
	public AgentScreenPage(WebDriver driver) {
		// TODO Auto-generated constructor stub

		this.driver = driver;
	}
	
	public WebElement getWelcomeText() {
		return driver.findElement(welcomeText);
	}
	
	public WebElement getWhatsNew() {
		return driver.findElement(whatsNew);
	}
	
	public WebElement getWhatsNewCloseButton() {
		return driver.findElement(whatsNewCloseButton);
	}
	
	public WebElement getWhatsNewOutsideClick() {
		return driver.findElement(whatsNewOutsideClick);
	}
	
	public WebElement getLanguageList() {
		return driver.findElement(languageList);
	}
	
	public WebElement getScheduleSessionToggle() {
		return driver.findElement(scheduleSessionToggle);
	}
	
	public WebElement getScheduleSessionDateAndTime() {
		return driver.findElement(scheduleSessionDateAndTime);
	}
	
	public WebElement getScheduleSessionStartDate() {
		return driver.findElement(scheduleSessionStartDate);
	}
	
	public WebElement getScheduleSessionStartDateIcon() {
		return driver.findElement(scheduleSessionStartDateIcon);
	}
	
	public List<WebElement> getScheduleSessionStartDateContainer(){
		return driver.findElements(scheduleSessionStartDateContainer);
	}
	
	public WebElement getScheduleSessionStartTime() {
		return driver.findElement(scheduleSessionStartTime);
	}
	
	public WebElement getScheduleSessionStartTimeIcon() {
		return driver.findElement(scheduleSessionStartTimeIcon);
	}
	
	public WebElement getScheduleSessionStartDateCurrentDate() {
		return driver.findElement(scheduleSessionStartDateCurrentDate);
	}
	
	public WebElement getScheduleSessionStartDateFutureDate() {
		return driver.findElement(scheduleSessionStartDateFutureDate);
	}
	
	public WebElement getScheduleSessionEndDate() {
		return driver.findElement(scheduleSessionEndDate);
	}
	
	public WebElement getScheduleSessionEndDateIcon() {
		return driver.findElement(scheduleSessionEndDateIcon);
	}
	
	public WebElement getScheduleSessionEndTime() {
		return driver.findElement(scheduleSessionEndTime);
	}
	
	public WebElement getScheduleSessionEndTimeIcon() {
		return driver.findElement(scheduleSessionEndTime);
	}
}
