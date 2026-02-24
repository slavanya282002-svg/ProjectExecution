import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Assumes browser is opened and navigated to https://www.saucedemo.com by Test Listener

WebUI.waitForElementVisible(findTestObject('Object Repository/SauceDemo/Login/txt_Username'), 10)
WebUI.setText(findTestObject('Object Repository/SauceDemo/Login/txt_Username'), 'standard_user')
WebUI.setText(findTestObject('Object Repository/SauceDemo/Login/txt_Password'), 'secret_sauce')
WebUI.click(findTestObject('Object Repository/SauceDemo/Login/btn_Login'))

// Verify Inventory page
WebUI.waitForElementVisible(findTestObject('Object Repository/SauceDemo/Inventory/lbl_ProductsTitle'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/SauceDemo/Inventory/lbl_ProductsTitle'), 'Products')
