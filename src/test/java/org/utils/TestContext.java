package org.utils;

public class TestContext {
    private final DriverManager driverManager;
    private final PageManager pageManager;

    public TestContext() {
        driverManager = new DriverManager();
        pageManager = new PageManager(driverManager.getDriver());
    }

    public DriverManager getDriverManager() {
        return driverManager;
    }

    public PageManager getPageManager() {
        return pageManager;
    }
}
