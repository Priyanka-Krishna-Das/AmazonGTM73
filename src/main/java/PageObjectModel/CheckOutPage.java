package PageObjectModel;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckOutPage {
	
	public Page pg;

	private Locator paymentPage;

	public CheckOutPage(Page pg)
	{
		this.pg=pg;
		paymentPage = pg.locator("(//h2[contains(text(),'Payment')])[2]");
	}
	
	public void txtPaymentPage() 
	{
		System.out.println("Payement Page title: "+paymentPage.innerText());
	}
}
