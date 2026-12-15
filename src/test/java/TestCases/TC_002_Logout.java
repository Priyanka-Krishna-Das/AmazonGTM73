package TestCases;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import org.testng.annotations.Test;

import PageObjectModel.HomePage;
import PageObjectModel.Login;
import Utility.BaseClass;
import io.github.cdimascio.dotenv.Dotenv;

public class TC_002_Logout extends BaseClass{
	
	HomePage hp;
	Login lp;
	
	@Test
	public void logout()
	{
		
		Dotenv dotenv=Dotenv.load();
		String emil = dotenv.get("un");
		String pass = dotenv.get("pwd");
		//Login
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

		pg.waitForTimeout(3000);
		
		//Logout
		hp.hoverOverAccount();
		hp.clickSignOut();

		//assertThat(lp.txtSignOutAssertion()).hasText("Sign in or create account");

		pg.waitForTimeout(3000);
	}
	
	

}
