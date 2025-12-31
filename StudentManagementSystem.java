import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    String technology;

    Student(int id, String name, String technology) {
        this.id = id;
        this.name = name;
        this.technology = technology;
    }
}

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n1. Add");
            System.out.println("2. View");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 5);
    }

    // CREATE
    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Technology: ");
        String technology = sc.nextLine();

        students.add(new Student(id, name, technology));
        System.out.println("Record Added");
    }

    // READ
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No Records Found");
            return;
        }

        for (Student s : students) {
            System.out.println(
                "ID: " + s.id +
                ", Name: " + s.name +
                ", Technology: " + s.technology
            );
        }
    }

    // UPDATE
    static void updateStudent() {
        System.out.print("Enter ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.id == id) {
                System.out.print("Enter New Technology: ");
                s.technology = sc.nextLine();
                System.out.println("Record Updated");
                return;
            }
        }
        System.out.println("Record Not Found");
    }

    // DELETE
    static void deleteStudent() {
        System.out.print("Enter ID to Delete: ");
        int id = sc.nextInt();

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).id == id) {
                students.remove(i);
                System.out.println("Record Deleted");
                return;
            }
        }
        System.out.println("Record Not Found");
    }
}
