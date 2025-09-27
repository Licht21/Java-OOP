package Anonymous;

public class GreetingsApp {
    public static void main(String[] args) {
        Greetings greetings = new Greetings() {
            @Override
            public void sayHello() {
                System.out.println("Hello");
            }

            @Override
            public void sayHello(String name) {
                System.out.println("Hello " + name);
            }
        };

        greetings.sayHello();
        greetings.sayHello("Aulia");
    }
}
