package resources;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.FilterAndSortByPage;
import pageObjects.LoginPage;
import pageObjects.LogoutPage;

public class base {

	public WebDriver driver;
	public Properties prop;
	public static Logger log = LogManager.getLogger(base.class.getName());

	public WebDriver initializeDriver() throws IOException {
		prop = new Properties();
		String filePath = System.getProperty("user.dir") + "/src/main/java/resources/data.properties";
		FileInputStream fis = new FileInputStream(filePath);

		prop.load(fis);
		String browserName = prop.getProperty("browser");

		if (browserName.equals("chrome")) {
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			options.addArguments("disable-gpu");
			options.addArguments("use-fake-ui-for-media-stream");
			options.addArguments("use-fake-device-for-media-stream");
			options.addArguments("start-maximized");
			options.addArguments("--remote-allow-origins=*");
			// options.addArguments("--headless");
			Map<String, Object> prefs = new HashMap<String, Object>();
			prefs.put("navigator.mediaDevices.getDisplayMedia.video.displaySurface", "window");
			prefs.put("profile.content_settings.exceptions.media_stream_camera.'https://<oursite>:443,'.setting", "1");
			prefs.put("profile.content_settings.exceptions.media_stream_mic.'https://<oursite>:443,'.setting", "1");
			options.setExperimentalOption("prefs", prefs);
			driver = new ChromeDriver(options);
			log.info(options);

		} else if (browserName.equals("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		} else if (browserName.equals("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
	}

	public void logInAgent() throws IOException, InterruptedException {
		LoginPage loginPageO = new LoginPage(driver);
		
		Thread.sleep(2000);
		loginPageO.getEmail().sendKeys(prop.getProperty("email"));
		loginPageO.getPassword().sendKeys(prop.getProperty("password"));
		Thread.sleep(2000);
		loginPageO.getLogin().click();
		
//		if(loginPageO.getNPSContainer().isDisplayed()) {
//			loginPageO.getNPSContainerCloseButton().click();
		// }

	}

	public void logOutAgent() throws IOException {
		LogoutPage logoutPageO = new LogoutPage(driver);
		logoutPageO.getMoreMenu().click();
		logoutPageO.getLogout().click();

	}

	public void infiniteScroll() throws InterruptedException {
		FilterAndSortByPage filterAndSortByPageO = new FilterAndSortByPage(driver);
		Actions action = new Actions(driver);
		log.info("scroll session list starts");
		int count = filterAndSortByPageO.getSessionList().size();
		
		if (filterAndSortByPageO.getSessionList().size() == 0) {
			
			log.info("scroll session list starts to check the sessions");	
		} else {
			Thread.sleep(2000);
			for (int j = 1; j <= count; j++) {
				j = count;
				log.info("scroll session list with condition check");
				Thread.sleep(4000);
				filterAndSortByPageO.getSessionList().get(j - 1).click();
				Thread.sleep(4000);
				action.sendKeys(Keys.ARROW_DOWN).build().perform();
				action.sendKeys(Keys.ARROW_DOWN).build().perform();
				Thread.sleep(4000);
				count = filterAndSortByPageO.getSessionList().size();
			}
		}
	}

	public String getScreenShotPath(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File source = takesScreenshot.getScreenshotAs(OutputType.FILE);
		String destinationFile = System
				.getProperty("https://dev.azure.com/Blitzz/BlitzzProject/_git/Blitzz_automation?path=/reports/")
				+ testCaseName + ".png";
		// String destinationFile = System.getProperty("user.dir") + "\\reports\\" +
		// testCaseName + ".png";
		FileUtils.copyFile(source, new File(destinationFile));
		return destinationFile;
	}

}