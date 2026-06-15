package TestPages;

import java.util.Map;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import BaseClass.BaseTest;

public class Spotlight_CheckboxPage extends BaseTest {

	public Page page;
	public SearchPage searchpage = new SearchPage(page);

	public String menuSpotlight = "//div[contains(text(),'Spotlight')]";
	public String Featured = "//li[@class='featureList ' and contains(text(),'Adult NonFiction Top New Releases 6/5/2023 - 6/11/2023')]";
	public String AddToCartDropdown = "//button[@class='cart-tomain-dropdown']";
	public String cartAddedSuccessfully = "//span[contains(text(),'Added successfully.')]";
	public String Toggle = "//button[@role='switch']";
	public String lnkViewAll = "//span[text()='View All']";
	public String SelectAll = "//button[@class='secondary']";
	public String addToCartdrpdwn = "//button[@class='cart-tomain-dropdown ']";
	public String gblchkbx = "//button[text()='Add to Cart']/following::input[1]";
	public String chkbxFirstTitle = "//button[text()='Add to Cart']/following::input[4]";
	public String mnuMyCarts = "//div[text()='My Carts']";
	public String cart = "//span[contains(text(),'Carts')]";
	public String bcklnkMyCarts = "//u[text()='My Carts']";
	public String createCartButton = "//button[@class='primary']";
	public String btnDeleteCartPopup = "//button[text()='Delete']";
	public String dltCnfrm = "//span[text()='Cart deleted successfully.']";
	public String curatedList = "//span[text()='Customize']/following::div[@tabindex='0'][1]";
	public String mnuCuratedLists = "//span[text()='Curated Lists']";

	public String Search = "//span[contains(text(),'Search')]";
	public String SearchButton = "//div[@class='ant-row ant-row-end search-top']//button[@class='primary']";
	public String Back = "//button[@class='back-button']";
	public String MyCollection = "//span[contains(text(),'My Collection')]";
	public String MyCollectionAddtoCartdrpdwn = "//button[text()='Add to Shelf']/preceding::button[@type='submit' and @class='cart-tomain-dropdown ']";
	public String navClpseArrow = "//div[@class='nav-collapse-arrow']";
	public String txtContentCorner = "//div[text()='CONTENT CORNER']";

	public Spotlight_CheckboxPage(Page page) {
		this.page = page;
	}

	public void createCart() throws Exception {
		searchpage.waitForElement(2);
		waitForVisibilityOf(createCartButton);
		clickElement(createCartButton);
	}

	public void clickCart() throws Exception {
		Map<String, String> testData = readJsonElement("Spotlight_Checkbox.json", "AddToCart");
		String newCartName = testData.get("CartName");
		String newCart = "//span[text()='" + newCartName + " ']";
		clickElement(newCart);
	}

	public void addToCart() throws Exception {
		Map<String, String> testData = readJsonElement("Spotlight_Checkbox.json", "AddToCart");
		String newCartName = testData.get("CartName");
		String newCart = "//p[text()='" + newCartName + "']";
		clickElement(newCart);
	}

	public void sltNewCart() throws Exception {
		Map<String, String> testData = readJsonElement("Spotlight_Checkbox.json", "AddToCart");
		String newCartName = testData.get("CartName");
		String newCart = "//span[text()='" + newCartName + "']";
		clickElement(newCart);
	}

	public void dltNewCart() throws Exception {

		Map<String, String> testData = readJsonElement("Spotlight_Checkbox.json", "verifyDeleteNewCart");
		String newCartName = testData.get("CartName");
		String newCart = "//span[text()='" + newCartName + "']/following::button[@class='icon-button'][2]";
		clickElement(newCart);
	}

	public boolean verifyAddToCartSuccessfully() throws Exception {
		Map<String, String> testData = readJsonElement("Spotlight_Checkbox.json", "spotlightdetails");
		String actualMessage = testData.get("CartAddtoMessage");

		Locator element1 = page.locator(cartAddedSuccessfully);
		String expectedMessage = element1.textContent();

		boolean result = false;

		if (expectedMessage.equalsIgnoreCase(actualMessage)) {
			result = true;
		}
		return result;
	}

	public void clickIfExistsLibMgt() {

		Locator txtContentCorner = page.locator(SearchPage.txtLibMngmt);
		if (txtContentCorner.isVisible()) {

			System.out.println("");

		} else {

			clickElement(navClpseArrow);
		}

	}

}
