class Student {
    String name;
    int id;
    double marks;

    Student(String name, int id, double marks) {
        this.name = name;
        this.id = id;
        this.marks = marks;
    }


    void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Marks: " + marks);
        System.out.println("-------------------");
    }
}

public class Main {
    public static void main(String[] args) {


        Student[] students = new Student[3];


        students[0] = new Student("Sajjad", 101, 5.5);
        students[1] = new Student("Rahim", 102, 8.0);
        students[2] = new Student("Karim", 103, 2.3);

        // Display all students
        for (int i = 0; i < students.length; i++) {
            students[i].showInfo();
        }
    }
}
