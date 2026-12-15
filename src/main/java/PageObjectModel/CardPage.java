package PageObjectModel;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CardPage {

	public Page pg;

	private Locator checkoutProceed;

	public CardPage(Page pg)
	{
		this.pg=pg;
		checkoutProceed = pg.locator("//input[@name='proceedToRetailCheckout']");
		
	}
	public void clickCheckoutProceed() {
		checkoutProceed.click();
	}

}
