
import java.util.*;

class Product {
    String productName;
    double price;
    double rating;

    Product(String name, double price, double rating) {
        this.productName = name;
        this.price = price;
        this.rating = rating;
    }

    public String toString() {
        return productName + " - ₹" + price + " - Rating: " + rating;
    }
}

public class ProductSorter {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 60000, 4.7),
            new Product("Mouse", 800, 4.7),
            new Product("Phone", 35000, 4.5)
        );

        // Sorting using Lambda
        Collections.sort(products, 
            (p1, p2) -> p2.rating == p1.rating ?
                         Double.compare(p1.price, p2.price) :
                         Double.compare(p2.rating, p1.rating)
        );

        products.forEach(System.out::println);
    }
}
