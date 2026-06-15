package TestCases;

import java.util.ArrayList;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseClass.PlaywrightFactory;
import TestPages.CartPage;
import TestPages.SearchPage;

public class Spotlight_Checkbox extends PlaywrightFactory {

	@BeforeClass
	public void setupBefore() throws Exception {

		cartpage = new CartPage(page);
		searchpage = new SearchPage(page);
		searchpage.clickOnSearch();
		Map<String, String> testData = baseTest.readJsonElement("Spotlight.json", "Editor");

		searchpage.clickSearchButton();
		searchpage.editorDropdown(testData.get("Book_PageSize"));
		searchpage.clseLftPnlIfExists();
	}

	@Test(priority = 1)
	public void verifyCreateNewCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Spotlight_Checkbox.json", "verifyCreateNewCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		cartpage.navigateToCartPage();
		cartpage.clickNewCart();
		cartpage.enterCartName(testData.get("CartName"));
		cartpage.enterDescription(testData.get("CartDesciption"));
		cartpage.createCart();

		actualData.add(page.locator(cartpage.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAdded"));

		Assert.assertEquals(expectedData, actualData);
	}

	@Test(priority = 2)
	public void AddASingleTitleToCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Spotlight_Checkbox.json", "AddToCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		clickElement(spotlight.menuSpotlight);
		clickElement(spotlight.lnkViewAll);
		clickElement(spotlight.SelectAll);
		clickElement(spotlight.gblchkbx);
		clickElement(spotlight.chkbxFirstTitle);
		clickElement(spotlight.addToCartdrpdwn);
		spotlightchkbx.addToCart();

		actualData.add(page.locator(curatedList.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAddtoMessage"));
		Assert.assertEquals(expectedData, actualData);

	}

	@Test(priority = 3)
	public void verifyTitlesInCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Spotlight_Checkbox.json", "verifyTitlesInCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		clickElement(spotlightchkbx.cart);
		clickElement(spotlightchkbx.mnuMyCarts);
		spotlightchkbx.sltNewCart();

		cartpage.loadCartResult();
		searchpage.waitForElement(5);
		actualData.add(page.locator(cartpage.cartTitleCount).textContent());
		expectedData.add(testData.get("CartBookTitleCount"));
		Assert.assertEquals(expectedData, actualData);
	}

	public void verifyBulkTitlesInCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Spotlight_Checkbox.json", "verifyBulkTitlesInCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		clickElement(spotlightchkbx.cart);
		clickElement(spotlightchkbx.mnuMyCarts);
		spotlightchkbx.sltNewCart();

		cartpage.loadCartResult();
		searchpage.waitForElement(5);
		actualData.add(page.locator(cartpage.cartTitleCount).textContent());
		expectedData.add(testData.get("CartBulkBookTitleCount"));
		Assert.assertEquals(expectedData, actualData);
	}

	@Test(priority = 4)
	public void verifyDeleteNewCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Spotlight_Checkbox.json", "verifyDeleteNewCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		spotlightchkbx.clickElement(spotlightchkbx.bcklnkMyCarts);
		searchpage.waitForElement(3);
		spotlightchkbx.dltNewCart();
		spotlightchkbx.clickElement(spotlightchkbx.btnDeleteCartPopup);

		actualData.add(page.locator(spotlightchkbx.dltCnfrm).textContent());
		expectedData.add(testData.get("CartDeleteSuccessMessage"));
		Assert.assertEquals(expectedData, actualData);

