package lab04;

public class main {
    
    public static void main(String[] args) {

        Person p1 = new Person("Kechel", "Novruz", "Male");
        Person p2 = new Person("Kosa", "Novruz", "Male");

        System.out.println(p1.toString());

        Teacher t1 = new Teacher(
                "Rashad",
                "Aliyev",
                "Male",
                "School of IT and Engineering",
                "Programming Principles II"
        );
    }
}
