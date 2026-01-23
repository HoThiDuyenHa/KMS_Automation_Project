package core

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

class BaseTest {

	void setup() {
		WebUI.openBrowser('')
		WebUI.maximizeWindow()
	}

	void teardown() {
		WebUI.closeBrowser()
	}
}
