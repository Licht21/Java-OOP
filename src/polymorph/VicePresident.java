package polymorph;

class VicePresident extends Manager{
    String department;

    VicePresident(String name, String department) {
        super(name);
        this.department = department;
    }

    void sayHello() {
        System.out.println("Hello From Vice President " + this.name);
    }
}
