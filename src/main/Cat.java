package main;

public class Cat {
    private String name;
    private int age;
    private Cat catPal;

    public Cat(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void makeFriendsWith(Cat otherCat) {
        catPal = otherCat;
    }

    public String toString() {
        return name + " (age: " + age + ")";
    }

}