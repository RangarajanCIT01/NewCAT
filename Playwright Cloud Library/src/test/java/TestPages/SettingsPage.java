package TestPages;

import java.util.Map;
import java.util.Random;

import org.testng.Assert;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import BaseClass.BaseTest;

public class SettingsPage extends BaseTest {

	// References
	public Page page;

	// String Locators -Object Repository -OR
	public String Settings = "//span[@class='settingsBtn']";
	public String SupportEmailEdit = "//button[@class='primary mark-ready-button']";
	public String EnterSupportEmail = "//input[@name='SupportEmail']";
	public String SaveButton = "//button[@class='primary confirm-button']";
	public String EnterLibraryWebsite = "//input[@name='LibraryWebsite']";
	public String EnterSupportWebsite = "//input[@name='SupportWebsite']";

	public String editSupportWebsite = "//h4[text()='Support Website']//following::button[text()='Edit'][1]";
	public String LanguageDropdown = "//span[@class='ant-select-selection-item']";
	public String LanguageElementList = "//div[@class='ant-select-item-option-content']";
	public String edtLanguage = "//h4[text()='Default Language']//following::button[text()='Edit'][1]";
	public String DefaultLogo = "//h4[text()='Library Logo']";

	// PatronTab
	public String PatronTab = "//div[@role='tab' and contains(text(),'Patron')]";
	public String CheckoutsPerPatron = "//input[@name='MaxLoanedDocuments']";
	public String HoldsPerPatron = "//input[@name='MaxHeldDocuments']";
	public String MonthlySuggestions = "//input[@name='MaxPatronWishes']";
	public String HoldQueueReservations = "//input[@name='MaxHoldTimeDuration']";
	public String DefaultLoanPeriod = "//input[@name='MaxLoanTimeDuration']";
	public String Update = "//button[@class='primary confirm-button']";
	public String NoButton = "//button[@class='smallRed confirm-button']";
	public String SuccessMessage = "//span[text()='The save was successful!']";
	public String icnExpand = "//img[@class='rotateimg90']";
	public String mnuDisplayCategories = "//div[text()='Display Categories']";
	public String txtfldSubject = "//input[@placeholder='Subject']";
	public String icnSearch = "//span[@class='anticon anticon-search']";
	public String lnkRestrict = "//div[text()='FICTION']/following::span[text()=\"Restrict\"][1]";
	public String mnuRestrictedCategories = "//div[text()='Restricted Categories']";
	public String lnkRemove = "//div[text()='FICTION']/following::span[text()=\"Remove\"][1]";

	// LibraryStaff
	public String LibraryStaff = "//div[contains(text(),'Library Staff')]";
	public String AddUser = "//button[@class='secondary cancel-button']";
	public String EmailAddress = "//input[@name='EmailAddress']";
	public String FirstName = "//input[@name='FirstName']";
	public String LastName = "//input[@name='LastName']";
	public String LibraryManager = "//span[@class='ant-checkbox']//input[@id='IsLibraryAdmin']";
	public String ShelfManager = "//span[@class='ant-checkbox']//input[@id='IsShelfAdmin']";
	public String UserStatus = "//span[@class='ant-radio']//input[@value='2']";
	public String AddUserButton = "//button[@class='primary confirm-button']";
	public String txtUserAdded = "//span[text()='User added successfully']";

	// Pay per Use- Ebook
	public String PayPerUseTab = "//div[contains(text(),'Pay Per Use')]";
	public String MonthlyBudget = "//span[text()='eBook Settings']/following::input[1]";
	public String MaxTitlePrice = "//span[text()='eBook Settings']/following::input[2]";
	public String MaxPatronLimit = "//span[text()='eBook Settings']/following::input[3]";
	public String BuyerDropdown = "//span[text()='eBook Settings']/following::label[text()='Buyer '][1]/following::span[2]";
	public String BuyerList = "//*[@id=\"rc-tabs-0-panel-4\"]/div/div[1]/div[2]/div[4]/div/div/div/div[2]/div/div/div/div[2]/div[1]/div/div";
	public String EmailNotificationDropdown = "//span[text()='eBook Settings']/following::label[text()='Email Notification'][1]/following::div[2]";
	public String EmailList = "//div[@class='ant-select-item-option-content']";
	public String POReference = "//span[text()='eBook Settings']/following::input[6]";
	public String btnSave = "//button[text()='Save']";

