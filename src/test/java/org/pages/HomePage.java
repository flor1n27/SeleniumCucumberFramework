package org.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    public WebDriver driver;
    public By successfulLoginMessage = By.id("toast-container");

    public HomePage(WebDriver driver){
        this.driver = driver;
    }
    public String successfulLogin(){
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOfElementLocated(successfulLoginMessage));
        return driver.findElement(successfulLoginMessage).getText();
    }
}
