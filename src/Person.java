class Person {
    String name;
    Integer age;
    final String gender = "Male";


    Person(String name, Integer age) {
//        with this keyword, we can avoid variable shadowing
        this.name = name;
        this.age = age;
        System.out.println("Hello from constructor");
    }

    Person(String name) {
//        this constructor can call another constructor with this keyword
        this(name,null);
        System.out.println("Hello from constructor with 1 param");
    }

    void sayHello (String name) {
        System.out.println("Hello, my name is " + name);
    }

    void sayHello () {
        this.sayHello("Bos");
    }
}
