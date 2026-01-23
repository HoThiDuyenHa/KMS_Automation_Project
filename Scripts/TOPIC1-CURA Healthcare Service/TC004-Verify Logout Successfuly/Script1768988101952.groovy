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

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import core.BaseTest
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import components.SideMenu

BaseTest baseTest = new BaseTest()
baseTest.setup()
SideMenu sideMenu = new SideMenu()

try {

	// LOGIN 
	WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

	WebUI.click(
		findTestObject('TOPIC1-CURA Healthcare Service/Login/btn_MakeAppointment')
	)

	WebUI.setText(
		findTestObject('TOPIC1-CURA Healthcare Service/Login/txt_Username'),
		'John Doe'
	)

	WebUI.setText(
		findTestObject('TOPIC1-CURA Healthcare Service/Login/txt_Password'),
		'ThisIsNotAPassword'
	)

	WebUI.click(
		findTestObject('TOPIC1-CURA Healthcare Service/Login/btn_Login')
	)

	// Verify user logged in
	WebUI.verifyElementVisible(
		findTestObject('TOPIC1-CURA Healthcare Service/Login/lbl_MakeAppointment')
	)

	WebUI.verifyElementVisible(
		findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Logout/btn_logout')
	)
	//MAKE APPOINTMENT
	// Facility
	String facilityInput = 'Tokyo CURA Healthcare Center'
	WebUI.selectOptionByLabel(
		findTestObject('TOPIC1-CURA Healthcare Service/MakeAppointment/ddl_Facility'),
		facilityInput,
		false
	)

	// Apply for hospital readmission
	String readmissionInput = 'Yes'
	WebUI.check(
		findTestObject('TOPIC1-CURA Healthcare Service/MakeAppointment/chk_Applyhospital')
	)

	// Healthcare Program
	String programInput = 'Medicare'
	WebUI.click(
		findTestObject('TOPIC1-CURA Healthcare Service/MakeAppointment/rdo_Medicare')
	)

	// Visit Date = Today + 30 days
	LocalDate targetDate = LocalDate.now().plusDays(30)
	String visitDateInput = targetDate.format(DateTimeFormatter.ofPattern('dd/MM/yyyy'))

	WebUI.setText(
		findTestObject('TOPIC1-CURA Healthcare Service/MakeAppointment/txt_VisitDate'),
		visitDateInput
	)

	// Comment
	String commentInput = 'Appointment booking with dynamic date +30 days'
	WebUI.setText(
		findTestObject('TOPIC1-CURA Healthcare Service/MakeAppointment/txt_Comment'),
		commentInput
	)

	// Book Appointment
	WebUI.click(
		findTestObject('TOPIC1-CURA Healthcare Service/MakeAppointment/btn_BookAppointment')
	)

	//  VERIFY SUMMARY PAGE
	WebUI.verifyElementVisible(
		findTestObject('TOPIC1-CURA Healthcare Service/SummaryPageInformation/lbl_AppointmentConfirmation')
	)

	// Verify Facility
	WebUI.verifyEqual(
		WebUI.getText(
			findTestObject('TOPIC1-CURA Healthcare Service/SummaryPageInformation/p_facility')
		),
		facilityInput
	)

	// Verify Hospital Readmission
	WebUI.verifyEqual(
		WebUI.getText(
			findTestObject('TOPIC1-CURA Healthcare Service/SummaryPageInformation/p_hospitalReadmission')
		),
		readmissionInput
	)

	// Verify Healthcare Program
	WebUI.verifyEqual(
		WebUI.getText(
			findTestObject('TOPIC1-CURA Healthcare Service/SummaryPageInformation/p_program')
		),
		programInput
	)

	// Verify Visit Date (Dynamic)
	WebUI.verifyEqual(
		WebUI.getText(
			findTestObject('TOPIC1-CURA Healthcare Service/SummaryPageInformation/p_visitDate')
		),
		visitDateInput
	)

	// Verify Comment
	WebUI.verifyEqual(
		WebUI.getText(
			findTestObject('TOPIC1-CURA Healthcare Service/SummaryPageInformation/p_comment')
		),
		commentInput
	)

	//  LOGOUT 

// 1. Click mở Side Menu (Nút toggle 3 gạch)
sideMenu.toggle()

// 2. SỬ DỤNG SMARTWAIT: Chờ cho nút Logout hết animation trượt và đứng yên
// Đề tài yêu cầu: Chờ element clickable nhưng bắt animation thời gian biến thiên 
CustomKeywords.'core.SmartWait.waitClickableWithAnimation'(
    findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Logout/btn_logout'), 
    10
)

// Click logout bằng component
sideMenu.logout()

// --- VERIFY LOGOUT RESULT ---
WebUI.verifyElementVisible(findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Logout/lbl_CURAHealthcareService'))

} catch (Exception e) {
	WebUI.takeScreenshot()
	throw e
} finally {
	baseTest.teardown()
}
