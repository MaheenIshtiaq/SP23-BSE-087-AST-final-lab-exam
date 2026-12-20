Feature: Shopping Cart
  As a customer
  I want to add items, apply discounts and see shipping charges
  So that I can check out correctly

  Scenario: Add one item to an empty cart
    Given an empty cart
    When the customer adds 2 "Pen" to the cart
    Then the cart should contain 2 "Pen"

  Scenario: Add the same item twice increases quantity
    Given an empty cart
    When the customer adds 2 "Pen" to the cart
    And the customer adds 3 "Pen" to the cart
    Then the cart should contain 5 "Pen"

  Scenario: Remove an item from the cart
    Given an empty cart
    When the customer adds 2 "Pen" to the cart
    And the customer removes "Pen" from the cart
    Then the cart should not contain "Pen"

  Scenario: Empty cart total is zero
    Given an empty cart
    Then the subtotal should be $0.0

  Scenario: Subtotal of mixed items
    Given an empty cart
    When the customer adds 2 "Pen" to the cart
    And the customer adds 1 "Notebook" to the cart
    Then the subtotal should be $9.0

  Scenario: Shipping is free above the threshold
    Given an empty cart
    When the customer adds 1 "Backpack" to the cart
    And the customer adds 1 "Headphones" to the cart
    Then the shipping cost should be $0.0

  Scenario: Shipping is charged below the threshold
    Given an empty cart
    When the customer adds 1 "Pen" to the cart
    Then the shipping cost should be $5.0

  Scenario: Quantity of zero is rejected
    Given an empty cart
    When the customer tries to add 0 "Pen" to the cart
    Then an error "Quantity must be at least 1" should be shown

  Scenario: Adding an eleventh unit is rejected
    Given an empty cart
    And the customer adds 10 "Pen" to the cart
    When the customer tries to add 1 "Pen" to the cart
    Then an error "Cannot exceed maximum of 10 per item" should be shown

  Scenario: Removed item does not reappear in the cart
    Given an empty cart
    When the customer adds 1 "Notebook" to the cart
    And the customer removes "Notebook" from the cart
    Then the cart should not contain "Notebook"