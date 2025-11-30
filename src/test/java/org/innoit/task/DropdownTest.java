package org.innoit.task;

import org.innoit.task.page.DropdownPage;
import org.junit.jupiter.api.Test;

public class DropdownTest extends BaseTest {

    private static final String OPTION_1 = "Option 1";
    private static final String OPTION_2 = "Option 2";

    @Test
    public void shouldSelectOption() {
        DropdownPage page = webPageInstance(DropdownPage.class);
        page.open();
        page.selectOption(OPTION_1);
        page.selectOption(OPTION_2);
    }

}
