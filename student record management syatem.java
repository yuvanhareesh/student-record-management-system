import java.util.*;

class Student {
    int id;
    String name;
    int age;

    Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}

public class Main {

    static ArrayList<Student> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add student
    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        list.add(new Student(id, name, age));
        System.out.println("Student Added!\n");
    }

    // View students
    static void viewStudents() {
        if (list.isEmpty()) {
            System.out.println("No students found\n");
            return;
        }

        for (Student s : list) {
            System.out.println(s.id + " " + s.name + " " + s.age);
        }
        System.out.println();
    }

    // Search student
    static void searchStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (Student s : list) {
            if (s.id == id) {
                System.out.println("Found: " + s.name + " " + s.age + "\n");
                return;
            }
        }

        System.out.println("Student not found\n");
    }

    // Delete student
    static void deleteStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (Student s : list) {
            if (s.id == id) {
                list.remove(s);
                System.out.println("Deleted\n");
                return;
            }
        }

        System.out.println("Student not found\n");
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("1.Add 2.View 3.Search 4.Delete 5.Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4: deleteStudent(); break;
                case 5: return;
                default: System.out.println("Invalid choice\n");
            }
        }
    }
}
