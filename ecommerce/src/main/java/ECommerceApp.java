// Halah Hameed
// Course: COP3330C
// Programming Assignment 4
// ECommerceApp - Main Application Module

package ecommerce;

import product.Product;
import cart.ShoppingCart;
import cart.RegularPricingStrategy;
import cart.DiscountPricingStrategy;
import cart.BulkDiscountPricingStrategy;

public class ECommerceApp {
    public static void main(String[] args) {
        // Standard discount percentage
        final double STANDARD_DISCOUNT = 0.1;  // 10%

        // Bulk discount settings
        final int BULK_MINIMUM_QTY = 5;
        final double BULK_DISCOUNT = 0.2;  // 20%

        // Create shopping carts with different strategies
        ShoppingCart regularCart = new ShoppingCart(new RegularPricingStrategy());
        ShoppingCart discountCart = new ShoppingCart(new DiscountPricingStrategy(STANDARD_DISCOUNT));
        ShoppingCart bulkDiscountCart = new ShoppingCart(new BulkDiscountPricingStrategy(BULK_MINIMUM_QTY, BULK_DISCOUNT));

        // Create at least 5 products
        Product p1 = new Product("Laptop", 999.99);
        Product p2 = new Product("Mouse", 25.99);
        Product p3 = new Product("Keyboard", 59.99);
        Product p4 = new Product("Monitor", 189.99);
        Product p5 = new Product("Headphones", 79.99);

        // Add all five products to each cart
        Product[] allProducts = {p1, p2, p3, p4, p5};
        for (Product p : allProducts) {
            regularCart.addProduct(p);
            discountCart.addProduct(p);
            bulkDiscountCart.addProduct(p);
        }

        // Display each cart to test the different pricing strategies
        System.out.println("Regular Pricing Strategy:");
        regularCart.displayCart();

        System.out.println("\nDiscount Pricing Strategy:");
        discountCart.displayCart();

        System.out.println("\nBulk Discount Pricing Strategy:");
        bulkDiscountCart.displayCart();
    }
}
