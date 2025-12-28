import model.*;

public class Main {

    public static void main(String[] args) {

        Student s = new Student(19, "Aruzhan", false,
                "IT", 75f, 1001);

        Human h = new Employee(34, "Arman", true,
                "Manager", 250000);

        IStudy st = new Student(20, "Dana", false,
                "Math", 80f, 1002);

        IWork wk = new Employee(40, "Ivan", false,
                "Engineer", 300000);

        System.out.println("--- Student ---");
        s.introduce();
        System.out.println(s.getRole());
        s.study();
        System.out.println(s.studyHours());
        s.showId();

        System.out.println("--- Employee ---");
        h.introduce();
        System.out.println(h.getRole());

        System.out.println("--- Work ---");
        wk.work();
        System.out.println(wk.salary());

        System.out.println("--- Study ---");
        st.study();
        System.out.println(st.studyHours());

        System.out.println(Employee.count);
    }
}
