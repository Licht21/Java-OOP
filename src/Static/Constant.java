package Static;

public class Constant {
//    Static Field
    public static String name = "Muhammad Yusuf Aulia";
    public static int age = 21;
    public static long FreeMemory;

    static void sayHello() {
        System.out.println("Hello World");
    }

    static {
        FreeMemory = Runtime.getRuntime().freeMemory();
    }
}
