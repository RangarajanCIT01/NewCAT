package TestCases;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;

import java.util.ArrayList;
import java.util.Map;

import BaseClass.PlaywrightFactory;
import TestPages.SearchPage;
import TestPages.SettingsPage;

public class Settings_Test extends PlaywrightFactory {

	@BeforeClass
	public void setupBefore() throws Exception {

		searchpage = new SearchPage(page);
		/*
		 * searchpage.clickOnSearch(); Map<String, String> testData =
		 * baseTest.readJsonElement("SearchData.json", "searchdetails");
		 * 
		 * searchpage.clickSearchButton();
		 * searchpage.editorDropdown(testData.get("Book_PageSize"));
		 * searchpage.clseLftPnlIfExists();
		 */
	}

	@Test(priority = 1)
	public void verifyPatronSettings() throws Exception {
		settings.clickOnSettings();
		settings.clickOnPatron();
		settings.enterCheckoutsPerPatron();
		settings.enterHoldsPerPatron();
		settings.enterMonthlySuggestionsPerPatron();
		settings.enterHoldQueueReservations();
		settings.enterDefaultLoanPeriod();
		searchpage.loadResult();
		settings.clickUpdate();
		settings.verifySuccessMessage();
	}

	@Test(priority = 2)
	public void verifyLibrarySettings() throws Exception {
		settings.clickOnSettings();
		settings.clickEditSupportEmail();
		settings.enterSupportingEmail();
		settings.clickOnSaveButton();
		searchpage.loadResult();

		settings.clickEditLibraryWebsite();
		settings.enterLibraryWebsite();
		settings.clickOnSaveButton();
		searchpage.loadResult();
		// settings.verifySuccessMessage();

		settings.clickEditSupportWebsite();
		settings.enterSupportWebsite();
		settings.clickOnSaveButton();
		searchpage.loadResult();
		// settings.verifySuccessMessage();

		settings.clickElement(settings.DefaultLogo);
		settings.clickElement(settings.edtLanguage);
		settings.enterDefaultLanguage();
		settings.clickOnSaveButton();
		searchpage.loadResult();
		// settings.verifySuccessMessage();
	}

	@Test(priority = 3)
	public void verifyLibraryStaffSettings() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("SettingsData.json", "verifyLibraryStaff");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		settings.clickOnSettings();
		searchpage.loadResult();

		settings.clickOnLibraryStaff();
		settings.clickOnAddUser();
		settings.clickOnAddUserButton();
		settings.enterEmailAddress();
		settings.enterFirstName();
		settings.enterLastName();
		settings.selectLibraryManager();
		settings.selectShelfManager();
		settings.userStatus();
		searchpage.loadResult();
		searchpage.waitForElement(5);
		settings.clickOnAddUserButton();

		actualData.add(page.locator(settingsPage.txtUserAdded).textContent());
		expectedData.add(testData.get("SuccessMessage"));
		Assert.assertEquals(expectedData, actualData);

	}

	@Test(priority = 4)
	public void verifyPayPerUse() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPayPerUse");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		settings.clickOnSettings();
		settings.clickOnPayPerUse();
		searchpage.loadResult();
		settings.enterEbookMonthlyBudget();
		settings.enterMaxTitlePrice();
		settings.enterMaxPatronLimit();
		// settings.selectBuyer();
		// settings.selectEmailNotification();
		settings.enterPOReference();

		settings.enterAudioMonthlyBudget();
		settings.enterAudioMaxTitlePrice();
		settings.enterAudioMaxPatronLimit();
		// settings.selectAudioBuyer();
		// settings.selectAudioEmailNotification();
		settings.enterAudioPOReference();

		searchpage.clickElement(settingsPage.btnSave);
		searchpage.loadResult();
		searchpage.waitForElement(10);

		Locator txtMonthlyBudget = page.locator(settingsPage.MonthlyBudget);
		String value = txtMonthlyBudget.textContent();

		Assert.assertEquals(value, testData.get("EBook_MonthlyBudget"));
	}

	// @Test(priority=5)
	public void verifyDisplayCategory() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPatronSettings");
		settings.clickOnSettings();
		settings.clickOnPatron();
		settings.clickElement(settings.icnExpand);
		settings.clickElement(settings.mnuDisplayCategories);
		settings.fillText(settings.txtfldSubject, testData.get("RestrictCategory"));
		waitForElement(3);
		settings.clickElement(settings.icnSearch);
		waitForElement(3);
		settings.clickElement(settings.lnkRestrict);
		waitForElement(3);
	}

	// @Test(priority=6)
	public void verifyRestrictCategory() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPatronSettings");
		settings.clickOnSettings();
		settings.clickOnPatron();
		settings.clickElement(settings.icnExpand);
		waitForElement(3);
		settings.clickElement(settings.icnSearch);
		waitForElement(3);
		settings.clickElement(settings.lnkRemove);
		waitForElement(3);
	}
}
