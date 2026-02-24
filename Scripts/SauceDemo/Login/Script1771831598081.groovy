import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling

// Browser open/maximize/navigate handled by Test Listener (BaseExecutionListener)

// =========================
// 2) Verify invalid login
// =========================
WebUI.setText(findTestObject('Object Repository/SauceDemo/Login/txt_Username'), 'standard_test')
WebUI.setText(findTestObject('Object Repository/SauceDemo/Login/txt_Password'), 'secret_test')
WebUI.click(findTestObject('Object Repository/SauceDemo/Login/btn_Login'))

WebUI.waitForElementVisible(findTestObject('Object Repository/SauceDemo/Login/lbl_LoginError'), 10)
WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo/Login/lbl_LoginError'), 5)

// =========================
// 1) Verify valid login
// =========================
WebUI.waitForElementVisible(findTestObject('Object Repository/SauceDemo/Login/txt_Username'), 10)
WebUI.setText(findTestObject('Object Repository/SauceDemo/Login/txt_Username'), 'standard_user')
WebUI.setText(findTestObject('Object Repository/SauceDemo/Login/txt_Password'), 'secret_sauce')
WebUI.click(findTestObject('Object Repository/SauceDemo/Login/btn_Login'))

WebUI.waitForElementVisible(findTestObject('Object Repository/SauceDemo/Inventory/lbl_ProductsTitle'), 20)
WebUI.verifyElementText(findTestObject('Object Repository/SauceDemo/Inventory/lbl_ProductsTitle'), 'Products')

// =========================



