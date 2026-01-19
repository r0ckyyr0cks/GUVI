package testcase;

import helper.LinkHelper;
import helper.StartWebDriver;
import helper.WindowHelper;

import org.testng.annotations.Test;

public class TestNavigation extends StartWebDriver {
	
	@Test
	public void testNavigate() {
		WindowHelper.navigateToPage("http://localhost:5001/");
		LinkHelper.clickLink("File a Bug");
		WindowHelper.windowMaximize();
		WindowHelper.back();
		WindowHelper.forward();
		WindowHelper.refresh();
		WindowHelper.navigateToPage("http://mail.google.com");
		
	}


}
