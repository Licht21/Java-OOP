package Static;

public class StaticApp {
    public static void main(String[] args) {
//        Static Field
        System.out.println(Constant.name);
        System.out.println(Constant.age);

//        Static Method
        Constant.sayHello();

//        Static Block
        System.out.println(Constant.FreeMemory);

        Country.City city = new Country.City();
        System.out.println(city.getName());
    }
}
