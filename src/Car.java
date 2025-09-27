 class Car {
    String merk;
    String category;

    Car (String merk, String category) {
        this.merk = merk;
        this.category = category;
    }

    void TurnOn() {
        System.out.println("Car is turn on");
    }

    void sayHello() {
        System.out.println("Hello, this car is " + this.merk);
    }
}
