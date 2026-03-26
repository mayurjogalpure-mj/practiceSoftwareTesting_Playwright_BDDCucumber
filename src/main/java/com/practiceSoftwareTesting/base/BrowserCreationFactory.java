package com.practiceSoftwareTesting.base;

import com.microsoft.playwright.*;

import java.util.Arrays;

public class BrowserCreationFactory {
    private static final ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    private static final ThreadLocal<Browser> browser = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> browserContext = new ThreadLocal<>();
    private static final ThreadLocal<Page> page = new ThreadLocal<>();

    public static Playwright getPlaywright() {
        return playwright.get();
    }

    public static Browser getBrowser() {
        return browser.get();
    }

    public static BrowserContext getBrowserContext() {
        return browserContext.get();
    }

    public static Page getPage() {
        return page.get();
    }

    protected void initBrowser() {
        playwright.set(Playwright.create());

        browser.set(playwright.get().chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setArgs(Arrays.asList("--start-maximized", "--force-device-scale-factor=1"))));

        browserContext.set(browser.get().newContext(new Browser.NewContextOptions()
                .setViewportSize(null)));

        page.set(browserContext.get().newPage());

        System.out.println("Browser created ------------------------------------------------\n");
    }

    protected void closeBrowser() {
        getPage().close();
        getBrowserContext().close();
        getBrowser().close();
        getPlaywright().close();

        System.out.println("\nBrowser closed ------------------------------------------------");
    }
}
