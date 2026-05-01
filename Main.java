import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Main {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        loadFromFile();

        do {
            System.out.println("\n===== JAVA STUDENT MANAGEMENT SYSTEM =====1");
            System.out.println("Total Students in System: " + students.size());
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Exit");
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
                    searchStudentByName();
                    break;
                case 5:
                    updateStudent();
                    break;
                case 6:
                    deleteStudent();
                    break;
                case 7:
                    System.out.println("Thank you for using Student Management System!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);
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
saveToFile();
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

public static void searchStudentByName() {
    input.nextLine();
    System.out.print("Enter Student Name to Search: ");
    String name = input.nextLine();

    boolean found = false;

    for (Student s : students) {
        if (s.getName().equalsIgnoreCase(name)) {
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

            saveToFile();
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

            saveToFile();
            
            break;
        }
    }

    if (!found) {
        System.out.println("Student Not Found.");
    }
}

public static void saveToFile() {
    try {
        FileWriter writer = new FileWriter("students.txt");

        for (Student s : students) {
            writer.write(s.getId() + "," + s.getName() + "," + s.getAge() + "," + s.getCourse() + "\n");
        }

        writer.close();
    } catch (Exception e) {
        System.out.println("Error saving file.");
    }
}

public static void loadFromFile() {
    try {
        File file = new File("students.txt");

        if (!file.exists()) {
            return;
        }

        Scanner fileReader = new Scanner(file);

        while (fileReader.hasNextLine()) {
            String line = fileReader.nextLine();
            String[] data = line.split(",");

            int id = Integer.parseInt(data[0]);
            String name = data[1];
            int age = Integer.parseInt(data[2]);
            String course = data[3];

            students.add(new Student(id, name, age, course));
        }

        fileReader.close();
    } catch (Exception e) {
        System.out.println("Error loading file.");
    }
}

}

