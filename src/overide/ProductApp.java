package overide;

import java.util.Objects;

public class ProductApp {
    public static void main(String[] args) {
        Product product = new Product("Coffe", 12_000);
        Product product2 = new Product("Coffe", 12_000);
        System.out.println(product.hashCode());
        System.out.println(product2.hashCode());
        System.out.println(product.toString());
        System.out.println(product.equals(product2));
        System.out.println(Objects.equals(product,product2));
    }
}
