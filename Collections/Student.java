import java.util.*;
public class Student implements Comparable<Student> {
    private String name;
    private int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
        Student s = new Student("Nesa",25);
        Student s1 = new Student("Vijay",21);
        Student s2 = new Student("Mani",22);

        ArrayList<Student> list = new ArrayList<>();

        list.add(s);
        list.add(s1);
        list.add(s2);

        list.stream().sorted().forEach(System.out::println);

    }

    public int compareTo(Student s) {
        return this.age - s.age;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Student{");
        sb.append("name=").append(name);
        sb.append(", age=").append(age);
        sb.append('}');
        return sb.toString();
    }
}
