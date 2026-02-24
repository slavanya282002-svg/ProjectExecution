import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Browser open/maximize/navigate handled by Test Listener (BaseExecutionListener)

// 1) Call Test Case: InventoryPageVerification_AddToCart
WebUI.callTestCase(findTestCase('Test Cases/SauceDemo/InventoryPageVerification_AddToCart'), [:], FailureHandling.STOP_ON_FAILURE)

// 2) Click shopping cart icon
WebUI.click(findTestObject('Object Repository/SauceDemo/Common/ico_ShoppingCart'))

// 3) Verify navigation to Cart page
WebUI.waitForElementVisible(findTestObject('Object Repository/SauceDemo/Cart/lbl_YourCartTitle'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/SauceDemo/Cart/lbl_YourCartTitle'), 'Your Cart')

// 4) Validate cart page
WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo/Cart/lbl_ProductName_SauceLabsOnesie'), 10)
WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo/Cart/btn_ContinueShopping'), 10)
WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo/Cart/btn_Checkout'), 10)

// 5) Remove product
WebUI.click(findTestObject('Object Repository/SauceDemo/Cart/btn_Remove_SauceLabsOnesie'))
WebUI.verifyElementNotPresent(findTestObject('Object Repository/SauceDemo/Cart/lbl_ProductName_SauceLabsOnesie'), 10)

