package TestCases;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.io.IOException;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjectModel.CardPage;
import PageObjectModel.CheckOutPage;
import PageObjectModel.HomePage;
import PageObjectModel.Login;
import Utility.BaseClass;
import Utility.ExcelFileReader;
import io.github.cdimascio.dotenv.Dotenv;

public class TC_004_AddToCardAndTillPayment extends BaseClass {
	
	HomePage hp;
	Login lp;
	CardPage card;
	CheckOutPage checkout;

	Dotenv dotenv = Dotenv.load();
	String emil = dotenv.get("un");
	String pass = dotenv.get("pwd");

	@Test
	public void loginSearchAddTocardGoTillPayment() {
		hp = new HomePage(pg);
		pg.waitForTimeout(3000);
		hp.hoverOverAccount();
		hp.clickSignIn();

		lp = new Login(pg);
		lp.enterEmail(emil);
		lp.clickContinueWithEmail();
		lp.enterPass(pass);
		lp.clickSignIn();

		assertThat(pg).hasTitle(
				"Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
		Reporter.log("Login Successfully");

		// Add to card and Go till payment
		// Search
		//hp.search();
		pg.waitForTimeout(12000);
		
		// Add to Card
		hp.txtNavbarCard();
		pg.waitForTimeout(12000);
		hp.clickAddToCardProduct();
		pg.waitForTimeout(12000);
		//hp.clickAddddToCardPopup();
		pg.waitForTimeout(12000);
		
		// Go to add to card
		hp.clickNavbarCard();
		pg.waitForTimeout(3000);
		
		// Checkout page (Payment)
		card = new CardPage(pg);
		card.clickCheckoutProceed();
		pg.waitForTimeout(3000);
		
		// Assertion
		checkout = new CheckOutPage(pg);
		assertThat(pg).hasURL("/checkout");
		checkout.txtPaymentPage();
		
		Reporter.log("Payment Page Test Case Passed");

	}

}
