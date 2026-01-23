import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import java.time.LocalDate
import java.time.format.DateTimeFormatter

import core.BaseTest

BaseTest baseTest = new BaseTest()
baseTest.setup()

try {

    //  LOGIN 
    WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

    WebUI.verifyElementVisible(
        findTestObject('TOPIC1-CURA Healthcare Service/Login/lbl_Healthcare')
    )

    WebUI.click(
        findTestObject('TOPIC1-CURA Healthcare Service/Login/btn_MakeAppointment')
    )

    WebUI.waitForElementVisible(
        findTestObject('TOPIC1-CURA Healthcare Service/Login/lbl_Login'),
        10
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

    WebUI.verifyElementVisible(
        findTestObject('TOPIC1-CURA Healthcare Service/Login/lbl_MakeAppointment')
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

} catch (Exception e) {
    WebUI.takeScreenshot()
    throw e
} finally {
    baseTest.teardown()
}
