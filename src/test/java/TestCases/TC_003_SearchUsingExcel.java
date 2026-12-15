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

public class TC_003_SearchUsingExcel extends BaseClass {

	HomePage hp;
	Login lp;
	CardPage card;
	CheckOutPage checkout;

	Dotenv dotenv = Dotenv.load();
	String emil = dotenv.get("un");
	String pass = dotenv.get("pwd");

	// Data Provider
	@DataProvider(name = "ExcelData")
	public Object[][] getData() throws IOException {

		return ExcelFileReader.getExcelData();
	}

	@Test(dataProvider = "ExcelData")
	public void searchProductOnAmazon(String searchProduct) {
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
		hp.search(searchProduct);
		pg.waitForTimeout(3000);

	}

}
