package TestCases;

import java.util.ArrayList;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Page;

import BaseClass.PlaywrightFactory;

public class Report_Test extends PlaywrightFactory {

	@Test
	public void validateReport() throws Exception {
		report.clickOnReports();
		report.verifyOnReportTab();
	}

	@Test
	public void marcRecords() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Report.json", "VerifyMARC");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		clickElement(report.Reports);
		clickElement(report.mnuMarcRecords);
		clickElement(report.tabMarcCatalog);

		clickElement(report.rdobtneBooks);
		clickElement(report.rdobtnLast7Days);
		clickElement(report.rdobtnLast30Days);
		clickElement(report.rdobtnThisMnth);

		clickElement(report.chkbxMyColl);
		clickElement(report.rdobtnXML);

		clickElement(report.rdobtnAudioBooks);
		clickElement(report.chkbxPreSale);
		clickElement(report.rdobtnCurrentCol);
		clickElement(report.rdobtnMARC);
		clickElement(report.btnGenerateMARC);
		clickElement(report.lblStatus);

		actualData.add(page.locator(report.stsPending).textContent());
		expectedData.add(testData.get("Status_Pending"));
		Assert.assertEquals(expectedData, actualData);
	}

	@Test
	public void marcRecordsSingle() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Report.json", "VerifyMARCSingle");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		clickElement(report.Reports);
		clickElement(report.mnuMarcRecords);
		clickElement(report.tabMarcSingle);

		fillText(report.txtfldISBN, testData.get("ISBN"));
		waitForElement(3);
		clickElement(report.btnGenerateMARCSingle);
	}

	@Test
	public void Reports() throws InterruptedException {

		Page popup = page.waitForPopup(() -> {
			clickElement(report.Reports);
			clickElement(report.tabReports);
		});

		Thread.sleep(9000);
		Assert.assertEquals(page.title(), "CloudLibrary");
		page.close();
	}

	@Test
	public void VerifyDashboard() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("Report.json", "VerifyDashboard");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		clickElement(report.Reports);
		clickElement(report.tabDashboard);

		actualData.add(page.locator(report.lblYourPatronHolds).textContent());
		expectedData.add(testData.get("Label_PatronHolds"));
		Assert.assertEquals(expectedData, actualData);

		actualData.add(page.locator(report.lblTotalCheckouts).textContent());
		expectedData.add(testData.get("Label_TotalCheckouts"));
		Assert.assertEquals(expectedData, actualData);

		actualData.add(page.locator(report.lblTotalCopiesColl).textContent());
		expectedData.add(testData.get("Label_TotalCopies"));
		Assert.assertEquals(expectedData, actualData);

	}

	public void calendar() {

		/*
		 * clickElement(report.rdobtnDateRange); clickElement(report.txtfldStartDate);
		 * fillText(report.txtfldStartDate, "12/11/1991");
		 * clickElement(report.txtfldEndDate); fillText(report.txtfldEndDate,
		 * "13/11/1991");
		 */

		// Locator dateInput = page.locator("//input[@placeholder='Start
		// date']/following::table[@class='ant-picker-content'][1]");
		// input[@placeholder='Start
		// date']/following::button[@class='ant-picker-year-btn'][1]
		// dateInput.click();

		page.locator("text=15").click();

		// input[@placeholder='Start date']/following::div[text()='15'][1]
	}

}
