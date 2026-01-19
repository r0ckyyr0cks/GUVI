package helper;

import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.firefox.internal.ProfilesIni;
import org.openqa.selenium.htmlunit.HtmlUnitDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class StartWebDriver extends ElementRepositry {
	
	public static WebDriver driver = null;
	protected static ReadConfigProperty file = null;
	@BeforeTest
	public void setUp(){
		try {
			
			 file = new ReadConfigProperty();
			if("firefox".equalsIgnoreCase(file.getBrowser())){
				//ProfilesIni pro = new ProfilesIni();
				//FirefoxProfile profile = pro.getProfile("default");
				driver = new FirefoxDriver();
			}else if("chrome".equalsIgnoreCase(file.getBrowser())){
				String chromePath = StartWebDriver.class.getClassLoader().getResource("resource/").getPath();
				chromePath = chromePath.replaceAll("bin", "src");
				System.setProperty("webdriver.chrome.driver", chromePath + "chromedriver.exe");
				driver = new ChromeDriver();
			}else if("explorer".equalsIgnoreCase(file.getBrowser())){
				String explorerPath = StartWebDriver.class.getClassLoader().getResource("resource/").getPath();
				explorerPath = explorerPath.replaceAll("bin", "src");
				System.setProperty("webdriver.ie.driver", explorerPath + "IEDriverServer.exe");
				driver = new InternetExplorerDriver();
			}else{
				driver = new HtmlUnitDriver();
			}
			driver.manage().timeouts().pageLoadTimeout(file.getPageWait(), TimeUnit.SECONDS);
			driver.manage().timeouts().implicitlyWait(file.getElementWait(), TimeUnit.SECONDS);
			driver.get(file.getUrl());	
			WindowHelper.windowMaximize();
			PageFactory.initElements(driver, ElementRepositry.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	protected static WebElement getElement(String locator) {
		boolean flag = false;
		if(locator.contains("/"))
			flag = true;
		if(driver.findElements(By.id(locator)).size() == 1){
			return driver.findElement(By.id(locator));
		}else if(driver.findElements(By.name(locator)).size() == 1 ){
			return driver.findElement(By.name(locator));
		}else if(!flag && driver.findElements(By.cssSelector(locator)).size() == 1){
			return driver.findElement(By.cssSelector(locator));
		}else if(driver.findElements(By.xpath(locator)).size() == 1){
			return driver.findElement(By.xpath(locator));
		}else
			throw new NoSuchElementException("No Such Element : " + locator);
		
	}
	
	@AfterTest(alwaysRun=true)
	public void tearDown() {
		try {
			if(driver != null){
				driver.close();
				driver.quit();
				driver = null;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	

}
