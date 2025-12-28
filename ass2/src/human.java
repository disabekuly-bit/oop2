package model;

public abstract class Human {

    protected int age;
    protected String name;
    protected boolean hasKids;

    public Human(int age, String name, boolean hasKids) {
        this.age = age;
        this.name = name;
        this.hasKids = hasKids;
    }

    public void introduce() {
        System.out.println("Name: " + name + ", age: " + age);
    }

    public abstract String getRole();
}
