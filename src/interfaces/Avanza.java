package interfaces;

public class Avanza implements Car{
    String brand;

    public void drive(){
        System.out.println("Vroom");
    }

    public int getTire(){
        return 4;
    }

    public String getBrand(){
    return this.brand;
    }
}
