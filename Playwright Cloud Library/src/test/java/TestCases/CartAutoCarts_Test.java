package TestCases;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import org.testng.annotations.BeforeClass;
import java.util.ArrayList;
import java.util.Map;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import BaseClass.PlaywrightFactory;
import TestPages.CartPage;
import TestPages.SearchPage;

public class CartAutoCarts_Test extends PlaywrightFactory {

	@BeforeClass
	public void setupBefore() throws Exception {

		cartpage = new CartPage(page);
		searchpage = new SearchPage(page);
		searchpage.clickOnSearch();

	}

	@Test(priority = 1)
	public void verifyOneCartAutoCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("AutoCart.json", "verifyOneCartAutoCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		cartpage.navigateToCartPage();
		cartpage.clickElement(cartpage.mnuAutoCart);
		cartpage.clickElement(cartpage.tabEBooks);
		searchpage.loadResult();
	
		baseTest.waitForElement(2);
		cartpage.clickElement(cartpage.cartStructure);
		baseTest.waitForElement(2);
		// Open dropdown
		
		baseTest.waitForElement(2);
		cartpage.clearAndfillText(cartpage.maxCopiesOwned, testData.get("MaxCopies"));
		baseTest.waitForElement(1);
		cartpage.clickElement(cartpage.btnSaveAC);
		baseTest.waitForElement(2);
		cartpage.clickElement(cartpage.cartStructure);
		//Select option
		page.locator(".ant-select-dropdown:not(.ant-select-dropdown-hidden)").locator("text=Create one cart for all autocart rules").click();     
		baseTest.waitForElement(2);    
		
		cartpage.clickElement(cartpage.autoCartManagerSelection);
		
		page.locator(".ant-select-selector").click();

		page.locator(".ant-select-dropdown:not(.ant-select-dropdown-hidden)")
		    .locator("[role='option']")
		    .filter(new Locator.FilterOptions().setHasText("New testuser11"))
		    .first()
		    .click();
		
		
		 cartpage.clickElement(cartpage.emailNotification);
		 
		 String value = "Balachandar Krishnamurthy"; // comes from test data

		 page.locator(".ant-select-selector").click();

		 page.locator(
		     "//div[contains(@class,'ant-select-dropdown') and not(contains(@class,'ant-select-dropdown-hidden'))]//div[@role='option' and @aria-label='" + value + "']"
		 ).first().click();
		 
		 
		 cartpage.clearAndfillText(cartpage.maxCopiesOwned, testData.get("MaxCopies"));
			baseTest.waitForElement(1);    
			cartpage.clickElement(cartpage.btnSaveAC);
			baseTest.waitForElement(1);  
		  
		 cartpage.clearAndfillText(cartpage.maxCopiesOwned,
		 testData.get("MaxCopies"));
		 
		 cartpage.clickElement(cartpage.eBookAutoPurchase);
		 baseTest.waitForElement(2);   
		 cartpage.clearAndfillText(cartpage.eBookAutoCartSpendingLimit, testData.get("SpendingLimit"));
		 baseTest.waitForElement(2);   
		 cartpage.clearAndfillText(cartpage.eBookAutoCartPoRef, testData.get("PORef"));
		 baseTest.waitForElement(2);   
		 cartpage.clickElement(cartpage.btnSaveAC);
		 baseTest.waitForElement(2);   
		 //cartpage.clickElement(cartpage.btnSaveAutoCarts);
		 

	}
	
	public void verifyMultipleCartsAutoCarts() {
		page.locator(".ant-select-dropdown:not(.ant-select-dropdown-hidden)").locator("text=Create multiple carts per one rule").click();
	}
	
	
	
	

}