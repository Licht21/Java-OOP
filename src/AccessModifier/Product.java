package AccessModifier;

public class Product {
    protected String name;
    protected int price;

    protected String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}
