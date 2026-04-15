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

WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

WebUI.maximizeWindow()

WebUI.click(findTestObject('RP_004_EndToEnd/a_btn-make-appointment'))

WebUI.setText(findTestObject('RP_004_EndToEnd/input_Username'), 'John Doe')

WebUI.setEncryptedText(findTestObject('RP_004_EndToEnd/input_Password'), 'g3/DOGG74jC3Flrr3yH+3D/yKbOqqUNM')

WebUI.click(findTestObject('RP_004_EndToEnd/button_btn-login'))

WebUI.selectOptionByValue(findTestObject('RP_004_EndToEnd/select_Facility'), 'Hongkong CURA Healthcare Center', false)

WebUI.click(findTestObject('RP_004_EndToEnd/input_Apply for hospital readmission'))

WebUI.click(findTestObject('RP_004_EndToEnd/input_radio_program_medicaid'))

WebUI.click(findTestObject('RP_004_EndToEnd/input_dd_mm_yyyy'))

WebUI.click(findTestObject('RP_004_EndToEnd/td_29'))

WebUI.setText(findTestObject('RP_004_EndToEnd/textarea_Comment'), 'XLSMART_Assessment_002_EndToEnd')

WebUI.click(findTestObject('RP_004_EndToEnd/button_btn-book-appointment'))

WebUI.click(findTestObject('RP_004_EndToEnd/h2_Appointment Confirmation'))

WebUI.click(findTestObject('RP_004_EndToEnd/a_Go to Homepage'))

WebUI.click(findTestObject('RP_004_EndToEnd/a_menu-toggle'))

WebUI.click(findTestObject('RP_004_EndToEnd/a_History'))

WebUI.click(findTestObject('RP_004_EndToEnd/h2_History'))

WebUI.click(findTestObject('RP_004_EndToEnd/a_menu-toggle'))

WebUI.click(findTestObject('RP_004_EndToEnd/a_Profile'))

WebUI.click(findTestObject('RP_004_EndToEnd/h2_Profile'))

WebUI.click(findTestObject('RP_004_EndToEnd/a_Logout'))

WebUI.closeBrowser()

