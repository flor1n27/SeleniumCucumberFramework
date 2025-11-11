package org.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManager {

    public WebDriver driver;

    public WebDriver getDriver() {
        if (driver == null)
            if (ConfigReader.getProperty("browser").equalsIgnoreCase("chrome"))
                driver = new ChromeDriver();
            else if (ConfigReader.getProperty("browser").equalsIgnoreCase("firefox"))
                driver = new FirefoxDriver();
            else if (ConfigReader.getProperty("browser").equalsIgnoreCase("edge"))
                driver = new EdgeDriver();

        driver.manage().window().maximize();
        return driver;
    }
    public void quitDriver(){
        if (driver!=null)
            driver.quit();
    }
}
