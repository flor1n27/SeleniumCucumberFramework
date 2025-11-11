package org.stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.pages.HomePage;
import org.pages.LoginPage;
import org.testng.Assert;
import org.utils.TestContext;


import java.util.List;

public class LoginSteps {

    public TestContext testContext;
    public LoginPage loginPage;
    public HomePage homePage;

    public LoginSteps(TestContext testContext){
        this.testContext = testContext;
    }

    @Given("user is on login page")
    public void user_is_on_login_page() {
    loginPage = testContext.getPageManager().getLoginPage();

    }
    @When("user fills the fields with valid credentials")
    public void user_fills_the_fields_with_valid_credentials(List<String> credentials) {
        String email = credentials.get(0);
        String password = credentials.get(1);
        loginPage.fillCredentials(email,password);
    }
    @When("clicks login")
    public void clicks_login() {
        loginPage.clickLogin();
    }
    @Then("login is successful")
    public void login_is_successful() {
        homePage = testContext.getPageManager().getHomePage();

        String loginMessage = homePage.successfulLogin();
        Assert.assertTrue(loginMessage.contains("Login Successfully"),
                "Expected login message not found!");
        }

    @When("user fills the fields with valid email and invalid password")
    public void user_fills_the_fields_with_valid_email_and_invalid_password(List<String> credentials) {
        String email = credentials.get(0);
        String password = credentials.get(1);
        loginPage.fillCredentials(email,password);
    }
    @Then("login is unsuccessful")
    public void login_is_unsuccessful() {
        String loginMessage = loginPage.unSuccessfulLogin();
        Assert.assertTrue(loginMessage.contains("Incorrect email or password."),
                "Expected login message not found!");
    }

    @When("user fills the fields with invalid email")
    public void user_fills_the_fields_with_invalid_email(List<String> credentials) {
        String email = credentials.get(0);
        String password = credentials.get(1);
        loginPage.fillCredentials(email,password);
    }

    @Then("email is required message displayed")
    public void email_is_required_message_displayed() {
        String emailMessage = loginPage.emailIsRequired();
        Assert.assertTrue(emailMessage.contains("*Email is required"),
                "Expected message not found!");
    }
    @Then("password is required message displayed")
    public void password_is_required_message_displayed() {
        String passwordMessage = loginPage.passwordIsRequired();
        Assert.assertTrue(passwordMessage.contains("*Password is required"),
                "Expected message not found!");
    }

}
