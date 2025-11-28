import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://rtaforward.msfglobal.net/')

WebUI.scrollToPosition(0, 0)

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_0be557/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_0be557/i_Rider Tools_fa fa-caret-down'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_0be557/a_Find Stops Nearby'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_59a8a1/a_Routes   Schedules'))

WebUI.scrollToPosition(0, 0)

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_0be557/a_3 Tulane - Elmwood Jefferson Hwy at Spur _4d4d65'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_0be557/li_3 Tulane - Elmwood'))

WebUI.waitForElementVisible(findTestObject('Page_New Orleans Regional Transit Authority_59a8a1/svg__star', [('variable') : 'Tulane']), 
    20)

WebUI.closeBrowser()

