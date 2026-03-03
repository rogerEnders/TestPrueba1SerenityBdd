Feature: Registration


  Scenario Outline: Successful registration
    Given Pepito wants to sign up  in the application
    When Pepito sends the required information to sign up
      | <name> | <last name> | <age> | <email> | <country> |
    Then Pepito should have a new account created
    Examples:
      | name     | last name | age | email                  | country |
      | roger    | loayza    | 32  | pruebas@pruebas.com    | Peru    |
      | fernando | lopez     | 37  | pruebassss@pruebas.com | Peru    |


  Scenario: Missing required field for registration
    Given Pepito wants to sign up  in the application
    When Pepito does not send the required information
    Then Pepito should be told all field are required







