Feature: Add transaction

  Scenario: Add new transaction

    Given Pepito is logged into application
    |user |pass|

    When Pepito enters the required information for the new transaction
    |23-02-2026|5700|mi practica|
    Then Pepito should see a new transaction in the transaction list with correct details


