public class PersonApp {
    public static void main(String[] args) {
        var person1 = new Person("Muhammad Yusuf");
        Person person2 = new Person("Muhammad Yusuf Aulia",21);

        System.out.println(person1.name);
        person1.name = "Muhammad Yusuf Aulia Lubis";
        System.out.println(person1.name);
//        Error due assignment to constant variable
//        person1.gender = "Female";

        person1.sayHello();
    }
}
