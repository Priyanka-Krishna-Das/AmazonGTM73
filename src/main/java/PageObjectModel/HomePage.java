package PageObjectModel;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class HomePage {
	
	public Page pg;
	
	private Locator account;
	private Locator signIn;
	
	private Locator signout;
	
	// Search
	private Locator search;
	
	// Card
	private Locator navbarCardCount;
	private Locator addToCardProduct;
	private Locator addToCardPopup;
	private Locator navbarCard;
	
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
	
	// search
	public void search(String searchProduct)
	{
		search.fill(searchProduct);
		search.press("Enter");
	}
	
	// Add To card
	public void txtNavbarCard()
	{
		System.out.println("Before : "+navbarCardCount.innerText());
	}
	
	public void clickAddToCardProduct()
	{
		addToCardProduct.click();
	}
	
	public void clickAddddToCardPopup()
	{
		addToCardPopup.click();
	}
	
	public void clickNavbarCard()
	{
		navbarCard.click();
	}
	
	public HomePage(Page pg)
	{
		this.pg=pg;
		navbarCardCount = pg.locator("xpath=//span[@id='nav-cart-count']");
		account = pg.locator("#nav-link-accountList-nav-line-1");
		signIn = pg.locator("//span[@class='nav-action-inner']");
		
		signout = pg.locator("//span[contains(text(),'Sign Out')]");
		
		// Search 
		search = pg.locator("#twotabsearchtextbox");
		
		// Add to card
		addToCardProduct = pg.locator("//*[@id='a-autoid-7-announce']");
		addToCardPopup = pg.locator("//*[@id=\"e8f039e6-9044-4cfd-8653-6211577bac38\"]/div/span/div/div[3]/div/div[1]/div/div/div[2]/span/div/span/span/button");
		
		// Open Cart (Nav bar)
		navbarCard = pg.locator("//a[@id='nav-cart']");
		
	}
}