		searchpage.waitForElement(3);
		clickElement(spotlightchkbx.navClpseArrow);

	}

	@Test(priority = 5)
	public void AddSingleTitleCuratedList() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Spotlight_Checkbox.json", "AddToCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		verifyCreateNewCart();

		clickElement(spotlightchkbx.mnuCuratedLists);
		clickElement(spotlightchkbx.curatedList);
		searchpage.waitForElement(5);
		clickElement(spotlight.SelectAll);
		clickElement(spotlight.gblchkbx);
		clickElement(spotlight.chkbxFirstTitle);
		clickElement(spotlight.addToCartdrpdwn);
		spotlightchkbx.addToCart();

		actualData.add(page.locator(curatedList.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAddtoMessage"));
		Assert.assertEquals(expectedData, actualData);

		verifyTitlesInCart();
		verifyDeleteNewCart();
		searchpage.waitForElement(2);
		spotlightchkbx.clickIfExistsLibMgt();
	}

	@Test(priority = 6)
	public void AddSingleTitleSearchPage() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Spotlight_Checkbox.json", "AddToCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		verifyCreateNewCart();

		clickElement(spotlightchkbx.Search);
		clickElement(spotlightchkbx.SearchButton);
		clickElement(spotlight.SelectAll);
		clickElement(spotlight.gblchkbx);
		clickElement(spotlight.chkbxFirstTitle);
		clickElement(spotlight.addToCartdrpdwn);
		spotlightchkbx.addToCart();

		actualData.add(page.locator(curatedList.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAddtoMessage"));
		Assert.assertEquals(expectedData, actualData);
		clickElement(spotlightchkbx.Back);

		verifyTitlesInCart();
		verifyDeleteNewCart();
		searchpage.waitForElement(2);
		spotlightchkbx.clickIfExistsLibMgt();
	}

	@Test(priority = 7)
	public void AddSingleTitleMyCollectionPage() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Spotlight_Checkbox.json", "AddToCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		verifyCreateNewCart();

		clickElement(spotlightchkbx.MyCollection);
		clickElement(spotlightchkbx.SearchButton);
		clickElement(spotlight.SelectAll);
		clickElement(spotlight.gblchkbx);
		clickElement(spotlight.chkbxFirstTitle);
		clickElement(spotlightchkbx.MyCollectionAddtoCartdrpdwn);
		spotlightchkbx.addToCart();

		actualData.add(page.locator(curatedList.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAddtoMessage"));
		Assert.assertEquals(expectedData, actualData);
		clickElement(spotlightchkbx.Back);

		verifyTitlesInCart();
		verifyDeleteNewCart();
		searchpage.waitForElement(2);
		spotlightchkbx.clickIfExistsLibMgt();
	}

	@Test(priority = 8)
	public void AddBulkTitlesSpotlight() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Spotlight_Checkbox.json", "AddToCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		verifyCreateNewCart();

		clickElement(spotlight.menuSpotlight);
		clickElement(spotlight.lnkViewAll);
		clickElement(spotlight.SelectAll);
		clickElement(spotlight.addToCartdrpdwn);
		spotlightchkbx.addToCart();

		actualData.add(page.locator(curatedList.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAddtoMessage"));
		Assert.assertEquals(expectedData, actualData);

		verifyBulkTitlesInCart();
		verifyDeleteNewCart();
		searchpage.waitForElement(2);
		spotlightchkbx.clickIfExistsLibMgt();
	}

	@Test(priority = 9)
	public void AddBulkTitlesCuratedList() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Spotlight_Checkbox.json", "AddToCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		verifyCreateNewCart();

		clickElement(spotlightchkbx.mnuCuratedLists);
		clickElement(spotlightchkbx.curatedList);
		clickElement(spotlight.SelectAll);
		clickElement(spotlight.addToCartdrpdwn);
		spotlightchkbx.addToCart();

		actualData.add(page.locator(curatedList.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAddtoMessage"));
		Assert.assertEquals(expectedData, actualData);

		verifyBulkTitlesInCart();
		verifyDeleteNewCart();
		searchpage.waitForElement(2);
		spotlightchkbx.clickIfExistsLibMgt();
	}

	@Test(priority = 10)
	public void AddBulkTitlesSearch() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Spotlight_Checkbox.json", "AddToCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		verifyCreateNewCart();

		clickElement(spotlightchkbx.Search);
		clickElement(spotlightchkbx.SearchButton);
		clickElement(spotlight.SelectAll);
		clickElement(spotlight.addToCartdrpdwn);
		spotlightchkbx.addToCart();

		actualData.add(page.locator(curatedList.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAddtoMessage"));
		Assert.assertEquals(expectedData, actualData);
		clickElement(spotlightchkbx.Back);

		verifyBulkTitlesInCart();
		verifyDeleteNewCart();
		searchpage.waitForElement(2);
		spotlightchkbx.clickIfExistsLibMgt();
	}

	// @Test
	public void AddBulkTitlesMyCollection() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Spotlight_Checkbox.json", "AddToCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		verifyCreateNewCart();

		clickElement(spotlightchkbx.MyCollection);
		clickElement(spotlightchkbx.SearchButton);
		clickElement(spotlight.SelectAll);
		clickElement(spotlightchkbx.MyCollectionAddtoCartdrpdwn);
		spotlightchkbx.addToCart();

		actualData.add(page.locator(curatedList.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAddtoMessage"));
		Assert.assertEquals(expectedData, actualData);
		clickElement(spotlightchkbx.Back);

		verifyBulkTitlesInCart();
		verifyDeleteNewCart();
		searchpage.waitForElement(2);
		spotlightchkbx.clickIfExistsLibMgt();
	}

}
