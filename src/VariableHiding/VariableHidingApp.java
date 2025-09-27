package VariableHiding;

public class VariableHidingApp {
    public static void main(String[] args) {
//        Upcasting
         Child child = new Child();
         child.name = "Yusuf";
         child.doIt();

         Parent parent = (Parent) child;
         parent.doIt();
        System.out.println(parent.name);

//        Downcasting
//        Error: becasuse this parent instance don't have any relation to Child
//        Differently for Child that automatically call super() constructor
        Parent parent1 = new Parent();
        parent1.name = "Muhammad";
        parent1.doIt();

        try {
            Child child1 = (Child) parent1;
            child1.doIt();
            System.out.println(child1.name);
        } catch (Exception e) {
            throw new ClassCastException();
        }
    }
}
