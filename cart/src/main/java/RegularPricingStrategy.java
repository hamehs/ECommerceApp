// Halah Hameed
// Course: COP3330C
// Programming Assignment 4
// RegularPricingStrategy Class

package cart;

import product.Product;
import java.util.List;

public class RegularPricingStrategy implements PricingStrategy {
    @Override
    public double calculateTotal(List<Product> products) {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }
}
