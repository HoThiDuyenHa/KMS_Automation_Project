package components

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

import java.time.LocalDate
import java.time.format.DateTimeFormatter

class CalendarPicker {

    def selectDatePlusDays(int plusDays) {
        LocalDate targetDate = LocalDate.now().plusDays(plusDays)
        String formattedDate = targetDate.format(
            DateTimeFormatter.ofPattern("dd/MM/yyyy")
        )

        TestObject visitDateInput = new TestObject()
        visitDateInput.addProperty(
            "id",
            ConditionType.EQUALS,
            "txt_visit_date"
        )

        WebUI.setText(visitDateInput, formattedDate)
    }
}
