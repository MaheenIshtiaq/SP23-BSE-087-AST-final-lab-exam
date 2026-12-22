Feature: Shopping Cart
  As a customer
  I want to add items, apply discounts and see shipping charges
  So that I can check out correctly

  Background:
    Given an empty cart

  @smoke
  Scenario: Add one item to an empty cart
    When the customer adds 2 "Pen" to the cart
    Then the cart should contain 2 "Pen"

  @regression
  Scenario: Add the same item twice increases quantity
    When the customer adds 2 "Pen" to the cart
    And the customer adds 3 "Pen" to the cart
    Then the cart should contain 5 "Pen"

  @regression
  Scenario: Remove an item from the cart
    When the customer adds 2 "Pen" to the cart
    And the customer removes "Pen" from the cart
    Then the cart should not contain "Pen"

  @smoke
  Scenario: Empty cart total is zero
    Then the subtotal should be $0.0

  @regression
  Scenario: Subtotal of mixed items
    When the customer adds 2 "Pen" to the cart
    And the customer adds 1 "Notebook" to the cart
    Then the subtotal should be $9.0

  @regression
  Scenario: Shipping is free above the threshold
    When the customer adds 1 "Backpack" to the cart
    And the customer adds 1 "Headphones" to the cart
    Then the shipping cost should be $0.0

  @smoke
  Scenario: Shipping is charged below the threshold
    When the customer adds 1 "Pen" to the cart
    Then the shipping cost should be $5.0

  @negative
  Scenario: Quantity of zero is rejected
    When the customer tries to add 0 "Pen" to the cart
    Then an error "Quantity must be at least 1" should be shown

  @negative
  Scenario: Adding an eleventh unit is rejected
    Given the customer adds 10 "Pen" to the cart
    When the customer tries to add 1 "Pen" to the cart
    Then an error "Cannot exceed maximum of 10 per item" should be shown

  @negative
  Scenario: Removed item does not reappear in the cart
    When the customer adds 1 "Notebook" to the cart
    And the customer removes "Notebook" from the cart
    Then the cart should not contain "Notebook"

  @regression
  Scenario Outline: Discount codes and shipping threshold
    When the customer adds "<items>" to the cart
    And the customer applies discount code "<code>"
    Then the final subtotal should be "<discounted>"
    And the shipping cost should be "<shipping>"

    Examples:
      | items                     | code    | discounted | shipping |
      | 1 Headphones              | SAVE10  | 54.0       | 0.0      |
      | 1 Backpack                | SAVE10  | 36.0       | 5.0      |
      | 1 Headphones, 7 Notebook  | SAVE20  | 95.0       | 0.0      |
      | 1 Backpack, 1 Headphones  | SAVE20  | 80.0       | 0.0      |
      | 1 Pen                     | FAKE99  | ERROR      | N/A      |
      | 10 Notebook                | NONE    | 50.0       | 0.0      |

  @regression
  Scenario: Add multiple items using a data table
    When the customer adds these items:
      | item       | quantity |
      | Pen        | 3        |
      | Notebook   | 2        |
      | Backpack   | 1        |
    Then the cart should contain 3 "Pen"
    And the cart should contain 2 "Notebook"
    And the cart should contain 1 "Backpack"

  @regression
  Scenario: Check subtotal using money parameter type
    When the customer adds 1 "Backpack" to the cart
    And the customer adds 1 "Notebook" to the cart
    Then the subtotal should equal $45.00

  @smoke
  Scenario: Check total using money parameter type
    When the customer adds 1 "Pen" to the cart
    Then the total should equal $7.00