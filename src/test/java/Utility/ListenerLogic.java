package Utility;

import java.nio.file.Paths;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class ListenerLogic implements ITestListener{
	
	public static Page pg;
	public static Browser br;
	public static Playwright play;

	@Override
	public void onTestSuccess(ITestResult result) {
		ITestListener.super.onTestSuccess(result);
		Reporter.log("Test Case is passed"); // will print that report into emailable report
		pg.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("D:\\Java-Grotech\\Amazon\\target\\Screenshots\\Pass\\"+ "Photo.png")));
		//pg.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("D:\\Java-Grotech\\BasicPlayright\\test-output\\Screenshots\\Pass"+ new As_OTP_Login().getClass()+".png")));
	}

	@Override
	public void onTestFailure(ITestResult result) {
		ITestListener.super.onTestFailure(result);
		Reporter.log("Test Case is failed");
		pg.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("D:\\Java-Grotech\\Amazon\\target\\Screenshots\\Fail\\"+ "Photo.png")));
		//pg.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("D:\\Java-Grotech\\BasicPlayright\\test-output\\Screenshots\\Fail"+ new As_OTP_Login().getClass()+".png")));
	}

}