	// Pay per Use- Audiobook
	public String AudioMonthlyBudget = "//span[text()='AudioBook Settings']/following::input[1]";
	public String AudioMaxTitlePrice = "//span[text()='AudioBook Settings']/following::input[2]";
	public String AudioMaxPatronLimit = "//span[text()='AudioBook Settings']/following::input[3]";
	public String AudioBuyerDropdown = "//span[@class='ant-select-selection-search']";
	public String AudioBuyerList = "//div[@class='ant-select-item-option-content']";
	public String AudioEmailNotificationDropdown = "//div[@class='ant-select-selection-overflow']";
	public String AudioEmailList = "//div[@class='ant-select-item-option-content']";
	public String AudioPOReference = "//span[text()='AudioBook Settings']/following::input[6]";

	public SettingsPage(Page page) {
		this.page = page;
	}

	public void clickOnSettings() throws Exception {

		clickElement(Settings);
	}

	public void clickEditSupportEmail() {
		page.locator(SupportEmailEdit).first().click();

	}

	public void enterSupportingEmail() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "settingDetails");
		String support_email = testData.get("Support_Email");

		fillText(EnterSupportEmail, support_email);

	}

	public void clickOnSaveButton() throws Exception {
		clickElement(SaveButton);
	}

	public void clickEditLibraryWebsite() {
		page.locator(":nth-match(:text('Edit'), 2)").click();
	}

	public void enterLibraryWebsite() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "settingDetails");
		String library_website = testData.get("Library_Website");

		fillText(EnterLibraryWebsite, library_website);
	}

	public void clickEditSupportWebsite() {
		page.locator(editSupportWebsite).click();
	}

	public void enterSupportWebsite() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "settingDetails");
		String library_website = testData.get("Support_Website");

		clearAndfillText(EnterSupportWebsite, library_website);
	}

	public void clickDefaultLanguage(String data) throws InterruptedException {
		fillText(edtLanguage, data);
	}

	public void enterDefaultLanguage() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "settingDetails");
		String language = testData.get("Language");

		selectDropdownByScrolling(LanguageDropdown, language, LanguageElementList);

	}

	// Patron

	public void clickOnPatron() throws Exception {
		clickElement(PatronTab);
	}

	public void enterCheckoutsPerPatron() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPatronSettings");
		String patron_checkouts = testData.get("Patron_Checkouts");

		clearAndfillText(CheckoutsPerPatron, patron_checkouts);

	}

	public void enterHoldsPerPatron() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPatronSettings");
		String patron_holds = testData.get("Patron_HoldsPer");

		clearAndfillText(HoldsPerPatron, patron_holds);

	}

	public void enterMonthlySuggestionsPerPatron() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPatronSettings");
		String patron_monthlySuggestion = testData.get("Patron_MonthlySuggestions");

		clearAndfillText(MonthlySuggestions, patron_monthlySuggestion);

	}

	public void enterHoldQueueReservations() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPatronSettings");
		String patron_holdqueue = testData.get("Patron_HoldQueue");

		clearAndfillText(HoldQueueReservations, patron_holdqueue);

	}

	public void enterDefaultLoanPeriod() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPatronSettings");
		String patron_loanperiod = testData.get("Patron_Loan");

		clearAndfillText(DefaultLoanPeriod, patron_loanperiod);
	}

	public void clickNo() throws Exception {
		clickElement(NoButton);
	}

	public void clickUpdate() throws Exception {
		clickElement(Update);
	}

	public void verifySuccessMessage() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "settingDetails");
		Locator successMsg = page.locator(SuccessMessage);
		String msgSuccess = successMsg.textContent();
		Assert.assertEquals(msgSuccess, testData.get("SuccessMessage"));
	}

	public void clickOnLibraryStaff() throws Exception {
		clickElement(LibraryStaff);
	}

	public void clickOnAddUser() throws Exception {
		clickElement(AddUser);
	}

	public String enterEmailAddress() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyLibraryStaff");
		String user_email = testData.get("User_Email");

		Random random = new Random();
		int num = random.nextInt(50000);

		fillText(EmailAddress, num + user_email);

		String newEmailAddress = num + user_email;
		return newEmailAddress;

	}

	public void enterFirstName() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyLibraryStaff");
		String user_firstname = testData.get("User_FirstName");

		fillText(FirstName, user_firstname);

	}

	public void enterLastName() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyLibraryStaff");
		String user_lastname = testData.get("User_LastName");

		fillText(LastName, user_lastname);

	}

	public void selectLibraryManager() throws Exception {
		SelectCheckbox2(LibraryManager);
	}

	public void selectShelfManager() throws Exception {
		SelectCheckbox2(ShelfManager);
	}

	public void userStatus() throws Exception {
		SelectCheckbox2(UserStatus);
	}

	public void clickOnAddUserButton() throws Exception {
		clickElement(AddUserButton);
	}

	public void clickOnPayPerUse() throws Exception {
		clickElement(PayPerUseTab);
	}

	public void enterEbookMonthlyBudget() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPayPerUse");

		clearAndfillText(MonthlyBudget, testData.get("EBook_MonthlyBudget"));

	}

	public void enterMaxTitlePrice() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPayPerUse");

		clearAndfillText(MaxTitlePrice, testData.get("EBook_MaxTitlePrice"));

	}

	public void enterMaxPatronLimit() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPayPerUse");

		clearAndfillText(MaxPatronLimit, testData.get("EBook_MaxPatronLimit"));

	}

	public void selectBuyer() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPayPerUse");

		page.locator(BuyerDropdown).click();

		selectDropdownSpecificSearchEquals(testData.get("EBook_Buyer"), BuyerList);

	}

	public void selectEmailNotification() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPayPerUse");

		page.locator(EmailNotificationDropdown).click();

		selectDropdownByScrollingCustom(testData.get("EBook_EmailNotification"), EmailList);

	}

	public void enterPOReference() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPayPerUse");

		clearAndfillText(POReference, testData.get("EBook_POReference"));

	}

	public void enterAudioMonthlyBudget() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPayPerUse");

		clearAndfillText(AudioMonthlyBudget, testData.get("Audio_MonthlyBudget"));

	}

	public void enterAudioMaxTitlePrice() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPayPerUse");

		clearAndfillText(AudioMaxTitlePrice, testData.get("Audio_MaxTitlePrice"));

	}

	public void enterAudioMaxPatronLimit() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPayPerUse");

		clearAndfillText(AudioMaxPatronLimit, testData.get("Audio_MaxPatronLimit"));

	}

	public void selectAudioBuyer() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPayPerUse");

		page.locator(AudioBuyerDropdown).click();

		selectDropdownByScrollingCustom(testData.get("Audio_MaxPatronLimit"), BuyerList);

	}

	public void selectAudioEmailNotification() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPayPerUse");

		page.locator(AudioEmailNotificationDropdown).click();

		selectDropdownByScrollingCustom(testData.get("Audio_EmailNotification"), EmailList);

	}

	public void enterAudioPOReference() throws Exception {
		Map<String, String> testData = readJsonElement("SettingsData.json", "verifyPayPerUse");

		clearAndfillText(AudioPOReference, testData.get("Audio_POReference"));
	}
}
