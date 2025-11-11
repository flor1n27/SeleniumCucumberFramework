package org.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.utils.ConfigReader;

import java.time.Duration;

public class LoginPage {
    public LoginPage(WebDriver driver){
        this.driver = driver;
        driver.get(ConfigReader.getProperty("baseURL"));
    }
    public WebDriver driver;
    public By emailField = By.id("userEmail");
    public By passwordField= By.id("userPassword");
    public By loginButton = By.id("login");
    public By unSuccessfulLoginMessage = By.id("toast-container");
    By emailError = By.xpath("//div[@class='invalid-feedback']//div[contains(text(), 'Email')]");
    By passwordError = By.xpath("//div[@class='invalid-feedback']//div[contains(text(), 'Password')]");

    public void fillCredentials(String email, String password){
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
    }
    public void clickLogin(){
        driver.findElement(loginButton).click();
    }

    public String unSuccessfulLogin(){
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOfElementLocated(unSuccessfulLoginMessage));
        return driver.findElement(unSuccessfulLoginMessage).getText();
    }

    public String emailIsRequired(){
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOfElementLocated(emailError));
        return driver.findElement(emailError).getText();
    }

    public String passwordIsRequired(){
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOfElementLocated(passwordError));
        return driver.findElement(passwordError).getText();
    }
}
