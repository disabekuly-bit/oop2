package model;

public class Employee extends Human implements IStudy, IWork {

    private String job;
    private float salaryValue;
    public static int count = 0;

    public Employee(int age, String name, boolean hasKids,
                    String job, float salaryValue) {
        super(age, name, hasKids);
        this.job = job;
        this.salaryValue = salaryValue;
        count++;
    }

    @Override
    public void work() {
        System.out.println("Employee works as " + job);
    }

    @Override
    public float salary() {
        return salaryValue;
    }

    @Override
    public void study() {
        System.out.println("Employee studies after work");
    }

    @Override
    public int studyHours() {
        return 1;
    }

    @Override
    public String getRole() {
        return "Employee";
    }
}
