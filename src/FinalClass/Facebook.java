package FinalClass;

public class Facebook {
    private String name;
    private String password;

//    final method can't be overide on the subclass
    final void sayHello() {
        System.out.println("Hello");
    }
}

class Threads extends Facebook{
//    void sayHello(){
//
//    };
}
