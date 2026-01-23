import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase

import com.kms.katalon.core.model.FailureHandling
import components.CalendarPicker
import core.BaseTest

BaseTest baseTest = new BaseTest()
baseTest.setup()

try {
// Login
WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')
	WebUI.verifyElementVisible(
		findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Login/lbl_Healthcare')
	)

	WebUI.click(
		findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Login/btn_MakeAppointment')
	)

	WebUI.waitForElementVisible(
		findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Login/lbl_Login'),
		10
	)

	WebUI.setText(
		findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Login/txt_Username'),
		'John Doe'
	)

	WebUI.setText(
		findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Login/txt_Password'),
		'ThisIsNotAPassword'
	)

	WebUI.click(
		findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Login/btn_Login')
	)

	WebUI.verifyElementVisible(
		findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Login/lbl_MakeAppointment'),
	)


// Select Facility 
WebUI.selectOptionByLabel(
    findTestObject('TOPIC1-CURA Healthcare Service/MakeAppointment/ddl_Facility'),
    'Tokyo CURA Healthcare Center',
    false
)

// Apply for hospital readmission
WebUI.check(findTestObject('TOPIC1-CURA Healthcare Service/MakeAppointment/chk_Applyhospital'))


// Select Healthcare Program
WebUI.click(findTestObject('TOPIC1-CURA Healthcare Service/MakeAppointment/rdo_Medicare'))

// Open Visit Date 
WebUI.click(findTestObject('TOPIC1-CURA Healthcare Service/MakeAppointment/txt_VisitDate'))

//Select Date = Today + 30 days 
CalendarPicker calendar = new CalendarPicker()
calendar.selectDatePlusDays(30)

// Enter Comment 
WebUI.setText(
    findTestObject('TOPIC1-CURA Healthcare Service/MakeAppointment/txt_Comment'),
    'Appointment booking with dynamic date +30 days'
)

// Book Appointment 
WebUI.click(findTestObject('TOPIC1-CURA Healthcare Service/MakeAppointment/btn_BookAppointment'))

//VERIFY RESULT 
WebUI.verifyElementVisible(
    findTestObject('TOPIC1-CURA Healthcare Service/MakeAppointment/lbl_AppointmentConfirmation')
)

} catch (Exception e) {
	WebUI.takeScreenshot()
	throw e
} finally {
	baseTest.teardown()
}
