package TestCases;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import org.testng.annotations.BeforeClass;
import org.testng.Assert;
import java.util.ArrayList;
import java.util.Map;

import BaseClass.PlaywrightFactory;
import TestPages.CartPage;
import TestPages.SearchPage;

public class Cart_Test extends PlaywrightFactory {

	@BeforeClass
	public void setupBefore() throws Exception {

		searchpage.clickOnSearch();
		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "Editor");

		searchpage.clickSearchButton();
		searchpage.editorDropdown(testData.get("Book_PageSize"));
		searchpage.clseLftPnlIfExists();
	}

	@Test(priority = 1)
	public void verifyCreateNewCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "verifyCreateNewCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		extentTest.get().log(Status.INFO, "Navigate to Carts Page");
		cartpage.navigateToCartPage();
		cartpage.clickNewCart();

		extentTest.get().log(Status.INFO, "Enter the Cart name and description on Create New Cart popup");
		cartpage.enterCartName(testData.get("CartName"));
		cartpage.enterDescription(testData.get("CartDesciption"));
		cartpage.createCart();

		actualData.add(page.locator(cartpage.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAdded"));
		extentTest.get().log(Status.INFO, "Verified with the success message of creating a new cart");

		Assert.assertEquals(expectedData, actualData);

	}

	@Test(priority = 2)
	public void AddToCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "AddToCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		extentTest.get().log(Status.INFO, "Navigate to Search Results Page");
		searchpage.clickOnSearch();

		extentTest.get().log(Status.INFO, "Enter the book detail and perform search");
		searchpage.enterBookTitle(testData.get("Book_Title"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.selectAll();
		extentTest.get().log(Status.INFO, "Select All the titles in the page and added those to the Cart");
		searchpage.clickElement(cartpage.addToCartdrpdwn);
		cartpage.addToCart();
		searchpage.verifyAddToCartSuccessfully();

		actualData.add(page.locator(searchpage.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAddtoMessage"));
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Verified with the success message of adding the titles to a new cart");

	}

	@Test(priority = 3)
	public void verifyAddToCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "verifyAddToCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		extentTest.get().log(Status.INFO, "Navigate to Carts Page");
		searchpage.clseLftPnlIfExists();
		cartpage.navigateToCartPage();

		extentTest.get().log(Status.INFO, "Select the respective Cart");
		cartpage.sltNewCart();

		cartpage.loadCartResult();
		baseTest.waitForElement(4);

		actualData.add(page.locator(cartpage.cartTitleCount).textContent());
		expectedData.add(testData.get("CartBookTitleCount"));
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Verified wit the Titles Count on Cart");
	}

	@Test(priority = 4)
	public void verifyDeleteNewCart() throws Exception {
		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "verifyDeleteNewCart");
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

	@Test(priority = 5)
	public void verifyMoveBetweenCarts() throws Exception {

		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "verifyMoveBetweenCarts");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		extentTest.get().log(Status.INFO, "Navigate to Carts page and Create a new Cart");
		cartpage.navigateToCartPage();
		cartpage.clickNewCart();
		cartpage.enterCartName(testData.get("CartName"));
		cartpage.enterDescription(testData.get("CartDesciption"));
		cartpage.createCart();

		extentTest.get().log(Status.INFO, "Verified with the success message of creating a new pop up");
		actualData.add(page.locator(cartpage.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAdded"));

		extentTest.get().log(Status.INFO, "Navigate to Carts page and Create an another new Cart");
		cartpage.clickNewCart();
		cartpage.enterCartName(testData.get("CartName2"));
		cartpage.enterDescription(testData.get("CartDesciption2"));
		cartpage.createCart();

		extentTest.get().log(Status.INFO, "Verified with the success message of creating a new pop up");
		actualData.add(page.locator(cartpage.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAdded"));
		baseTest.waitForElement(1);
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Navigated to Search page and perform search");
		searchpage.clickOnSearch();
		searchpage.enterBookTitle(testData.get("Book_Title"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.selectAll();

		extentTest.get().log(Status.INFO, "Select All the titles and add to the Cart");
		searchpage.clickElement(cartpage.addToCartdrpdwn);
		cartpage.addToCart();
		searchpage.verifyAddToCartSuccessfully();

		searchpage.clseLftPnlIfExists();
		cartpage.navigateToCartPage();
		cartpage.sltNewCart();

		cartpage.loadCartResult();
		baseTest.waitForElement(6);
		actualData.add(page.locator(cartpage.cartTitleCount).textContent());
		expectedData.add(testData.get("CartBookTitleCount"));

		Assert.assertEquals(expectedData, actualData);
		extentTest.get().log(Status.INFO, "Verified with the title count on Cart");

		cartpage.selectBookCheckbox();
		searchpage.clickElement(cartpage.lnkMveBtwCarts);
		cartpage.mveToNewCart();
		cartpage.clickOnContinue();
		cartpage.removeSelectedlnkNotPresent();

		actualData.add(page.locator(cartpage.MveSuccessMsg).textContent());
		expectedData.add(testData.get("TitlesMovedMsg"));
		Assert.assertEquals(expectedData, actualData);
		extentTest.get().log(Status.INFO, "Moved the titles from one cart to another cart");

		searchpage.clickElement(cartpage.bcklnkMyCarts);
		cartpage.dltNewCart();
		searchpage.clickElement(cartpage.btnDeleteCartPopup);

		actualData.add(page.locator(cartpage.dltCnfrm).textContent());
		expectedData.add(testData.get("CartDeleteSuccessMessage"));
		Assert.assertEquals(expectedData, actualData);
		extentTest.get().log(Status.INFO, "Delete the first Cart and verified the success message");

		cartpage.sltNewCart2();
		cartpage.loadCartResult();
		baseTest.waitForElement(6);
		actualData.add(page.locator(cartpage.cartTitleCount).textContent());
		expectedData.add(testData.get("CartBookTitleCount"));

		Assert.assertEquals(expectedData, actualData);

		searchpage.clickElement(cartpage.bcklnkMyCarts);
		cartpage.dltNewCart2();
		searchpage.clickElement(cartpage.btnDeleteCartPopup);

		actualData.add(page.locator(cartpage.dltCnfrm).textContent());
		expectedData.add(testData.get("CartDeleteSuccessMessage"));

		Assert.assertEquals(expectedData, actualData);
		extentTest.get().log(Status.INFO, "Delete the second Cart and verified the success message");

		spotlightchkbx.clickIfExistsLibMgt();

	}

	@Test(priority = 6)
	public void verifyRemoveSelected() throws Exception {

		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "verifyRemoveSelected");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		cartpage.navigateToCartPage();
		cartpage.clickNewCart();
		cartpage.enterCartName(testData.get("CartName"));
		cartpage.enterDescription(testData.get("CartDesciption"));
		cartpage.createCart();
		extentTest.get().log(Status.INFO, "Navigate to Carts page and create a new cart");

		actualData.add(page.locator(cartpage.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAdded"));

		searchpage.clickOnSearch();
		searchpage.enterBookTitle(testData.get("Book_Title"));
		searchpage.clickElement(searchpage.SearchButton);
		searchpage.selectAll();
		searchpage.clickElement(cartpage.addToCartdrpdwn);
		cartpage.addToCart();
		searchpage.verifyAddToCartSuccessfully();

		searchpage.clseLftPnlIfExists();
		cartpage.navigateToCartPage();
		cartpage.sltNewCart();

		cartpage.loadCartResult();
		baseTest.waitForElement(6);
		actualData.add(page.locator(cartpage.cartTitleCount).textContent());
		expectedData.add(testData.get("CartBookTitleCount"));
		Assert.assertEquals(expectedData, actualData);
		extentTest.get().log(Status.INFO, "Navigate to Carts page and Verified the title count");

		cartpage.selectBookCheckbox();
		cartpage.clickElement(cartpage.btnRemoveSelected);
		searchpage.waitForElement(3);
		cartpage.clickElement(cartpage.btnYes);
		extentTest.get().log(Status.INFO, "Select the titles and remove the same from the Cart");

		actualData.add(page.locator(cartpage.msgRemoved).textContent());
		expectedData.add(testData.get("MsgRemoved"));
		Assert.assertEquals(expectedData, actualData);

		searchpage.clickElement(cartpage.bcklnkMyCarts);
		cartpage.dltNewCart();
		searchpage.clickElement(cartpage.btnDeleteCartPopup);

		actualData.add(page.locator(cartpage.dltCnfrm).textContent());
		expectedData.add(testData.get("CartDeleteSuccessMessage"));
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Delete the same cart and verify the success message");

		spotlightchkbx.clickIfExistsLibMgt();
	}

	@Test(priority = 7)
	public void verifyPrivateCart() throws Exception {

		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "verifyPrivateCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		cartpage.navigateToCartPage();
		cartpage.clickNewCart();
		cartpage.enterCartName(testData.get("CartName"));
		cartpage.enterDescription(testData.get("CartDesciption"));
		cartpage.clickElement(cartpage.chkbxPrevent);
		cartpage.createCart();
		extentTest.get().log(Status.INFO, "Navigate to Carts page and Verified the title count");

		actualData.add(page.locator(cartpage.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAdded"));
		Assert.assertEquals(expectedData, actualData);

		cartpage.vrfyPrivateCart();

		cartpage.dltNewCart();
		searchpage.clickElement(cartpage.btnDeleteCartPopup);

		actualData.add(page.locator(cartpage.dltCnfrm).textContent());
		expectedData.add(testData.get("CartDeleteSuccessMessage"));
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Delete the same cart and verify the success message");

		spotlightchkbx.clickIfExistsLibMgt();

	}

	@Test(priority = 8)
	public void verifyCommunityCart() throws Exception {

		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "verifyCommunityCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		cartpage.navigateToCartPage();
		cartpage.clickNewCart();
		cartpage.enterCartName(testData.get("CartName"));
		cartpage.enterDescription(testData.get("CartDesciption"));
		cartpage.createCart();
		extentTest.get().log(Status.INFO, "Navigate to Carts page and Verified the title count");

		actualData.add(page.locator(cartpage.cartAddedSuccessfully).textContent());
		expectedData.add(testData.get("CartAdded"));
		Assert.assertEquals(expectedData, actualData);

		cartpage.vrfyCommunityCart();

		cartpage.dltNewCart();
		searchpage.clickElement(cartpage.btnDeleteCartPopup);

		actualData.add(page.locator(cartpage.dltCnfrm).textContent());
		expectedData.add(testData.get("CartDeleteSuccessMessage"));
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Delete the same cart and verify the success message");
		spotlightchkbx.clickIfExistsLibMgt();

	}

	@Test(priority = 9)
	public void verifyPurchaseCart() throws Exception {

		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "verifyPurchaseCart");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		cartpage.navigateToCartPage();
		verifyCreateNewCart();
		AddToCart();
		verifyAddToCart();
		searchpage.clickElement(cartpage.btnPurchaseCart);
		cartpage.enterPO(testData.get("PORef"));
		searchpage.clickElement(cartpage.btnCnfrmPurchase);

		actualData.add(page.locator(cartpage.lblPurSub).textContent());
		expectedData.add(testData.get("PurchaseCompleted"));
		Assert.assertEquals(expectedData, actualData);

		searchpage.clickElement(cartpage.btnContinue);
		extentTest.get().log(Status.INFO, "Click on the delete icon on Cart");

		searchpage.clickElement(cartpage.bcklnkMyCarts);

		cartpage.dltNewCart();
		searchpage.clickElement(cartpage.btnDeleteCartPopup);

		actualData.add(page.locator(cartpage.dltCnfrm).textContent());
		expectedData.add(testData.get("CartDeleteSuccessMessage"));
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Delete the Cart and verified the success message");

	}
	
	@Test(priority = 10)
	public void verifyPurchaseSelected() throws Exception {

		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "verifyPurchaseSelected");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		cartpage.navigateToCartPage();
		verifyCreateNewCart();
		AddToCart();
		verifyAddToCart();
		
		searchpage.clickElement(cartpage.chkbxTitle);
		searchpage.clickElement(cartpage.btnPurchaseSelected);

		cartpage.loadCartResult();
		baseTest.waitForElement(2);
		
		cartpage.enterPO(testData.get("PORef"));
		searchpage.clickElement(cartpage.btnCnfrmPurchase);

		actualData.add(page.locator(cartpage.lblPurSub).textContent());
		expectedData.add(testData.get("PurchaseCompleted"));
		Assert.assertEquals(expectedData, actualData);

		searchpage.clickElement(cartpage.btnContinue);
		extentTest.get().log(Status.INFO, "Click on the delete icon on Cart");

		searchpage.clickElement(cartpage.bcklnkMyCarts);

		cartpage.dltNewCart();
		searchpage.clickElement(cartpage.btnDeleteCartPopup);

		actualData.add(page.locator(cartpage.dltCnfrm).textContent());
		expectedData.add(testData.get("CartDeleteSuccessMessage"));
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Delete the Cart and verified the success message");

	}
	
	@Test(priority = 11)
	public void verifyPurchaseTitlesInListView() throws Exception {

		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "verifyPurchaseTitlesInListView");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		cartpage.navigateToCartPage();
		verifyCreateNewCart();
		AddToCart();
		verifyAddToCart();
		
		searchpage.clickElement(cartpage.btnListView);
		
		searchpage.clickElement(cartpage.chkbxTitle);
		searchpage.clickElement(cartpage.btnPurchaseSelected);

		cartpage.loadCartResult();
		baseTest.waitForElement(5);
		
		cartpage.enterPO(testData.get("PORef"));
		searchpage.clickElement(cartpage.btnCnfrmPurchase);

		actualData.add(page.locator(cartpage.lblPurSub).textContent());
		expectedData.add(testData.get("PurchaseCompleted"));
		Assert.assertEquals(expectedData, actualData);

		searchpage.clickElement(cartpage.btnContinue);

		cartpage.loadCartResult();
		baseTest.waitForElement(5);
		
		searchpage.clickElement(cartpage.btnPurchaseCart);
		cartpage.enterPO(testData.get("PORefPC"));
		searchpage.clickElement(cartpage.btnCnfrmPurchase);

		actualData.add(page.locator(cartpage.lblPurSub).textContent());
		expectedData.add(testData.get("PurchaseCompleted"));
		Assert.assertEquals(expectedData, actualData);

		searchpage.clickElement(cartpage.btnContinue);
		extentTest.get().log(Status.INFO, "Click on the delete icon on Cart");		
		
		searchpage.clickElement(cartpage.bcklnkMyCarts);

		cartpage.dltNewCart();
		searchpage.clickElement(cartpage.btnDeleteCartPopup);

		actualData.add(page.locator(cartpage.dltCnfrm).textContent());
		expectedData.add(testData.get("CartDeleteSuccessMessage"));
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Delete the Cart and verified the success message");

	}
	
	@Test(priority = 12)
	public void verifyUpdateQuantityPS() throws Exception {

		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "verifyUpdateQuantityPS");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		cartpage.navigateToCartPage();
		verifyCreateNewCart();
		AddToCart();
		verifyAddToCart();
		
		searchpage.clickElement(cartpage.btnListView);
		searchpage.clickElement(cartpage.chkbxTitle);
		
		for(int i=0; i<=9;i++) {
			searchpage.clickElement(cartpage.chkQntyUp);	
		}
		
		searchpage.clickElement(cartpage.btnPurchaseSelected);

		cartpage.loadCartResult();
		baseTest.waitForElement(5);
		
		cartpage.enterPO(testData.get("PORef"));
		searchpage.clickElement(cartpage.btnCnfrmPurchase);

		actualData.add(page.locator(cartpage.lblPurSub).textContent());
		expectedData.add(testData.get("PurchaseCompleted"));
		Assert.assertEquals(expectedData, actualData);

		searchpage.clickElement(cartpage.btnContinue);

		cartpage.loadCartResult();
		baseTest.waitForElement(5);
		
		extentTest.get().log(Status.INFO, "Click on the delete icon on Cart");		
		
		searchpage.clickElement(cartpage.bcklnkMyCarts);

		cartpage.dltNewCart();
		searchpage.clickElement(cartpage.btnDeleteCartPopup);

		actualData.add(page.locator(cartpage.dltCnfrm).textContent());
		expectedData.add(testData.get("CartDeleteSuccessMessage"));
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Delete the Cart and verified the success message");

	}
	
	@Test(priority = 13)
	public void verifyUpdateQuantityPC() throws Exception {

		Map<String, String> testData = baseTest.readJsonElement("CartData.json", "verifyUpdateQuantityPC");
		ArrayList<Object> actualData = new ArrayList<>();
		ArrayList<Object> expectedData = new ArrayList<>();

		cartpage.navigateToCartPage();
		verifyCreateNewCart();
		AddToCart();
		verifyAddToCart();
		
		searchpage.clickElement(cartpage.btnListView);
		baseTest.waitForElement(3);
		searchpage.clickElement(cartpage.chkbxGblCart);
		
		for(int i=0; i<=9;i++) {
			searchpage.clickElement(cartpage.chkQntyUp);	
		}
		
		baseTest.waitForElement(3);
		searchpage.clickElement(cartpage.chkbxGblCart);
		searchpage.clickElement(cartpage.btnUpdateQnty);
		cartpage.loadCartResult();
		baseTest.waitForElement(3);
		searchpage.clickElement(cartpage.btnPurchaseCart);
		cartpage.enterPO(testData.get("PORef"));
		searchpage.clickElement(cartpage.btnCnfrmPurchase);
		cartpage.loadCartResult();
		actualData.add(page.locator(cartpage.lblPurSub).textContent());
		expectedData.add(testData.get("PurchaseCompleted"));
		Assert.assertEquals(expectedData, actualData);

		searchpage.clickElement(cartpage.btnContinue);
		extentTest.get().log(Status.INFO, "Click on the delete icon on Cart");		
		
		searchpage.clickElement(cartpage.bcklnkMyCarts);

		cartpage.dltNewCart();
		searchpage.clickElement(cartpage.btnDeleteCartPopup);

		actualData.add(page.locator(cartpage.dltCnfrm).textContent());
		expectedData.add(testData.get("CartDeleteSuccessMessage"));
		Assert.assertEquals(expectedData, actualData);

		extentTest.get().log(Status.INFO, "Delete the Cart and verified the success message");

	}
	

}
