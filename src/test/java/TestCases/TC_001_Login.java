package TestCases;

import org.testng.annotations.Test;

import PageObjectModel.HomePage;
import PageObjectModel.Login;
import Utility.BaseClass;
import io.github.cdimascio.dotenv.Dotenv;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TC_001_Login extends BaseClass{
	
	HomePage hp;
	Login lp;
	
	Dotenv dotenv=Dotenv.load();
	String emil = dotenv.get("un");
	String pass = dotenv.get("pwd");
	
	@Test
	public void login()
	{
		hp = new HomePage(pg);
		pg.waitForTimeout(3000);
		hp.hoverOverAccount();
		hp.clickSignIn();
		
		lp= new Login(pg);
		lp.enterEmail(emil);
		lp.clickContinueWithEmail();
		lp.enterPass(pass);
		lp.clickSignIn();
		
		assertThat(pg).hasTitle("Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
	}

}
