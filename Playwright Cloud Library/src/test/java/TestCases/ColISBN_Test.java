package TestCases;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.Assert;
import java.util.ArrayList;
import java.util.Map;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import com.aventstack.extentreports.Status;

import BaseClass.PlaywrightFactory;
import TestPages.MyCollectionPage;
import TestPages.SearchPage;

public class ColISBN_Test extends PlaywrightFactory {

	@BeforeClass
	public void setupBefore() throws Exception {

		searchpage = new SearchPage(page);
		collection = new MyCollectionPage(page);
		collection.clickOnMyCollection();
		Map<String, String> testData = baseTest.readJsonElement("CollectionData.json", "Setup");

		searchpage.clickSearchButton();
		searchpage.editorDropdown(testData.get("Book_PageSize"));
		searchpage.clseLftPnlIfExists();
	}

	@Test(priority=1)
	public void VerifyColSearchByIsbn() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CollectionData.json", "VerifyColSearchByIsbn");

		searchpage.clseLftPnlIfExists();
		collection.navigateToCartAndCollectionPage();
		extentTest.get().log(Status.INFO, "Entering ISBN Details");

		collection.clickOnIsbnTab();
		collection.enterIsbn(testData.get("Book_ISBN"));
		collection.clickOnIsbnSearchButton();
		searchpage.containsVerify(searchpage.AllElements, testData.get("Book_Title"));

		extentTest.get().log(Status.INFO, "Verified the details of ISBN Title result");

		searchpage.clseLftPnlIfExists();
	}

	@Test(priority=2)
	public void VerifyColSearchByMultipleIsbn() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CollectionData.json", "VerifyColSearchByMultipleIsbn");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		collection.navigateToCartAndCollectionPage();
		extentTest.get().log(Status.INFO, "Entering Multiple ISBN's Details");

		collection.clickOnIsbnTab();
		collection.enterIsbn(testData.get("Book_ISBNS"));
		collection.clickOnIsbnSearchButton();
		searchpage.loadResult();

		actualData.add(searchpage.actualVerify(searchpage.TitleCount));
		expectedData.add(testData.get("Book_TitleCount"));
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Verified the details of multiple ISBN Titles result");

		searchpage.clseLftPnlIfExists();
	}

	@Test(priority=3)
	public void searchByUploadIsbn() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CollectionData.json", "searchByUploadIsbn");

		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		collection.navigateToCartAndCollectionPage();
		extentTest.get().log(Status.INFO, "Entering Multiple ISBN's Details");

		collection.clickOnIsbnTab();
		collection.uploadIsbnFile();
		searchpage.waitForElement(2);
		waitForElement(5);
		searchpage.loadResult();

		actualData.add(searchpage.actualVerify(searchpage.TotalNotMatched));
		expectedData.add(testData.get("Book_NotMatched"));
		Assert.assertEquals(expectedData, actualData);

		searchpage.loadResult();
		actualData.add(searchpage.actualVerify(searchpage.TitleCount));
		expectedData.add(testData.get("Book_Matched_Isbn"));
		Assert.assertEquals(expectedData, actualData);

		waitForElement(5);

		searchpage.clickElement(SearchPage.leftPnlClse);
		searchpage.navigateToCartAndSearchPage();
	}
	
	@Test(priority=4)
	public void VerifyChangeAudience() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CollectionData.json", "VerifyChangeAudience");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		searchpage.clseLftPnlIfExists();
		collection.navigateToCartAndCollectionPage();
		extentTest.get().log(Status.INFO, "Navigate to ISBN tab");
		
		collection.clickOnIsbnTab();
		collection.enterIsbn(testData.get("Book_ISBN"));
		collection.clickOnIsbnSearchButton();
		searchpage.containsVerify(searchpage.AllElements, testData.get("Book_Title"));
		searchpage.containsVerify(searchpage.AllElements, testData.get("DefaultAudience"));
		extentTest.get().log(Status.INFO, "Verify with the default audience");
				
		searchpage.clickElement(searchpage.EditorDropdown);
		searchpage.clickElement(collection.lnkChangeAudience);
		baseTest.waitForElement(3);
		collection.updateAudience();
		extentTest.get().log(Status.INFO, "Update the audience");
		
		searchpage.clickElement(collection.chkbxGlbl);		
		searchpage.clickElement(collection.btnSave);
		searchpage.containsVerify(searchpage.AllElements, testData.get("UpdatedAudience"));
		extentTest.get().log(Status.INFO, "Verify with the Updated audience");
		
		searchpage.clseLftPnlIfExists();

	}
	
	@Test(priority=5)
	public void VerifyClearAudience() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CollectionData.json", "VerifyChangeAudience");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();
	
		extentTest.get().log(Status.INFO, "Open the title with updated audience");
		
		searchpage.clickElement(searchpage.EditorDropdown);
		searchpage.clickElement(collection.lnkChangeAudience);
		searchpage.clickElement(collection.chkbxGlbl);	
		searchpage.clickElement(collection.lnkClearAudience);
		searchpage.clickElement(collection.btnYes);	
		searchpage.containsVerify(searchpage.AllElements, testData.get("DefaultAudience"));
		extentTest.get().log(Status.INFO, "Update the audience and verify with the default audience");
	
		searchpage.clseLftPnlIfExists();

	}

	// @Test
	public void verifyAddToShelf() throws Exception {
		collection = new MyCollectionPage(page);

		collection.selectAllBooks();
		collection.addToShelf();
		collection.verifyShelfCreatedSuccessfully();
	}

	// @Test
	public void verifyCreateShelf() throws Exception {
		shelfpage.clickOnShelves();
		shelfpage.clickOnNewShelve();
		shelfpage.manualShelfType();
		shelfpage.enterManualShelfName();
		shelfpage.enterManualShelfDescription();
		shelfpage.clickOnContinue();
		shelfpage.verifyShelfCreatedSuccessfully();
	}

	// @Test
	public void verifyAddToShelf1() throws Exception {
		collection.selectAllBooks();
		collection.addToShelf();
		collection.verifyShelfCreatedSuccessfully();
	}

	// @Test
	public void verifyBookAddedToShelf() throws Exception {
		collection.clickOnBackButton();

		shelfpage.clickOnShelves();
		// obj1.clickOnDrafts();
		shelfpage.clickOnShelf();

		shelfpage.selectBookCheckbox();
		shelfpage.clickPublish();

		boolean publishBook = shelfpage.verifyShelfPublishedSuccessfully();
		Assert.assertTrue(publishBook);
	}

	// @Test
	public void searchByUploadIsbn1() throws Exception {
		collection.clickOnMyCollection();
		collection.clickOnIsbnTab();
		collection.uploadIsbnFile();
		collection.verifyNotMatchedIsbnCount();
		collection.verifyMatchedIsbnCount();

	}
}