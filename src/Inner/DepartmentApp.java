package Inner;

public class DepartmentApp {
    public static void main(String[] args) {
        Department department = new Department();
        department.setName("IT");
        System.out.println(department.getName());

        Department.Employee employee = department.new Employee();
        employee.setName("Muhammad Yusuf Aulia");
        System.out.println(employee.getName());
        System.out.println(employee.getDeptName());
    }
}
