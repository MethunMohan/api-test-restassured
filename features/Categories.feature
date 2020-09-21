Feature: API Test - Categories Endpoint Validations

  As a Test Automation Professional
  I want to be able to test the categories endpoint reliably and repeatedly
  So that team has confidence during the code changes

  @positive
  Scenario Outline: Categories endpoint validation - Positive
    Given a user sets up a request for category 6327
    When a user hits categories endpoint
    Then the response status code is 200
    And response matches the following JSONPath in any order
      | Name      | Carbon credits  |
      | CanRelist | true            |
    And element "<element>" with object "<Object1>" contains text "<Object2>"

    Examples:
      | element     | Object1       | Object2                     |
      | Promotions  | Name=Gallery  | Description=Good position in category |

    # The below scenario is just to check the above tests for a different category ID and obviously it fails
  @negative
  Scenario Outline: Categories endpoint validation - Negative only to showcase reporting feature
    Given a user sets up a request for category 6328
    When a user hits categories endpoint
    Then the response status code is 200
    And response matches the following JSONPath in any order
      | Name      | Carbon credits  |
      | CanRelist | true            |
    And element "<element>" with object "<Object1>" contains text "<Object2>"

    Examples:
      | element     | Object1       | Object2                     |
      | Promotions  | Name=Gallery  | Description=2x larger image |
