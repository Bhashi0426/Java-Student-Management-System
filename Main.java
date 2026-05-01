import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("Total Students in System: " + students.size());
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            try {
    choice = input.nextInt();
} catch (Exception e) {
    System.out.println("Invalid Input! Please enter numbers only.");
    input.nextLine();
    choice = 0;
}

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.out.println("Thank you for using Student Management System!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }

    public static void addStudent() {
    System.out.print("Enter ID: ");
    int id = input.nextInt();
    input.nextLine();

    System.out.print("Enter Name: ");
    String name = input.nextLine();

    System.out.print("Enter Age: ");
    int age = input.nextInt();
    input.nextLine();

    System.out.print("Enter Course: ");
    String course = input.nextLine();

    for (Student s : students) {
    if (s.getId() == id) {
        System.out.println("Student ID already exists!");
        return;
    }
}

students.add(new Student(id, name, age, course));
System.out.println("Student Added Successfully!");
}


public static void viewStudents() {
    if (students.isEmpty()) {
        System.out.println("No Students Found.");
    } else {
        for (Student s : students) {
            s.displayStudent();
        }
    }
}


public static void searchStudent() {
    System.out.print("Enter Student ID to Search: ");
    int id = input.nextInt();

    boolean found = false;

    for (Student s : students) {
        if (s.getId() == id) {
            s.displayStudent();
            found = true;
        }
    }

    if (!found) {
        System.out.println("Student Not Found.");
    }
}



public static void updateStudent() {
    System.out.print("Enter Student ID to Update: ");
    int id = input.nextInt();
    input.nextLine();

    boolean found = false;

    for (Student s : students) {
        if (s.getId() == id) {
            System.out.print("Enter New Name: ");
            s.setName(input.nextLine());

            System.out.print("Enter New Age: ");
            s.setAge(input.nextInt());
            input.nextLine();

            System.out.print("Enter New Course: ");
            s.setCourse(input.nextLine());

            System.out.println("Student Updated Successfully!");
            found = true;
        }
    }

    if (!found) {
        System.out.println("Student Not Found.");
    }
}

public static void deleteStudent() {
    System.out.print("Enter Student ID to Delete: ");
    int id = input.nextInt();

    boolean found = false;

    for (int i = 0; i < students.size(); i++) {
        if (students.get(i).getId() == id) {
            students.remove(i);
            System.out.println("Student Deleted Successfully!");
            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Student Not Found.");
    }
}
}

