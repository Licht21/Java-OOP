package Encapsulations;

class Person {
    private String name;
    private Integer age;

    void setName(String name) {
        this.name = name;
    }

    String getName() {
        return this.name;
    }

    void setAge(Integer age){
        this.age = age;
    }

    Integer getAge() {
        return this.age;
    }
}
