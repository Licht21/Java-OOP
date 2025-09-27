package polymorph;

class Manager extends Employee{
    Manager(String name) {
        super(name);
    }

    void sayHello() {
        System.out.println("Hello from Manager " + this.name);
    }
}
