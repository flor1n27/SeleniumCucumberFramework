package org.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.utils.TestContext;

public class Hooks {
    TestContext testContext;

    public Hooks(TestContext testContext) {
        this.testContext = testContext;
            }

    @Before
    public void setUp() {
        testContext.getDriverManager().getDriver();
    }

    @After
    public void tearDown() {
        testContext.getDriverManager().quitDriver();
    }
}