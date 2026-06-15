package TestCases;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import java.util.ArrayList;
import java.util.Map;

import com.aventstack.extentreports.Status;
import com.microsoft.playwright.Locator;

import BaseClass.PlaywrightFactory;
import TestPages.SearchPage;

public class SearchAdv_Test extends PlaywrightFactory {

	@BeforeClass
	public void setupBefore() throws Exception {

		searchpage = new SearchPage(page);
		searchpage.clickOnSearch();
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "searchdetails");

		searchpage.clickSearchButton();
		searchpage.editorDropdown(testData.get("Book_PageSize"));
		searchpage.clseLftPnlIfExists();
	}

	@Test
	public void VerifyTitle() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyTitle");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Entering Title Details");

		searchpage.enterBookTitle(testData.get("Book_Title"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("Book_Title"));

		extentTest.get().log(Status.INFO, "Verified the details of Title results");

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifyAuthor() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyAuthor");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Entering Author Details");

		searchpage.enterBookAuthor(testData.get("Book_Author"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("Book_Author"));

		extentTest.get().log(Status.INFO, "Verified the details of Author results");

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifySeries() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifySeries");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Entering Series Details");

		searchpage.enterBookSeries(testData.get("Book_Series"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("Book_Series"));

		extentTest.get().log(Status.INFO, "Verified the details of Series results");

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifyNarrator() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyNarrator");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Enter Narrator Details");

		searchpage.enterBookNarrator(testData.get("Book_Narrator"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("Book_Narrator"));

		extentTest.get().log(Status.INFO, "Verified the details of Narrator results");

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifyPreSaleFilterTitles() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchCombinations.json",
				"VerifyPreSaleFilterTitlesAndPublisher");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Select Only Presale Titles option");

		searchpage.enterBookTitle(testData.get("OnlyPreSale_Title"));
		searchpage.preSaleOnlyIncludeTitles(testData.get("Only Include Pre-Sale Titles"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();
		searchpage.containsVerify(searchpage.AllElements, testData.get("OnlyPreSale_Title"));
		searchpage.clickElement(searchpage.Back);

		searchpage.clickClearButton();
		searchpage.enterBookTitle(testData.get("IncludePreSale_Title"));
		searchpage.publisher(testData.get("Book_Publisher"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();
		searchpage.containsVerify(searchpage.AllElements, testData.get("IncludePreSale_Title"));
		searchpage.clickElement(searchpage.Back);

		searchpage.clickClearButton();
		searchpage.enterBookTitle(testData.get("ExcludePreSale_Title"));
		searchpage.preSaleExcludeTitles(testData.get("ExcludePreSale"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();
		searchpage.containsVerify(searchpage.AllElements, testData.get("ExcludePreSale_Title"));

		extentTest.get().log(Status.INFO, "Verified the details of Presale results");

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifyHoldRatio() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyHoldRatio");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Enter Hold Ratio Details");

		searchpage.enterBookHoldRatio(testData.get("Book_HoldRatio"));
		searchpage.enterBookAuthor(testData.get("Book_Author"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("Book_Title"));

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifyPublisher() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyPublisher");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Enter Publisher Detail");

		searchpage.enterBookTitle(testData.get("Book_Title"));
		searchpage.enterBookAuthor(testData.get("Book_Author"));
		searchpage.publisher(testData.get("Book_Publisher"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("Book_Publisher"));

		extentTest.get().log(Status.INFO, "Verified the details of Publisher results");

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifyContentProvider() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyContentProvider");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Enter Content Provider Details");

		searchpage.enterBookTitle(testData.get("Book_Title"));
		searchpage.contentProviders(testData.get("Book_ContentProvider"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("Book_ContentProvider"));

		extentTest.get().log(Status.INFO, "Verified the details of Content Provider results");

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifyFormat() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyFormat");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Selecting Format Details");

		searchpage.enterBookTitle(testData.get("Book_MP3Title"));
		searchpage.uncheckEPUBAndPDF();
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();
		searchpage.containsVerify(searchpage.AllElements, testData.get("Format_MP3"));

		searchpage.clickElement(searchpage.Back);
		searchpage.uncheckEPUBAndMP3();
		searchpage.enterBookTitle(testData.get("Book_PDFTitle"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();
		searchpage.containsVerify(searchpage.AllElements, testData.get("Format_PDF"));

		searchpage.clickElement(searchpage.Back);
		searchpage.uncheckPDFAndMP3();
		searchpage.enterBookTitle(testData.get("Book_EPUBTitle"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();
		searchpage.containsVerify(searchpage.AllElements, testData.get("Format_EPUB"));

		extentTest.get().log(Status.INFO, "Verified the details of Author results");

		searchpage.clseLftPnlIfExists();
	}

	@Test
	public void VerifyCategoryAndSubject() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyCategoryAndSubject");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Select Category and Audience Details");

		searchpage.enterBookTitle(testData.get("Book_Title"));
		searchpage.catergoryAndSubject(testData.get("CategoryAndSubject"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("Verify_CategoryAndSub"));

		extentTest.get().log(Status.INFO, "Verified the details of Author results");

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifyAudience() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyAudience");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Entering Audience Details");

		searchpage.enterBookTitle(testData.get("Book_Title"));
		searchpage.audience(testData.get("Book_Audience"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("Book_Audience"));

		extentTest.get().log(Status.INFO, "Verified the details of Author results");

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifyPricing() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyPricing");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Enter Min and Max pricing Details");

		searchpage.enterBookTitle(testData.get("Book_Title"));
		searchpage.enterPrice(testData.get("Book_Min"), testData.get("Book_Max"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("Book_Price"));

		extentTest.get().log(Status.INFO, "Verified the details of Pricing result");

		searchpage.clseLftPnlIfExists();

	}

	// @Test - Need to test
	public void VerifyPublishedWithin() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyPublishedWithin");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Selecting Published Within Details");

		searchpage.enterBookTitle(testData.get("Book_Title"));
		searchpage.enterBookAuthor(testData.get("Book_Author"));
		searchpage.languages(testData.get("Book_Language"));
		searchpage.publisher(testData.get("Book_Publisher"));
		searchpage.enterPrice(testData.get("Book_Min"), testData.get("Book_Max"));
		searchpage.clickElement(searchpage.drpdwnpublishedWithin);
		searchpage.selectDropdownSpecificSearchEquals(testData.get("Custom_Filter"), searchpage.publicationList);
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("Published_Date"));

		extentTest.get().log(Status.INFO, "Verified the details of Published Date");

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifyDateAddedToCat() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyDateAddedToCat");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Enter the title details");

		searchpage.enterBookTitle(testData.get("Book_Title"));
		searchpage.enterBookAuthor(testData.get("Book_Author"));
		searchpage.enterBookSeries(testData.get("Book_Series"));
		searchpage.languages(testData.get("Book_Language"));
		searchpage.contentProviders(testData.get("Book_Provider"));
		searchpage.enterPrice(testData.get("Book_Min"), testData.get("Book_Max"));
		searchpage.waitForElement(2);
		searchpage.clickElement(searchpage.drpdwnAddedToCAT);
		searchpage.waitForElement(2);
		searchpage.selectDropdownSpecificSearchEquals(testData.get("Custom_Filter"), searchpage.publicationList);
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("AddedToCAT_Date"));
		extentTest.get().log(Status.INFO, "Verified the details of Added to CAT Date");
		searchpage.clseLftPnlIfExists();
	}

	@Test
	public void VerifyLanguage() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyLanguage");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Enter Language Details");

		searchpage.languages(testData.get("Book_Language"));
		searchpage.enterBookTitle(testData.get("Book_Title"));

		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("Book_Language"));
		extentTest.get().log(Status.INFO, "Verified the details of Language results");

		searchpage.clseLftPnlIfExists();

	}

	// @Test /****** Bug Logged - CL-9401 *****/
	public void VerifyPPUTitles() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyPPUTitles");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Verify with the PPU Filter Titles");

		searchpage.enterBookTitle(testData.get("Inlcude_PPUTitle"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();
		searchpage.containsVerify(searchpage.AllElements, testData.get("Inlcude_PPUTitle"));
		searchpage.clickElement(searchpage.Back);
		extentTest.get().log(Status.INFO, "Verified the Include PPU Titles");

		searchpage.enterBookTitle(testData.get("OnlyInclude_PPUTitle"));
		searchpage.languages(testData.get("Book_Language"));
		searchpage.OnlyIncludePPUTitles(testData.get("Only_Include_PPU"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.waitForElement(90);
		searchpage.loadResult();
		searchpage.containsVerify(searchpage.AllElements, testData.get("OnlyInclude_PPUTitle"));
		searchpage.clickElement(searchpage.Back);
		extentTest.get().log(Status.INFO, "Verified the Only Include PPU Titles");

		searchpage.enterBookTitle(testData.get("Exclude_PPUTitle"));
		searchpage.ExcludePPUTitles(testData.get("Exclude_PPU"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();
		searchpage.containsVerify(searchpage.AllElements, testData.get("Exclude_PPUTitle"));
		extentTest.get().log(Status.INFO, "Verified the Exclude PPU Titles");

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifyPreSaleTitle() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyPreSaleTitle");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Enter PreSale Title Details");

		searchpage.enterBookTitle(testData.get("Book_Title"));
		searchpage.publisher(testData.get("Book_Publisher"));

		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("PreSaleLabel"));
		extentTest.get().log(Status.INFO, "Verified the details of PreSale title");

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifyPPUTitle() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyPPUTitle");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Enter PreSale Title Details");

		searchpage.enterBookTitle(testData.get("Book_Title"));
		searchpage.enterBookAuthor(testData.get("Book_Author"));
		searchpage.enterBookSeries(testData.get("Book_Series"));
		searchpage.enterBookNarrator(testData.get("Book_Narrator"));

		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.containsVerify(searchpage.AllElements, testData.get("PPULabel"));
		extentTest.get().log(Status.INFO, "Verified the details of PPU title");

		searchpage.clseLftPnlIfExists();

	}

	// @Test - Need to test
	public void VerifyHiddenProviders() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyHiddenProviders");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Enter PreSale Title Details");

		searchpage.waitForElement(10);
		searchpage.clickElement(searchpage.ContentProviders);
		// searchpage.scrollToBottom(searchpage.lastContentProvider);
		searchpage.clickElement(searchpage.lastContentProvider);

		// searchpage.containsVerify(searchpage.AllElements, testData.get("PPULabel"));
		extentTest.get().log(Status.INFO, "Verified the details of PPU title");

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifySeriesNamePresentOrNot() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifySeriesNamePresentOrNot");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Enter Series Name in Search field");

		searchpage.enterBookSeries(testData.get("Book_Series"));

		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.clickOnBackButton();

		searchpage.elementPresentorNot(searchpage.SeriesName);

		searchpage.clseLftPnlIfExists();

	}
	
	@Test
	public void VerifyUpdateQuantity() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyUpdateQuantity");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Enter Series Name in Search field");

		searchpage.enterBookSeries(testData.get("Book_Series"));

		searchpage.clickElement(searchpage.SearchButton);
		searchpage.loadResult();

		searchpage.clickOnBackButton();

		searchpage.elementPresentorNot(searchpage.SeriesName);

		searchpage.clseLftPnlIfExists();

	}

	@Test
	public void VerifyQuickSearchByTitle() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyUpdateQuantity");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		
		cartTest.verifyCreateNewCart();
		
		searchpage.navigateToCartAndSearchPage();
		extentTest.get().log(Status.INFO, "Entering the Title ISBN on Quick Search Field ");
		searchpage.quickSearchByISBNUpdate();

		extentTest.get().log(Status.INFO, "Searching and verifying the Results");

		searchpage.loadResult();
		actualData.add(searchpage.actualVerify(searchpage.TitleCount));
		expectedData.add(testData.get("Book_TitleCount"));
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Titles Count has been Verified");
		
		searchpage.clearAndfillText(searchpage.txtQuantity, testData.get("Quantity"));
		searchpage.clickElement(searchpage.btnAddtoCart);
		
		actualData.add(page.locator(cartpage.TitlesAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAddtoMessage"));
		extentTest.get().log(Status.INFO, "Verified with the success message of creating a new cart");
		
		
		searchpage.clseLftPnlIfExists();
		
		verifyAddToCart();
		verifyDeleteNewCart();

	}
	
	public void verifyAddToCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyUpdateQuantity");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		extentTest.get().log(Status.INFO, "Navigate to Carts Page");
		searchpage.clseLftPnlIfExists();
		cartpage.navigateToCartPage();
		
		extentTest.get().log(Status.INFO, "Select the respective Cart");
		cartpage.sltNewCart();

		cartpage.loadCartResult();
		baseTest.waitForElement(3);
		
		actualData.add(page.locator(cartpage.cartTitleCount).textContent());
		expectedData.add(testData.get("CartBookTitleCount"));
		Assert.assertEquals(expectedData, actualData);
		
		extentTest.get().log(Status.INFO, "Verified wit the Titles Count on Cart");
	}
	
	public void verifyDeleteNewCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "VerifyUpdateQuantity");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		extentTest.get().log(Status.INFO, "Click on the delete icon on Cart");
		
		searchpage.clickElement(cartpage.bcklnkMyCarts);
		cartpage.dltNewCart();
		searchpage.clickElement(cartpage.btnDeleteCartPopup);

		actualData.add(page.locator(cartpage.dltCnfrm).textContent());
		expectedData.add(testData.get("CartDeleteSuccessMessage"));
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Delete the Cart and verified the success message");
		
		spotlightchkbx.clickIfExistsLibMgt();
	}
	
	public void verifyTitlesCount() throws Exception {
		
		Map<String, String> testData = baseTest.readJsonElement("SearchData.json", "verifyTitlesCount");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		extentTest.get().log(Status.INFO, "Do the Search");
		
		Locator titles = page.locator(searchpage.searchAllTitles);
		titles.first().waitFor();

		int count = titles.count();
		System.out.println("Total titles: " + count);
		
		for (int i = 0; i < titles.count(); i++) {
		    String text = titles.nth(i).textContent();
		    System.out.println(text);
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
