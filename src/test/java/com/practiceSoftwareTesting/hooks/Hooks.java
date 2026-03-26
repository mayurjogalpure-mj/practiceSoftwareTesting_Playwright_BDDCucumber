package com.practiceSoftwareTesting.hooks;

import com.practiceSoftwareTesting.base.BrowserCreationFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BrowserCreationFactory {

    @Before
    public void setUp() {
        initBrowser();
    }

    @After
    public void tearDown() {
        closeBrowser();
    }
}
