package Utility;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.BrowserType.LaunchOptions;

public class BaseClass extends ListenerLogic{
	
	public Playwright play;
	public Browser br;
	public BrowserContext bc;
	public Page pg;
	public RetryLogic re;
	
	@Parameters("browser")
	@BeforeMethod
	public void setup(String browser)
	{
		if(browser.equals("chromium"))
		{
			play = Playwright.create();
			br= play.chromium().launch(new LaunchOptions().setHeadless(false));
			bc= br.newContext();
			pg= br.newPage();
			
			ListenerLogic.pg = pg;
			
			pg.navigate("https://www.amazon.in/");

			System.out.println("Launched Browser");
		}
		
		else if(browser.equals("webkit"))
		{
			play = Playwright.create();
			br= play.chromium().launch(new LaunchOptions().setHeadless(false));
			bc= br.newContext();
			pg= br.newPage();
			
			ListenerLogic.pg = pg;
			
			pg.navigate("https://www.amazon.in/");

			System.out.println("Launched Browser");
		}
	}
	

}
