package components
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject


public class SideMenu {

    TestObject btnLogout  = findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Component_Sidebar/btn_Logout')
    TestObject btnHome    = findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Component_Sidebar/btn_Home')
    TestObject btnHistory = findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Component_Sidebar/btn_History')
    TestObject btnProfile = findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Component_Sidebar/btn_Profile')
    TestObject btnToggle  = findTestObject('Object Repository/TOPIC1-CURA Healthcare Service/Component_Sidebar/btn_Toggle')

    def logout() {
        WebUI.click(btnLogout)
    }

    def home() {
        WebUI.click(btnHome)
    }

    def history() {
        WebUI.click(btnHistory)
    }

    def profile() {
        WebUI.click(btnProfile)
    }

    def toggle() {
        WebUI.click(btnToggle)
    }
}
