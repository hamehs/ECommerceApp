// Halah Hameed
// Course: COP3330C
// Programming Assignment 4
// PricingStrategy Interface

package cart;

import product.Product;
import java.util.List;

public interface PricingStrategy {
    double calculateTotal(List<Product> products);
}
