package PageObjectModel;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Login {
	
	public Page pg;
	
	private Locator email;
	private Locator continueWithEmail;
	private Locator pass;
	Locator signIn;
	
	private Locator signOutAssertion;
	
//	public void enterEmail()
//	{
//		email.fill("pdpriyankadas20@gmail.com");
//	}
	
	public void enterEmail(String un)
	{
		email.fill(un);
	}
	
	public void clickContinueWithEmail()
	{
		continueWithEmail.click();
	}
	
//	public void enterPass()
//	{
//		pass.fill("QA@02072026");
//	}
	
	public void enterPass(String pwd)
	{
		pass.fill(pwd);
	}
	
	public void clickSignIn()
	{
		signIn.click();
	}

	public String txtSignOutAssertion()
	{
		String s1 = signOutAssertion.innerText();
		return s1;
		
	}
	
	public Login(Page pg)
	{
		email = pg.locator("input[name='email']");
		continueWithEmail = pg.locator("#continue");
		pass =pg.locator("#ap_password");
		signIn = pg.locator("#signInSubmit");
		signOutAssertion = pg.locator("//h1[contains(text(),'Sign in or create account')]");
	}
	
	
}
