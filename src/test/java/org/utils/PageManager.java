package org.utils;

import org.openqa.selenium.WebDriver;
import org.pages.HomePage;
import org.pages.LoginPage;

public class PageManager{

    public WebDriver driver;

    public PageManager(WebDriver driver){
        this.driver = driver;
    }

    public LoginPage getLoginPage(){
        return new LoginPage(driver);
    }

    public HomePage getHomePage(){
        return new HomePage(driver);
    }
}
