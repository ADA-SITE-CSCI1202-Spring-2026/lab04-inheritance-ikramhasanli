package lab04;

import java.util.Objects;

public class Person {
    String firstName;
    String lastName;
    String gender;

    public Person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", gender='" + gender + '\'' +
                '}';
    }

    public boolean equals(Person p) {
        if (p == null || getClass() != p.getClass()) return false;
        Person person = (Person) p;
        return Objects.equals(firstName, person.firstName) && Objects.equals(lastName, person.lastName) && Objects.equals(gender, person.gender);
    }
}

class Teacher extends Person {

    String department;
    String courses;

    public Teacher(String firstName, String lastName, String gender,
                   String department, String courses) {
        super(firstName, lastName, gender);
        this.department= department;
        this.courses = courses;
    }


    public String getDepartment() {
        return department;
    }

    public String getCourses() {
        return courses;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setCourses(String courses) {
        this.courses = courses;
    }

    public String toString() {
        return "Teacher{" +
                "department='" + department + '\'' +
                ", courses='" + courses + '\'' +
                '}';
    }

    public boolean equals(Teacher t) {
        if (t == null || getClass() != t.getClass()) return false;
        if (!super.equals(t)) return false;
        Teacher teacher = (Teacher) t;
        return Objects.equals(department, teacher.department) && Objects.equals(courses, teacher.courses);
    }

    @Override
    public int hashCode() {
        return Objects.hash(department, courses);
    }
}

class Student extends Person {
    Integer studentId;

    public Student(String firstName, String lastName, String gender,
                   Integer StudentId) {
        super(firstName, lastName, gender);
        this.studentId = studentId;
    }

    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                '}';
    }

    public boolean equals(Student s) {
        if (s == null || getClass() != s.getClass()) return false;
        if (!super.equals(s)) return false;
        Student student = (Student) s;
        return Objects.equals(studentId, student.studentId);
    }
}

class PhdStudent extends Student {
    String department;
    String courses;

    public PhdStudent(String firstName, String lastName, String gender, Integer StudentId, String department, String courses) {
        super(firstName, lastName, gender, StudentId);
        this.department = department;
        this.courses = courses;
    }

    public String getDepartment() {
        return department;
    }

    public String getCourses() {
        return courses;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setCourses(String courses) {
        this.courses = courses;
    }

    public String toString() {
        return "PhdStudent{" +
                "department='" + department + '\'' +
                ", courses='" + courses + '\'' +
                '}';
    }

    public boolean equals(PhdStudent pStud) {
        if (pStud == null || getClass() != pStud.getClass()) return false;
        if (!super.equals(pStud)) return false;
        PhdStudent that = (PhdStudent) pStud;
        return Objects.equals(department, that.department) && Objects.equals(courses, that.courses);
    }
}

