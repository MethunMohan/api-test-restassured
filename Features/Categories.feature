Feature: Assurity Assignment - Categories Endpoint Validation

  As a Test Automation Professional
  I want to test the categories endpoint
  So that team has confidence in the code change

  @positive
  Scenario Outline: Categories endpoint validation
    Given a user sets up a request for category 6327
    When a user hits categories endpoint
    Then the response status code is 200
    And response matches the following JSONPath in any order
      | Name      | Carbon credits  |
      | CanRelist | true            |
    And element "<element>" with object "<Object1>" contains text "<Object2>"

    Examples:
      | element     | Object1       | Object2                     |
      | Promotions  | Name=Gallery  | Description=2x larger image |

    # The below scenario is just to check the above tests for a different category ID and obviously it fails
  @negative
  Scenario Outline: Categories endpoint validation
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
