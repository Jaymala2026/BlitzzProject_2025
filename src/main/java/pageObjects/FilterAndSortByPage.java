package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class FilterAndSortByPage {
	public WebDriver driver;

	By sessionFilter = By.xpath("//*[@class='filter-btn-icon icon-filter-result']");
	By sessionFilterAllOptions = By.xpath("//*[@class='dropdown-menu show']");
	By sessionFilterOptionsAll = By.xpath("//a[normalize-space()='All']");
	By sessionFilterOptionsActive = By.xpath("//a[normalize-space()='Active']");
	By sessionFilterOptionsUpcoming = By.xpath("//a[normalize-space()='Upcoming']");
	By firstSession = By.xpath("//*[@class=\"session-list-box-in\"]");

	By sessionFilterOptionsClosed = By.xpath("//a[normalize-space()='Closed']");
//	By sessionFilterOptionsClosed = By.xpath("//*[@class='btn-icon icon-close-thin']");
	
	By sessionFilterOptionsArchived = By.xpath("//a[normalize-space()='Archived']");

	// By sessionList = By.xpath("//*[@id=\"session_sidebar_body\"]/div/div/div/div[1]");
	
	By sessionList = By.xpath("//div[@data-testid='sessionCell']");

	//	By sessionBox = By.xpath("//*[@id=\"session_sidebar_body\"]/div/div/div/div[1]/div");
	By sessionBox = By.xpath("//div[@class='session-sidebar-body custom-scroll-div']");
	
	By sortBy = By.id("session-sorting-filter");
	By sortByCreated = By.xpath("//span[@class='dropdown-item-text'][normalize-space()='created']");
	By sortByReference = By.xpath("//span[@class='dropdown-item-text'][normalize-space()='Reference']");
	By sortByDuration = By.xpath("//span[@class='dropdown-item-text'][normalize-space()='Duration']");

	By userAssignToFilter = By.xpath("//button[@id='session-user-filter']");
	By userDeselectAllFilter = By.xpath("//label[normalize-space()='Select All']");
	By userNameList = By.xpath("//div[@class='dropdown-menu user-filter-dropdown-menu show']");

	// By userNameList =
	// By.xpath("//*[@id='a1a146b3-983b-417f-bc19-0624382a2b23']/a");

	By sessionSearchIcon = By.xpath("//button[@class='btn session-search-btn']");
	By sessionSearchField = By.id("session-search-autoFocus");
	By sessionSearchX = By.xpath("//*[@class='session-search-box clearfix active']/div[1]/button");
	
//	By sessionFilter = By.xpath("//*[@id='dropdownFilter']");
//	By sessionFilterAllOptions = By.xpath("//*[@ng-class='sessionfilter.class']");
//	By sessionFilterOptionsAll = By.id("all");
//	By sessionFilterOptionsActive = By.xpath("//*[@id='active']");
//	By sessionFilterOptionsUpcoming = By.id("upcoming");
//	By sessionFilterOptionsClosed = By.id("closed");
//	By sessionFilterOptionsArchived = By.id("archived");
//
//	By sessionList = By.xpath("//div[@ng-show='$root.sessionlist.length > 0']");
//
//	By sortBy = By.className("selected-sort-icon");
//	By sortByCreated = By.xpath("//*[contains(text(),' created')]");
//	By sortByReference = By.xpath("//*[contains(text(),' Reference')]");
//	By sortByDuration = By.xpath("//*[contains(text(),' Duration')]");
//
//	By userAssignToFilter = By.id("userDropDown");
//	By userDeselectAllFilter = By.id("selectAllId");
//	By userNameList = By.xpath("//*[@id='userfilter']/ul/li");
//
//	// By userNameList =
//	// By.xpath("//*[@id='a1a146b3-983b-417f-bc19-0624382a2b23']/a");
//
//	By sessionSearchIcon = By.id("searchSessionId");
//	By sessionSearchField = By.id("generalSearch");
//	By sessionSearchX = By.xpath("//*[@id='searchSessionId']/div[1]/button");

	public FilterAndSortByPage(WebDriver driver) { // TODO Auto-generated constructor stub

		this.driver = driver;
	}

	public WebElement getSessionFilter() {
		return driver.findElement(sessionFilter);
	}

	public List<WebElement> getSessionFilterAllOptions() {
		return driver.findElements(sessionFilterAllOptions);
	}

	public WebElement getSessionFilterOptionsAll() {
		return driver.findElement(sessionFilterOptionsAll);
	}

	public WebElement getSessionFilterOptionsActive() {
		return driver.findElement(sessionFilterOptionsActive);
	}

	public WebElement getSessionFilterOptionsUpcoming() {
		return driver.findElement(sessionFilterOptionsUpcoming);
	}

	public WebElement getSessionFilterOptionsClosed() {
		return driver.findElement(sessionFilterOptionsClosed);
	}

	public WebElement getSessionFilterOptionsArchived() {
		return driver.findElement(sessionFilterOptionsArchived);
	}

	public List<WebElement> getSessionList() {
		return driver.findElements(sessionList);
	}
	
	public WebElement getFirstSession() {
		return driver.findElement(firstSession);
		
	}
	public WebElement getSessionBox() {
		return  getSessionList().get(0).findElement(sessionBox);
	}
	public WebElement getSortBy() {
		return driver.findElement(sortBy);
	}

	public WebElement getSortByCreated() {
		return driver.findElement(sortByCreated);
	}

	public WebElement getSortByReference() {
		return driver.findElement(sortByReference);
	}

	public WebElement getSortByDuration() {
		return driver.findElement(sortByDuration);
	}

	public WebElement getUserAssignToFilter() {
		return driver.findElement(userAssignToFilter);
	}

	public WebElement getUserDeselectAllFilter() {
		return driver.findElement(userDeselectAllFilter);
	}

	public List<WebElement> getUserNameList() {
		return driver.findElements(userNameList);
	}

	public WebElement getSessionSearchIcon() {
		return driver.findElement(sessionSearchIcon);
	}

	public WebElement getSessionSearchField() {
		return driver.findElement(sessionSearchField);
	}

	public WebElement getSessionSearchX() {
		return driver.findElement(sessionSearchX);
	}
}
