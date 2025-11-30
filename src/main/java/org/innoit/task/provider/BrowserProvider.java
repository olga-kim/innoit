package org.innoit.task.provider;

import com.google.inject.Inject;
import com.google.inject.Provider;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

public class BrowserProvider implements Provider<Browser> {

    private final String browser;

    @Inject
    private Playwright playwright;

    public BrowserProvider() {
        browser = System.getProperty("browser", "chrome").toLowerCase();
    }

    @Override
    public Browser get() {
        return switch (browser) {
            case "firefox" -> playwright.firefox().launch(buildLaunchOptions());
            case "webkit" -> playwright.webkit().launch(buildLaunchOptions());
            default -> playwright.chromium().launch(buildLaunchOptions());
        };
    }

    private BrowserType.LaunchOptions buildLaunchOptions() {
        return new BrowserType.LaunchOptions()
                .setHeadless(Boolean.parseBoolean(System.getProperty("headless", "false")));
    }
}
