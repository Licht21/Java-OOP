package interfaces;

public class AvanzaApp {
    public static void main(String[] args) {
        Avanza car = new Avanza();
        car.toString();
        test(car);
    }

    static void test(Car car){
        System.out.println("Work");
    }
}
