// Halah Hameed
// Course: COP3330C
// Programming Assignment 4
// DiscountPricingStrategy Class

package cart;

import product.Product;
import java.util.List;

public class DiscountPricingStrategy implements PricingStrategy {
    private final double discountRate; // 0.1 = 10% discount

    public DiscountPricingStrategy(double discountRate) {
        this.discountRate = discountRate;
    }

    @Override
    public double calculateTotal(List<Product> products) {
        double total = products.stream().mapToDouble(Product::getPrice).sum();
        return total - (total * discountRate);
    }
}
