package testcase;

import org.testng.Assert;
import org.testng.annotations.Test;

import helper.StartWebDriver;
import helper.WindowHelper;

public class TestFrameWork extends StartWebDriver {
	
	@Test
	public void testCaseFrame() {
		WindowHelper.navigateToPage("http://localhost:5001/");
		System.out.println("Title : " + driver.getTitle());
		System.out.println("Url : " + driver.getCurrentUrl());
		Assert.assertEquals(driver.getTitle(), "Welcome to Bugzilla");
	}
	
}
