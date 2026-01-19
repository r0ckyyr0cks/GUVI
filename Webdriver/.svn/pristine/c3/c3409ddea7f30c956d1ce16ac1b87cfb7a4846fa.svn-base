package helper;

import java.io.File;
import java.io.IOException;
import java.util.NoSuchElementException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GenericHelper extends StartWebDriver {
	
	public static void takeScreenShot(String fileName) {
		try {
			File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File("Screenshot\\" + fileName + ".jpg"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
	public static void takeMultipleScreeShot(String fileName) {
		JavascriptExecutor exe = (JavascriptExecutor)driver;
		exe.executeScript("window.scrollTo(0,0)");
		Boolean a = (Boolean) exe.executeScript("return document.documentElement.scrollHeight>document.documentElement.clientHeight");
		Long clientH = (Long)exe.executeScript("return document.documentElement.clientHeight");
		Long scrollH = (Long)exe.executeScript("return document.documentElement.scrollHeight");
		int index = 1;
		if(a.booleanValue()){
			while(scrollH.intValue() > 0){
				GenericHelper.takeScreenShot(fileName + "-" + index);
				GenericHelper.executeScript("window.scrollTo(0," + clientH * index + ")");
				scrollH = scrollH - clientH;
				System.out.println("Screen Shot Taken : " + index);
				index++;
			}
		}else
			GenericHelper.takeScreenShot(fileName);
	}
	
	public static boolean isElementPresent(String locator) {
		boolean status = false;
		
		boolean flag = false;
		if(locator.contains("/"))
			flag = true;
		if(driver.findElements(By.id(locator)).size() >= 1){
			status = true;
		}else if(driver.findElements(By.name(locator)).size() >= 1 ){
			status = true;
		}else if(!flag && driver.findElements(By.cssSelector(locator)).size() >= 1){
			status = true;
		}else if(driver.findElements(By.xpath(locator)).size() >= 1){
			status = true;
		}else
			status = false;
		return status;
	}
	
	public static Object executeScript(String script) {
		JavascriptExecutor exe = (JavascriptExecutor)driver;
		return (exe.executeScript(script));
		
	}
	
	public static void waitForElement(String locator) {
		
		WebDriverWait wait = new WebDriverWait(driver, 30);
		
		boolean flag = false;
		if(locator.contains("/"))
			flag = true;
		if(driver.findElements(By.id(locator)).size() >= 1){
			wait.until(ExpectedConditions.presenceOfElementLocated(By.id(locator)));
			return;
		}else if(driver.findElements(By.name(locator)).size() >= 1 ){
			wait.until(ExpectedConditions.presenceOfElementLocated(By.name(locator)));
			return;
		}else if(!flag && driver.findElements(By.cssSelector(locator)).size() >= 1){
			wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(locator)));
			return;
		}else if(driver.findElements(By.xpath(locator)).size() >= 1){
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(locator)));
			return;
		}else
			throw new NoSuchElementException("Element Not Found : " + locator);
		
	}

}
