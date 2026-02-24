import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject

import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

import internal.GlobalVariable as GlobalVariable

import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.annotation.BeforeTestSuite
import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.annotation.AfterTestSuite
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.context.TestSuiteContext

class BaseExecutionListener {
	/**
	 * Executes before every test case starts.
	 * @param testCaseContext related information of the executed test case.
	 */
	@BeforeTestSuite
    def beforeTestSuite(TestSuiteContext testSuiteContext) {
        WebUI.openBrowser('')
        WebUI.maximizeWindow()
        WebUI.navigateToUrl('https://www.saucedemo.com')
    }

    @AfterTestCase
    def afterTestCase(TestCaseContext testCaseContext) {
        // Screenshot after each test case, but DO NOT close browser here
        WebUI.takeScreenshot()
    }

    @AfterTestSuite
    def afterTestSuite(TestSuiteContext testSuiteContext) {
		// 6) Logout after successful validation
		// =========================
		WebUI.click(findTestObject('Object Repository/SauceDemo/Common/btn_BurgerMenu'))
		WebUI.waitForElementVisible(findTestObject('Object Repository/SauceDemo/Common/a_logout_sidebar_link'), 10)
		WebUI.click(findTestObject('Object Repository/SauceDemo/Common/a_logout_sidebar_link'))
		
		// Verify returned to Login page
		WebUI.waitForElementVisible(findTestObject('Object Repository/SauceDemo/Login/btn_Login'), 10)
		WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo/Login/btn_Login'), 5)
		
        // Close browser once after the whole suite
        WebUI.closeBrowser()
    }
	
}