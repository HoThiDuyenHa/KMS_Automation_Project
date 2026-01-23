import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import core.BaseTest

BaseTest baseTest = new BaseTest()
baseTest.setup()

try {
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

} catch (Exception e) {
	WebUI.takeScreenshot()
	throw e
} finally {
	baseTest.teardown()
}
