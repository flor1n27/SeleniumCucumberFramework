Feature: Login functionality
  #In order to access the products page the user needs to complete the fields with a valid email and password and click login in
  Scenario: Successful login with valid credentials
    Given user is on login page
    When user fills the fields with valid credentials
      | johnSnow@gmail.com |
      | Parola123          |
    And clicks login
    Then login is successful

  Scenario: Unsuccessful login with invalid password and valid password
    Given user is on login page
    When user fills the fields with valid email and invalid password
      | johnSnow@gmail.com |
      | Parola123432       |
    And clicks login
    Then login is unsuccessful

  Scenario: Unsuccessful login with invalid email
    Given user is on login page
    When user fills the fields with invalid email
      | john@gmail.com |
      | Parola123      |
    And clicks login
    Then login is unsuccessful

  Scenario: Login button is clicked with empty fields
    Given user is on login page
    When clicks login
    Then email is required message displayed
    And password is required message displayed
