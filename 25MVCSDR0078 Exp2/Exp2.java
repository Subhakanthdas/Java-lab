class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("-------------------");
    }
}

public class Exp2 {
    public static void main(String[] args) {

        Student s1 = new Student(380, "Harsha");
        Student s2 = new Student(075, "Shiva");
        Student s3 = new Student(788, "Rajesh");

        s1.display();
        s2.display();
        s3.display();
    }
}