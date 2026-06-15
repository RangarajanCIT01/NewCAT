package BaseClass;

import java.lang.reflect.Method;
import java.util.Properties;

import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.microsoft.playwright.Page;
import Helper.ExtentManager;
import TestCases.Cart_Test;
import TestCases.Shelves_Test;
import TestPages.CartPage;
import TestPages.CuratedListsPage;
import TestPages.LoginPage;
import TestPages.MessagesPage;
import TestPages.MyCollectionPage;
import TestPages.NotForSalePage;
import TestPages.PatronsPage;
import TestPages.PurchasePage;
import TestPages.ReportsPage;
import TestPages.ReportsPage_QA;
import TestPages.SavedSearchPage;
import TestPages.SearchPage;
import TestPages.SettingsPage;
import TestPages.ShelfPage;
import TestPages.SpotlightPage;
import TestPages.Spotlight_CheckboxPage;

import org.testng.annotations.*;

public class ReportsPlaywrightFactory extends BaseTest {

	BaseTest pf;
	public Page page;
	public Properties prop;
	public BaseTest baseTest;

	public ReportsPage report;
	public ExtentSparkReporter extentSparkReporter;
	public static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
	public static ExtentReports extentReports;

	public ReportsPage_QA reportsPageQA;

	@BeforeSuite
	public void setupReport() {
		extentReports = ExtentManager.getInstance();
	}

	@BeforeClass
	public void setup() throws Exception {
		pf = new BaseTest();
		prop = pf.init_prop();
		page = pf.initBrowserReportsQA(prop);

		baseTest = new BaseTest();

		report = new ReportsPage(page);

		loginpage = new LoginPage(page);
		reportsPageQA = new ReportsPage_QA(page);

	}

	@AfterClass
	public void closeBrowser() throws Exception {
		pf.browser.close();
	}

	@BeforeMethod
	public void setReport(Method method) {

		ExtentTest test = extentReports.createTest(this.getClass().getSimpleName() + " - " + method.getName());

		extentTest.set(test);
	}

	@AfterMethod
	public void addResult(ITestResult result) {

		String methodName;
		String logText;
		Markup markup;

		try {
			switch (result.getStatus()) {
			case ITestResult.SUCCESS:
				methodName = result.getMethod().getMethodName();
				logText = "Test Case :  " + methodName + " is Passed";
				markup = MarkupHelper.createLabel(logText, ExtentColor.GREEN);
				extentTest.get().log(Status.PASS, markup);
				break;

			case ITestResult.FAILURE:
				methodName = result.getMethod().getMethodName();
				logText = "Test Case :  " + methodName + " is Failed";
				markup = MarkupHelper.createLabel(logText, ExtentColor.RED);
				extentTest.get().log(Status.FAIL, markup);
				break;

			case ITestResult.SKIP:
				methodName = result.getMethod().getMethodName();
				logText = "Test Case :  " + methodName + " is Skipped";
				markup = MarkupHelper.createLabel(logText, ExtentColor.ORANGE);
				extentTest.get().log(Status.SKIP, markup);
				break;

			default:
				break;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@AfterSuite
	public void afterSuiteMethod() {
		extentReports.flush();
	}
}
