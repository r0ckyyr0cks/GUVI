package testcase;

import helper.ButtonHelper;
import helper.StartWebDriver;
import helper.TextBoxHelper;
import helper.WindowHelper;

import org.testng.annotations.Test;

public class TestMultiWindow extends StartWebDriver {
	
	@Test
	public void testWin() {
		WindowHelper.navigateToPage("http://www.w3schools.com/js/js_popup.asp");
		ButtonHelper.clickButton("//div[@id='main']/div[6]/a");
		WindowHelper.switchTo(1);
		driver.get("http://www.w3schools.com/js/js_popup.asp");
		ButtonHelper.clickButton("//div[@id='main']/div[6]/a");
		WindowHelper.switchTo(2);
		driver.get("http://www.w3schools.com/js/js_popup.asp");
		ButtonHelper.clickButton("//div[@id='main']/div[6]/a");
		WindowHelper.switchTo(3);
		/*TextBoxHelper.clear("//textarea[@id='textareaCode']");
		TextBoxHelper.typeInTextBox("//textarea[@id='textareaCode']", "Webdriver");*/
		WindowHelper.switchToParentWithClose();
		WindowHelper.navigateToPage("http://localhost:5001/");
	}

}
