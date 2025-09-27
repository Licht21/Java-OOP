package polymorph;

class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }

    void sayHello() {
        System.out.println("this is a hello from employee " + this.name);
    }
}
