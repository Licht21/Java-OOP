package interfaces;

public interface Car extends HasBrand {
//    String name;
    void drive();

    int getTire();

//    Default method is use when we don't want to all of subinterfaces
//    override the method and only specific child need it.
    default boolean isBig(){
        return true;
    };

}
