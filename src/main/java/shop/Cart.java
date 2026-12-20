package shop;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {
    private static final Map<String, Double> CATALOGUE = Map.of(
            "Pen", 2.0,
            "Notebook", 5.0,
            "Backpack", 40.0,
            "Headphones", 60.0
    );
    private static final int MAX_QTY = 10;

    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String appliedCode;

    public void addItem(String name, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        int current = items.getOrDefault(name, 0);
        if (current + quantity > MAX_QTY) {
            throw new IllegalArgumentException("Cannot exceed maximum of 10 per item");
        }
        items.put(name, current + quantity);
    }

    public void removeItem(String name) {
        items.remove(name);
    }

    public boolean contains(String name) {
        return items.containsKey(name);
    }

    public int getQuantity(String name) {
        return items.getOrDefault(name, 0);
    }

    public double getSubtotal() {
        double total = 0.0;
        for (Map.Entry<String, Integer> e : items.entrySet()) {
            total += CATALOGUE.get(e.getKey()) * e.getValue();
        }
        return total;
    }

    public void applyDiscountCode(String code) {
        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid code");
        }
        this.appliedCode = code;
    }

    public double getDiscountedSubtotal() {
        double subtotal = getSubtotal();
        if ("SAVE10".equals(appliedCode)) {
            return subtotal * 0.9;
        }
        if ("SAVE20".equals(appliedCode) && subtotal >= 100) {
            return subtotal * 0.8;
        }
        return subtotal;
    }

    public double getShippingCost() {
        return getDiscountedSubtotal() >= 50 ? 0.0 : 5.0;
    }

    public double getTotal() {
        return getDiscountedSubtotal() + getShippingCost();
    }
}