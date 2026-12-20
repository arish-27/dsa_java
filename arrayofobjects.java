class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println(id + " " + name);
    }
}

public class arrayofobjects{
    public static void main(String[] args) {

        Student[] students = new Student[3];

        students[0] = new Student(101, "Arish");
        students[1] = new Student(102, "Rahul");
        students[2] = new Student(103, "Kumar");

        for (int i = 0; i < students.length; i++) {
            students[i].display();
        }
    }
}