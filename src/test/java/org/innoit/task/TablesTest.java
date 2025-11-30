package org.innoit.task;

import org.innoit.task.page.TablesPage;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class TablesTest extends BaseTest {

    private static final String HEADER_SORTED_DOWN_CLASS = "headerSortDown";
    private static final String HEADER_SORTED_UP_CLASS = "headerSortUp";
    private static final String EXPECTED_DUE_FOR_SECOND_ROW = "$100.00";

    private static final Comparator<String> COMPARATOR = String::compareTo;

    @Test
    public void shouldSortColumn() {
        TablesPage page = webPageInstance(TablesPage.class);
        page.open();
        page.orderByLastName(HEADER_SORTED_DOWN_CLASS);
        List<String> lastNames = page.getLastNames();

        assertThat(lastNames)
                .isEqualTo(lastNames.stream().sorted(COMPARATOR).collect(Collectors.toList()));

        page.orderByLastName(HEADER_SORTED_UP_CLASS);
        lastNames = page.getLastNames();

        assertThat(lastNames)
                .isEqualTo(lastNames.stream().sorted(COMPARATOR.reversed()).collect(Collectors.toList()));
    }

    @Test
    public void shouldHaveExpectedDue() {
        TablesPage page = webPageInstance(TablesPage.class);
        page.open();
        page.orderByLastName(HEADER_SORTED_DOWN_CLASS);
        page.orderByLastName(HEADER_SORTED_UP_CLASS);

        String actualDue = page.getDueForRow(1);
        assertThat(actualDue).isEqualTo(EXPECTED_DUE_FOR_SECOND_ROW);
    }
}
