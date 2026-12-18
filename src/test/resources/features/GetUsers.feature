Feature: Get all users

  @regression @positive @smoke
  Scenario: Get all users success scenario
    Given I have the auth token
    When I fetch the users
    Then I should get list of all users
    And response code should be "200"



