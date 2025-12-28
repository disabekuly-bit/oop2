package model;

public final class Student extends Human implements IStudy {

    private String major;
    private float attendance;
    public final int id;

    public Student(int age, String name, boolean hasKids,
                   String major, float attendance, int id) {
        super(age, name, hasKids);
        this.major = major;
        this.attendance = attendance;
        this.id = id;
    }

    public String getMajor() {
        return major;
    }

    public float getAttendance() {
        return attendance;
    }

    @Override
    public void study() {
        System.out.println("Student studies " + major);
    }

    @Override
    public int studyHours() {
        return 3;
    }

    public final void showId() {
        System.out.println("Student id: " + id);
    }

    @Override
    public String getRole() {
        return "Student";
    }
}
