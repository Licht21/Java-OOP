public class CarApp {
    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Box");
        car1.merk = "Mercy";
        car1.sayHello();

        Mercedes mercy1 = new Mercedes("Mercedes","Sedan");
        mercy1.sayHello();
        System.out.println(mercy1.toString());
    }
}
