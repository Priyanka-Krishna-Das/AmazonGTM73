package TestCases;

import org.testng.annotations.Test;

import PageObjectModel.HomePage;
import PageObjectModel.Login;
import Utility.BaseClass;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TC_001_Login extends BaseClass{
	
	HomePage hp;
	Login lp;
	
	@Test
	public void login()
	{
		hp = new HomePage(pg);
		pg.waitForTimeout(3000);
		hp.hoverOverAccount();
		hp.clickSignIn();
		
		lp= new Login(pg);
		lp.enterEmail();
		lp.clickContinueWithEmail();
		lp.enterPass();
		lp.clickSignIn();
		
		assertThat(pg).hasTitle("Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
	}

}
