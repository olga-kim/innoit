package org.innoit.task;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.innoit.task.provider.BrowserContextProvider;
import org.innoit.task.provider.BrowserProvider;
import org.innoit.task.provider.PageProvider;
import org.innoit.task.provider.PlaywrightProvider;

public class PlaywrightModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(Playwright.class).toProvider(PlaywrightProvider.class).in(Singleton.class);
        bind(Browser.class).toProvider(BrowserProvider.class).in(Singleton.class);
        bind(BrowserContext.class).toProvider(BrowserContextProvider.class).in(Singleton.class);
        bind(Page.class).toProvider(PageProvider.class).in(Singleton.class);
    }
}
