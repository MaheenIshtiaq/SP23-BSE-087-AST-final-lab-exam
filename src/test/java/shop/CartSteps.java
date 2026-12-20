package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.ParameterType;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.datatable.DataTable;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartSteps {

    private Cart cart;
    private String lastErrorMessage;

    @Before
    public void setUp() {
        cart = new Cart();
        lastErrorMessage = null;
    }

    @After
    public void tearDown() {
        cart = null;
        lastErrorMessage = null;
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("Step failed in scenario: " + scenario.getName());
        }
    }

    @ParameterType("\\$(\\d+(?:\\.\\d+)?)")
    public Double money(String amount) {
        return Double.parseDouble(amount);
    }

    @Given("an empty cart")
    public void an_empty_cart() {
        cart = new Cart();
        lastErrorMessage = null;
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

    @When("the customer adds {string} to the cart")
    public void the_customer_adds_items_to_the_cart(String itemList) {
        for (String entry : itemList.split(",")) {
            String[] parts = entry.trim().split(" ", 2);
            int qty = Integer.parseInt(parts[0]);
            String name = parts[1];
            cart.addItem(name, qty);
        }
    }

    @When("the customer applies discount code {string}")
    public void the_customer_applies_discount_code(String code) {
        if (code.equals("NONE")) return;
        try {
            cart.applyDiscountCode(code);
        } catch (IllegalArgumentException e) {
            lastErrorMessage = e.getMessage();
        }
    }

    @Then("the final subtotal should be {string}")
    public void the_final_subtotal_should_be(String expected) {
        if (expected.equals("ERROR")) {
            assertEquals("Invalid code", lastErrorMessage);
        } else {
            assertEquals(Double.parseDouble(expected), cart.getDiscountedSubtotal());
        }
    }

    @Then("the shipping cost should be {string}")
    public void the_shipping_cost_should_be_str(String expected) {
        if (expected.equals("N/A")) return;
        assertEquals(Double.parseDouble(expected), cart.getShippingCost());
    }

    @When("the customer adds these items:")
    public void the_customer_adds_these_items(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String item = row.get("item");
            int qty = Integer.parseInt(row.get("quantity"));
            cart.addItem(item, qty);
        }
    }

    @Then("the subtotal should equal {money}")
    public void the_subtotal_should_equal(Double amount) {
        assertEquals(amount, cart.getSubtotal());
    }

    @Then("the total should equal {money}")
    public void the_total_should_equal(Double amount) {
        assertEquals(amount, cart.getTotal());
    }
}