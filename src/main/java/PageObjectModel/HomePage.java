package PageObjectModel;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class HomePage {
	
	public Page pg;
	
	private Locator account;
	private Locator signIn;
	
	private Locator signout;
	
	
	public void hoverOverAccount()
	{
		account.hover();
	}
	
	public void clickSignIn()
	{
		signIn.click();
	}
	
	public void clickSignOut()
	{
		account.hover();
		signout.click();
	}
	
	
	public HomePage(Page pg)
	{
		this.pg=pg;
		account = pg.locator("#nav-link-accountList-nav-line-1");
		signIn = pg.locator("//span[@class='nav-action-inner']");
		
		signout = pg.locator("//span[contains(text(),'Sign Out')]");
	}

}
