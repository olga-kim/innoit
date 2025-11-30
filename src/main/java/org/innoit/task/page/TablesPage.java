package org.innoit.task.page;

import com.microsoft.playwright.Locator;
import org.innoit.task.config.ConfigReader;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class TablesPage extends BasePage {

    private static final String TABLE_ID = "#table2";
    private static final String URL = ConfigReader.getUrl() + "/tables";

    public void open() {
        page.navigate(URL);
    }

    public void orderByLastName(String sortedHeaderClass) {
        Locator columnToBeSorted = page.locator(TABLE_ID)
                .locator("thead .last-name");
        columnToBeSorted.click();

        Locator columnToBeSortedHeader = columnToBeSorted.locator("xpath=./..");
        assertThat(columnToBeSortedHeader).containsClass(sortedHeaderClass);
    }

    public List<String> getLastNames() {
        return page.locator(TABLE_ID)
                .locator("tbody tr td.last-name")
                .all()
                .stream()
                .map(Locator::textContent)
                .toList();
    }

    public String getDueForRow(int rowNumber) {
        return page.locator(TABLE_ID)
                .locator("tbody tr td.dues")
                .all()
                .get(rowNumber)
                .textContent();
    }
}
