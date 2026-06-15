package TestCases;

import java.util.ArrayList;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import org.testng.Assert;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import BaseClass.PlaywrightFactory;
import TestPages.CartPage;
import TestPages.SearchPage;

public class CuratedLists_Test extends PlaywrightFactory {

	@BeforeClass
	public void setupBefore() throws Exception {

		cartpage = new CartPage(page);
		searchpage = new SearchPage(page);
		searchpage.clickOnSearch();
		Map<String, String> testData = baseTest.readJsonElement("CuratedLists.json", "Editor");

		searchpage.clickSearchButton();
		searchpage.editorDropdown(testData.get("Book_PageSize"));
		searchpage.clseLftPnlIfExists();
	}

	@Test(priority = 1)
	public void verifyCreateNewCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CuratedLists.json", "verifyCreateNewCart");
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
		// Assert.assertEquals(expectedData, actualData);
	}

	@Test(priority = 2)
	public void AddToCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CuratedLists.json", "AddToCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		clickElement(curatedList.mnuCuratedLists);
		clickElement(curatedList.lnkViewAll);
		clickElement(curatedList.curatedListItem);
		clickElement(curatedList.SelectAll);
		clickElement(curatedList.addToCartdrpdwn);
		curatedList.addToCart();

		actualData.add(page.locator(curatedList.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAddtoMessage"));
		Assert.assertEquals(expectedData, actualData);

	}

	@Test(priority = 3)
	public void verifyTitlesInCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CuratedLists.json", "verifyTitlesInCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		clickElement(curatedList.cart);
		clickElement(curatedList.mnuMyCarts);

		curatedList.sltNewCart();

		cartpage.loadCartResult();

		searchpage.waitForElement(4);
		actualData.add(page.locator(cartpage.cartTitleCount).textContent());
		expectedData.add(testData.get("CartBookTitleCount"));
		Assert.assertEquals(expectedData, actualData);

		spotlightchkbx.clickIfExistsLibMgt();
	}

	@Test(priority = 4)
	public void verifyDeleteNewCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CuratedLists.json", "verifyDeleteNewCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		curatedList.clickElement(curatedList.bcklnkMyCarts);
		curatedList.dltNewCart();
		curatedList.clickElement(curatedList.btnDeleteCartPopup);

		actualData.add(page.locator(curatedList.dltCnfrm).textContent());
		expectedData.add(testData.get("CartDeleteSuccessMessage"));
		Assert.assertEquals(expectedData, actualData);

	}

	@Test(priority = 5)
	public void verifyWithAudioFilter() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CuratedLists.json", "verifyWithAudioFilter");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		spotlightchkbx.clickIfExistsLibMgt();
		curatedList.clickElement(curatedList.mnuCuratedLists);
		curatedList.clickElement(curatedList.imgCurated);
		cartpage.loadCartResult();
		page.mouse().wheel(0, 5000);
		searchpage.waitForElement(4);
		curatedList.clickElement(curatedList.drpdwnFormat);
		searchpage.waitForElement(2);
		page.locator("//div[@role='option']//span[text()='MP3']").click();
		
		searchpage.waitForElement(2);
		Locator books = page.locator(".bookHover");

		assertThat(books.first()).isVisible();

		for (int i = 0; i < books.count(); i++) {
		    Locator book = books.nth(i);

		    assertThat(book.locator("img.book-label"))
		        .hasAttribute("alt", "Audiobook");
		}

		//curatedList.clickElement(curatedList.lnkBack);
		searchpage.waitForElement(2);

	}
	
	@Test(priority = 6)
	public void verifyWithEPUBFilter() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CuratedLists.json", "verifyWithEPUBFilter");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		spotlightchkbx.clickIfExistsLibMgt();
		curatedList.clickElement(curatedList.mnuCuratedLists);
		curatedList.clickElement(curatedList.imgCurated);
		cartpage.loadCartResult();
		page.mouse().wheel(0, 5000);
		searchpage.waitForElement(4);
		curatedList.clickElement(curatedList.drpdwnFormat);
		searchpage.waitForElement(2);
		page.locator("//div[@role='option']//span[text()='EPUB']").click();
		page.mouse().wheel(0, 5000);
		
		searchpage.waitForElement(2);
		Locator books = page.locator(".bookHover");

		assertThat(books.first()).isVisible();

		for (int i = 0; i < books.count(); i++) {
		    Locator book = books.nth(i);

		    assertThat(book.locator("img.book-label"))
		        .hasAttribute("alt", "eBook");
		}

		//curatedList.clickElement(curatedList.lnkBack);
		searchpage.waitForElement(2);

	}
	
	@Test(priority = 7)
	public void verifyWithPDFFilter() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CuratedLists.json", "verifyWithPDFFilter");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		spotlightchkbx.clickIfExistsLibMgt();
		curatedList.clickElement(curatedList.mnuCuratedLists);
		curatedList.clickElement(curatedList.imgCurated);
		cartpage.loadCartResult();
		page.mouse().wheel(0, 5000);
		searchpage.waitForElement(4);
		
		curatedList.clickElement(curatedList.drpdwnFormat);
		searchpage.waitForElement(2);
		page.locator("//div[@role='option']//span[text()='PDF']").click();
		page.mouse().wheel(0, 5000);
		
		searchpage.waitForElement(2);
		Locator books = page.locator(".bookHover");

		assertThat(books.first()).isVisible();

		for (int i = 0; i < books.count(); i++) {
		    Locator book = books.nth(i);

		    assertThat(book.locator("img.book-label"))
		        .hasAttribute("alt", "eBook");
		}

		//curatedList.clickElement(curatedList.lnkBack);
		searchpage.waitForElement(2);

		//curatedList.clickElement(curatedList.lnkBack);
		searchpage.waitForElement(2);

	}

}
