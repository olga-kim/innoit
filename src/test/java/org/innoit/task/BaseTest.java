package org.innoit.task;

import com.google.inject.Guice;
import com.google.inject.Injector;
import com.microsoft.playwright.Playwright;
import org.innoit.task.page.BasePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {

    protected Injector injector;

    @BeforeEach
    public void setUp() {
        injector = Guice.createInjector(new PlaywrightModule());
    }

    @AfterEach
    public void tearDown() {
        injector.getInstance(Playwright.class).close();
        //page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("clicked_table.png")));
    }


    protected <T extends BasePage> T webPageInstance(Class<T> clazz) {
        return injector.getInstance(clazz);
    }
}
