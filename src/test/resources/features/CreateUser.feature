Feature: Create User

  @regression @positive @smoke
  Scenario: Create user using hardcoded credentials
    When I create the user with username "sanjeev" and email "sanjeev@example.com" with unique timestamp prefixed in the email
    Then I should get success response code as 201
    And I fetch the users
    And I should see my user in the getuser list

    Scenario: Create user using already present email id
      Given I have user with name "sanjeev" and email "sanjeev@example.com" with unique timestamp prefixed in the email
      When I try to create a user with same email
      Then I should get failure response code as 409
      And I should see code as "conflict"
      And I should see param "detail" vaule as "You already have a user with this email."

  Scenario Outline: Create user using already present email id
    Given I have user with name "<name>" and email "<email>" with unique timestamp prefixed in the email
    When I try to create a user with same email
    Then I should get failure response code as <statusCode>
    And I should see param "detail" vaule as "<message>"
    Examples:
      | name | email | statusCode | message |
      |  sanejev    | sanjeev@example.com      | 409           |      You already have a user with this email.   |
      |  sanejev    | sanjeev1@example.com      | 409           |      You already have a user with this email.   |
      |  sanejev    | sanjeev2@example.com      | 409           |      You already have a user with this email.   |

    @new
    Scenario: Create user using datatables
      When I create user with following details
        | name        | email             |
        | Test User   | test1@example1.com   |
      Then I should get success response code as 201
