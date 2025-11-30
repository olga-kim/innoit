package org.innoit.task.page;

import org.innoit.task.config.ConfigReader;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DropdownPage extends BasePage {

    private static final String URL = ConfigReader.getUrl() + "/dropdown";

    public void open() {
        page.navigate(URL);
    }

    public void selectOption(String option) {
        page.locator("#dropdown")
                .selectOption(option);

        assertThat(page.locator("select > option[selected]")).hasText(option);
    }

}
