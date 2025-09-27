package Abstract;

public class LocationApp {
    public static void main(String[] args) {
//        Abstract class is a class that only can be use to make subclass
//        Abstract class can't be used to instance
//        Error because Location is abstract class
//        Location location = new Location();

        Location city = new City();
        city.name = "Medan";
        city.sayHello();
        System.out.println(city.name);
    }
}
