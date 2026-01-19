package testcase;

import java.util.concurrent.TimeUnit;

import helper.StartWebDriver;
import helper.WindowHelper;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.google.common.base.Predicate;

public class TestWebdriverWait extends StartWebDriver {
	
	@Test
	public void testWait() {
		WindowHelper.navigateToPage("http://www.w3schools.com/js/tryit.asp?filename=tryjs_timing_clock");
		driver.switchTo().frame((driver.findElement(By.id("iframeResult"))));
		
		WebDriverWait wait = new WebDriverWait(driver, 100);
		wait.pollingEvery(1, TimeUnit.SECONDS);
		
		Predicate<WebDriver> p = new Predicate<WebDriver>() {

			@Override
			public boolean apply(WebDriver arg0) {
				if(arg0.findElement(By.id("counter")).getText().contains("40")){
					System.out.println("Counter : " + arg0.findElement(By.id("counter")).getText());
					return true;
				}
				else {
					System.out.println("Number  : " + arg0.findElement(By.id("counter")).getText());
					return false;
				}
			}
		};
		wait.until(p);
		System.out.println("40 Number Found");
		
		
		
	}

}
