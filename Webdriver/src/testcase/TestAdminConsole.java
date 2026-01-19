package testcase;

import helper.ButtonHelper;
import helper.ConnectionPoolListener;
import helper.LinkHelper;
import helper.StartWebDriver;
import helper.TextBoxHelper;
import helper.WindowHelper;

import java.io.IOException;

import org.junit.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


public class TestAdminConsole extends StartWebDriver {
	
	@Test
	public void testAdmin() throws IOException, InterruptedException {
		/*
		WindowHelper.windowMaximize();
		Process p = Runtime.getRuntime().exec("F:\\AutoIT Script\\Test.exe");
		ButtonHelper.clickButton("//span[text()='Manager App']");
		p.waitFor();*/
		String path = TestAdminConsole.class.getClassLoader().getResource("resource/").getPath();
		path = path.replaceAll("bin", "src");
		
		WindowHelper.navigateToPage("http://localhost:5001/");
		LinkHelper.clickLink("File a Bug");
		TextBoxHelper.typeInTextBox("Bugzilla_login", file.getUsername());
		TextBoxHelper.typeInTextBox("Bugzilla_password", file.getPassword());
		ButtonHelper.clickButton("log_in");
		LinkHelper.clickLink("Testng");
		ButtonHelper.clickButton("//input[@value='Add an attachment']");
		Process p = Runtime.getRuntime().exec(path + "Upload.exe");
		ButtonHelper.clickButton("data");
		Thread.sleep(1000);
		p.waitFor();
		ButtonHelper.clickLogout();

	}

}
