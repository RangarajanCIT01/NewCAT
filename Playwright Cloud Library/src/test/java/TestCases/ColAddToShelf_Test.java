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

public class ColAddToShelf_Test extends PlaywrightFactory {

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

	@Test(priority = 1)
	public void verifyCreateShelf() throws Exception {

		shelfpage.clickOnShelves();
		shelfpage.clickOnNewShelve();
		shelfpage.manualShelfType();
		shelfpage.enterManualShelfNameForShelves();
		shelfpage.clickOnContinue();
		shelfpage.verifyShelfCreatedForShelves();
	}

	@Test(priority = 2)
	public void verifyAddToShelf() throws Exception {

		searchpage.clickSearchButton();
		collection.selectAllBooks();
		collection.clickElement(collection.btnAddToShelf);
		shelfpage.verifyTitlesAddedSuccessfully();
	}

	@Test(priority = 3)
	public void verifyPublishShelf() throws Exception {

		collection.clickOnBackButton();
		shelfpage.clickOnShelves();
		shelfpage.clickOnShelf();
		shelfpage.verifyShelfTitleCount();
		shelfpage.clickPublish();
		shelfpage.verifyShelfPublishedSuccessfully();
	}

	@Test(priority = 4)
	public void verifyDeleteShelf() throws Exception {

		shelfpage.clickOnShelves();
		shelfpage.clickDeleteShelf("ShelfData.json", "ShelfDetails", "ManualShelfName");
		shelfpage.verifyShelfDeletedSuccessfully();
	}
}