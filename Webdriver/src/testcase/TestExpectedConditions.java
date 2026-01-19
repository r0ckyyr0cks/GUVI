package testcase;

import java.util.concurrent.TimeUnit;

import helper.AlertHelper;
import helper.ButtonHelper;
import helper.LinkHelper;
import helper.StartWebDriver;
import helper.WindowHelper;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class TestExpectedConditions extends StartWebDriver {
	
	@Test
	public void testConditions() {
		/*WindowHelper.navigateToPage("http://www.w3schools.com/js/tryit.asp?filename=tryjs_timing1");
		driver.switchTo().frame(driver.findElement(By.id("iframeResult")));
		
		WebDriverWait wait = new WebDriverWait(driver, 30);
		wait.pollingEvery(1, TimeUnit.SECONDS);
		ButtonHelper.clickButton("//button[text()='Try it']");
		wait.until(ExpectedConditions.alertIsPresent());
		System.err.println("Text : " + AlertHelper.getText());
		AlertHelper.clickOk();
		*/
		WindowHelper.navigateToPage("http://localhost:5001/");
		LinkHelper.clickLink("File a Bug");
		WebDriverWait wait = new WebDriverWait(driver, 30);
		wait.pollingEvery(1, TimeUnit.SECONDS);
		wait.until(new ExpectedCondition<WebElement>() {

			@Override
			public WebElement apply(WebDriver arg0) {
				// TODO Auto-generated method stub
				return null;
			}
		});
		System.out.println("Login Page Displayed");
		
		
	}

}
