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

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_0be557/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_0be557/a_Rider Tools'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_59a8a1/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_59a8a1/a_Ride With Us'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_b10e0d/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_b10e0d/a_Get to Know Us'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_03f724/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_03f724/a_Current Projects'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_436ee5/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_436ee5/a_Help and Contacts'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_6d1142/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_6d1142/i_Rider Tools_fa fa-caret-down'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_6d1142/a_Find Stops Nearby'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_59a8a1/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_59a8a1/i_Rider Tools_fa fa-caret-down'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_59a8a1/a_Trip Planner'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_59a8a1/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_59a8a1/i_Rider Tools_fa fa-caret-down'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_59a8a1/a_System Overview'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_b26aaa/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_b26aaa/i_Rider Tools_fa fa-caret-down'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_b26aaa/a_Service Alerts'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_af9b00/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_af9b00/i_Ride With Us_fa fa-caret-down'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_af9b00/a_How to Pay'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_9043e4/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_9043e4/div_Ride With Us'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_9043e4/a_Know Before You Go'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_4bd587/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_4bd587/i_Ride With Us_fa fa-caret-down'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_4bd587/a_Popular Destinations'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_992bef/svg__ham-icon'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_992bef/i_Ride With Us_fa fa-caret-down'))

WebUI.click(findTestObject('Object Repository/Page_New Orleans Regional Transit Authority_992bef/a_Changes That May Affect Your Ride'))

WebUI.closeBrowser()

