package com.practiceSoftwareTesting.base;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class BasePage {

    protected Page page;

    public BasePage() {
        this.page = BrowserCreationFactory.getPage();
    }

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void fillText(Locator locator, String value) {
        locator.click();
        locator.press("Control+A");
        locator.press("Backspace");
        locator.fill(value);

        printMessage("Filling text: " + value);
    }
}
