package TestPages;

import java.util.Map;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import org.testng.Assert;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import BaseClass.BaseTest;

public class ReportsPage extends BaseTest {

	private Page page;

	public String Reports = "//span[contains(text(),'Reports')]";
	public String tabReports = "//div[text()='Reports']";
	public String tabDashboard = "//div[text()='Dashboard']";
	public String ReportsTab = "//div[@role='tab' and contains(text(),'Reports')]";
	public String Welcome = "//div[@id='logindisplay']";

	/************* Dashboard **************/
	public String lblYourPatronHolds = "//p[text()='Your Patron Holds']";
	public String lblTotalCheckouts = "//h1[text()='Current Activity']/following::p[text()='Total Checkouts'][1]";
	public String lblTotalCopiesColl = "//p[text()='Total Copies in Collections']";

	/************* MARC Records ***********/
	public String mnuMarcRecords = "//div[text()='MARC Records']";
	public String tabMarcCatalog = "//div[text()='Generate MARC Records For Your Catalog']";
	public String tabMarcSingle = "//div[text()='Generate MARC Records For a Title']";

	public String stsComplete = "//span[text()='Complete']";
	public String stsPending = "//span[text()='Pending']";
	public String lblStatus = "//span[text()='Status']";

	public String txtfldISBN = "//input[@name='isbn-list']";

	public String rdobtneBooks = "//span[text()=' eBooks ']";
	public String rdobtnAudioBooks = "//span[text()=' audioBooks ']";
	public String chkbxPreSale = "//span[text()='Generate MARC for presale titles only']";
	public String rdobtnLast7Days = "//span[text()=' Last 7 Days ']";
	public String rdobtnLast30Days = "//span[text()=' Last 30 Days ']";
	public String rdobtnThisMnth = "//span[text()=' This Month']";
	public String rdobtnDateRange = "//span[text()='Date Range']";
	public String txtfldStartDate = "//input[@placeholder='Start date']";
	public String txtfldEndDate = "//input[@placeholder='End date']";
	public String chkbxMyColl = "//span[text()='Do not include titles already in my Collection']";
	public String rdobtnCurrentCol = "//span[text()='Full Set of Current Collection']";
	public String rdobtnMARC = "//span[text()=' MARC ']";
	public String rdobtnMARCSingle = "//div[text()='Generate MARC Records For a Title']/following::span[text()=' MARC '][2]";

	public String rdobtnXML = "//span[text()=' XML ']";
	public String btnGenerateMARC = "//div[text()='Generate MARC Records For Your Catalog']/following::button[text()='Generate MARC'][1]";
	public String btnGenerateMARCSingle = "//div[text()='Generate MARC Records For a Title']/following::button[text()='Generate MARC'][2]";

	public ReportsPage(Page page) {
		this.page = page;
	}

	public void clickOnReports() throws Exception {
		waitForVisibilityOf(Reports);
		clickElement(Reports);

	}

	public void verifyOnReportTab() throws Exception {
		page.click(ReportsTab);
		System.out.println(page.url());

		Map<String, String> testData = readJsonElement("SettingsData.json", "settingdetails");
		String text = testData.get("ReportText");

		Locator element1 = page.locator(Welcome);
		String expectedMessage = element1.textContent();

		assertThat(page.locator(expectedMessage));

		boolean val = verifyAssertMessage(expectedMessage, text);
		Assert.assertTrue(val);
	}
}
