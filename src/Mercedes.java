class Mercedes extends Car{

    Mercedes(String merk,String category) {
        super(merk,category);
    }

    void sayHello() {
        super.sayHello();
        System.out.println(super.merk);
        System.out.println("Hello, this car is mercedes");
    }
}
