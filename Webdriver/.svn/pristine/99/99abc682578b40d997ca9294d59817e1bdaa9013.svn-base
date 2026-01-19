package testcase;

import helper.AlertHelper;
import helper.ButtonHelper;
import helper.StartWebDriver;
import helper.WindowHelper;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TestPrompt extends StartWebDriver {
	
	@Test
	public void testCasePrompt() {
		WindowHelper.navigateToPage("http://www.w3schools.com/js/js_popup.asp");
		ButtonHelper.clickButton("//div[@id='main']/div[8]/a");
		WindowHelper.switchTo(1);
		driver.switchTo().frame(driver.findElement(By.id("iframeResult")));
		ButtonHelper.clickButton("//button[text()='Try it']");
		AlertHelper.clickCancel();
		ButtonHelper.clickButton("//button[text()='Try it']");
		
		System.err.println("String : " + AlertHelper.getText());
		AlertHelper.sendKeys("Webdriver");
		AlertHelper.clickOk();
		
		
		
	}

}
