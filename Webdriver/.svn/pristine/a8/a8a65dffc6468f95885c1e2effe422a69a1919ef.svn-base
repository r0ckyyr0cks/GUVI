package testcase;

import helper.ButtonHelper;
import helper.CheckBoxHelper;
import helper.ComboBoxHelper;
import helper.GenericHelper;
import helper.LinkHelper;
import helper.StartWebDriver;
import helper.TextBoxHelper;
import helper.WindowHelper;

import java.io.FileNotFoundException;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestSelect extends StartWebDriver {
	
	@Test
	public void testDropDown() {
		WindowHelper.navigateToPage("http://localhost:5001/");
		LinkHelper.clickLink("File a Bug");
		TextBoxHelper.typeInTextBox("Bugzilla_login", "rahul@bugzila.com");
		TextBoxHelper.typeInTextBox("Bugzilla_password", "rathore");
		CheckBoxHelper.clickCheckBox("Bugzilla_restrictlogin");
		ButtonHelper.clickButton("log_in");
		Assert.assertTrue(driver.getTitle().contains("Enter"));
		//LinkHelper.clickLink("Administration");
		//ButtonHelper.clickButton("div#header ul.links li:nth-of-type(9)>a");
		LinkHelper.clickLink("Testng");
		Assert.assertTrue(driver.getTitle().contains("Enter Bug"));
		/*Select ser = new Select(driver.findElement(By.id("bug_severity")));
		ser.selectByIndex(1);
		ser.selectByValue("trivial");
		ser.selectByVisibleText("normal");
		*/
		ComboBoxHelper.select("bug_severity", 1);
		ComboBoxHelper.select("bug_severity", "trivial");
		ComboBoxHelper.select("rep_platform", "Macintosh");
		
		try {
			throw new FileNotFoundException();
		} catch (FileNotFoundException e) {
			GenericHelper.takeScreenShot(this.getClass().toString()); //"TestSelect"
			Assert.fail(e.toString());
		}
		ButtonHelper.clickLogout();
	
	}

}
