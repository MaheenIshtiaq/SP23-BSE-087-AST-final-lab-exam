package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartSteps {

    private Cart cart;
    private String lastErrorMessage;

    @Given("an empty cart")
    public void an_empty_cart() {
        cart = new Cart();
    }

    @When("the customer adds {int} {string} to the cart")
    public void the_customer_adds_to_the_cart(Integer quantity, String item) {
        cart.addItem(item, quantity);
    }

    @When("the customer removes {string} from the cart")
    public void the_customer_removes_from_the_cart(String item) {
        cart.removeItem(item);
    }

    @When("the customer tries to add {int} {string} to the cart")
    public void the_customer_tries_to_add_to_the_cart(Integer quantity, String item) {
        try {
            cart.addItem(item, quantity);
        } catch (IllegalArgumentException e) {
            lastErrorMessage = e.getMessage();
        }
    }

    @Then("the cart should contain {int} {string}")
    public void the_cart_should_contain(Integer quantity, String item) {
        assertEquals(quantity, cart.getQuantity(item));
    }

    @Then("the cart should not contain {string}")
    public void the_cart_should_not_contain(String item) {
        assertFalse(cart.contains(item));
    }

    @Then("the subtotal should be ${double}")
    public void the_subtotal_should_be(Double amount) {
        assertEquals(amount, cart.getSubtotal());
    }

    @Then("the shipping cost should be ${double}")
    public void the_shipping_cost_should_be(Double amount) {
        assertEquals(amount, cart.getShippingCost());
    }

    @Then("an error {string} should be shown")
    public void an_error_should_be_shown(String message) {
        assertTrue(lastErrorMessage != null && lastErrorMessage.equals(message));
    }
}