Feature: To test location API tests

  @AddLocation
  Scenario Outline: To test location API workflow
    Given payload with "<name>" "<address>" for ADD_LOCATION api
    When call "ADD_LOCATION" api using "POST" method
    Then status code is 200
    And store PLACE_ID

    Given payload for GET_LOCATION api
    When call "GET_LOCATION" api using "GET" method
    Then status code is 200

    Examples:
    |name      |address |
    |Pradip    |Perane  |
#    |Manoj     |Rajuri  |


  @DeleteLocation
  Scenario: To test delete location api
      Given payload for DELETE_LOCATION api
      When call "DELETE_LOCATION" api using "DELETE" method
      Then status code is 200


