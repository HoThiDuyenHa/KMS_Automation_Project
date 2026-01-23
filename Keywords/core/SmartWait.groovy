package core

import org.openqa.selenium.WebElement
import org.openqa.selenium.Point
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.common.WebUiCommonHelper

public class SmartWait {

    @Keyword
    static void waitClickableWithAnimation(TestObject to, int timeout = 10) {
        // 1. Chờ element xuất hiện trước
        WebUI.waitForElementPresent(to, timeout)
        WebElement element = WebUiCommonHelper.findWebElement(to, timeout)

        long startTime = System.currentTimeMillis()
        Point lastLocation = null
        
        // 2. Vòng lặp kiểm tra vị trí (Animation Control)
        while ((System.currentTimeMillis() - startTime) < timeout * 1000) {
            Point currentLocation = element.getLocation()

            // Nếu vị trí hiện tại trùng với vị trí cách đây 100ms -> Animation dừng
            if (lastLocation != null && currentLocation.equals(lastLocation)) {
                break
            }

            lastLocation = currentLocation
            // Đợi một khoảng ngắn để kiểm tra sự thay đổi vị trí
            Thread.sleep(200) 
        }
        
        // 3. Cuối cùng mới chờ Clickable theo chuẩn Selenium
        WebUI.waitForElementClickable(to, 5)
    }
}