import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable

// Browser open/maximize/navigate handled by Test Listener (BaseExecutionListener)
// 1) Call Test Case: Login (valid login only)
WebUI.callTestCase(findTestCase('SauceDemo/Login'), [:], FailureHandling.STOP_ON_FAILURE)

// 2) Verify Inventory page elements
WebUI.verifyElementText(findTestObject('Object Repository/SauceDemo/Inventory/lbl_SwagLabsHeader'), 'Swag Labs')

WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo/Inventory/ddl_SortFilter'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo/Common/ico_ShoppingCart'), 10)

WebUI.verifyElementText(findTestObject('Object Repository/SauceDemo/Inventory/lbl_ProductsTitle'), 'Products')

// 3) Verify product list
WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo/Inventory/lst_ProductImages'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo/Inventory/lst_ProductTitles'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo/Inventory/lst_ProductPrices'), 10)

// 4) Perform sorting validations (with waits)
// Note: SauceDemo uses value attributes: 'hilo', 'lohi', 'az', 'za'
WebUI.selectOptionByValue(findTestObject('Object Repository/SauceDemo/Inventory/ddl_SortFilter'), 'hilo', false)

WebUI.waitForPageLoad(10)

WebUI.delay(1)

WebUI.selectOptionByValue(findTestObject('Object Repository/SauceDemo/Inventory/ddl_SortFilter'), 'lohi', false)

WebUI.waitForPageLoad(10)

WebUI.delay(1)

WebUI.selectOptionByValue(findTestObject('Object Repository/SauceDemo/Inventory/ddl_SortFilter'), 'az', false)

WebUI.waitForPageLoad(10)

WebUI.delay(1)

WebUI.selectOptionByValue(findTestObject('Object Repository/SauceDemo/Inventory/ddl_SortFilter'), 'za', false)

WebUI.waitForPageLoad(10)

WebUI.delay(1)

// 5) (Step 21) Verify Sauce Labs Onesie item is present
WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo/Inventory/lbl_ProductName_SauceLabsOnesie'), 10)

// 6) Click Add to cart for Sauce Labs Onesie
WebUI.click(findTestObject('Object Repository/SauceDemo/Inventory/btn_AddToCart_SauceLabsOnesie'))

// 7) Remaining validations
WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo/Inventory/btn_Remove_SauceLabsOnesie'), 10)

WebUI.verifyElementText(findTestObject('Object Repository/SauceDemo/Common/lbl_CartBadge'), '1')

