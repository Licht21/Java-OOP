package polymorph;

public class PolymorphApp {
    public static void main(String[] args) {
        Employee employee = new Employee("Aulia");
        employee.sayHello();
//        Since Manager is Subclass of Employee, it would not occur an error
//        It Will be called polymorph since it's Employee with Manager Object
        employee = new Manager("Aulia");
        employee.sayHello();

        employee = new VicePresident("Aulia", "IT");
        employee.sayHello();
//        Even the object access VicePresident Method, the field still refers
//        to Employee, since it's the data type. So we can't access department
//        field that's in the VicePresident Class
//        employee.department;

//        Type Casting
        sayHello(new Employee("Muhammad"));
        sayHello(new VicePresident("Muhammad","IT"));
        sayHello(new Manager("Muhammad"));

    }
//        Type Check and Casting
//        We need this if we want to casting data type of object to specific,
//        to avoid polymorph, so we can access field in the specific data type
    static void sayHello(Employee employee) {
        if (employee instanceof VicePresident) {
            VicePresident vicePresident = (VicePresident) employee;
            System.out.println("Hello Vice President " + vicePresident.name + " from department " + vicePresident.department);
        } else if(employee instanceof Manager) {
            Manager manager = (Manager) employee;
            System.out.println("Hello Manager " + manager.name);
        }
          else {
            System.out.println("Hello " + employee.name);
        }
    }
}
