package BTVN;

import java.util.*;

public class Processor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        int choice;

        do {
            System.out.println(" STUDENT MANAGEMENT SYSTEM ");
            System.out.println("1. Add new student");
            System.out.println("2. Display all students");
            System.out.println("3. Find student by name");
            System.out.println("4. Edit student by ID");
            System.out.println("5. Delete student by ID");
            System.out.println("6. Sort students by name");
            System.out.println("7. Sort students by GPA");
            System.out.println("8. Save to file");
            System.out.println("9. Load from file");
            System.out.println("0. Exit");
            System.out.print("➡ Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input! Please enter a number: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    manager.addStudent();
                    break;

                case 2:
                    manager.displayAllStudents();
                    break;

                case 3:
                    System.out.print("Enter name to search: ");
                    String name = sc.nextLine().trim();
                    var foundList = manager.findStudentByName(name);
                    if (foundList.isEmpty()) {
                        System.out.println(" No student found.\n");
                    } else {
                        System.out.println("SEARCH RESULT ");
                        for (Student s : foundList) {
                            s.displayStudentInfo();
                            System.out.println(" ");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID to edit: ");
                    String editId = sc.nextLine().trim();
                    manager.editStudentById(editId);
                    break;

                case 5:
                    System.out.print("Enter Student ID to delete: ");
                    String deleteId = sc.nextLine().trim();
                    manager.deleteStudentById(deleteId);
                    break;

                case 6:
                    manager.sortByName();
                    break;

                case 7:
                    manager.sortByGpa();
                    break;

                case 8:
                    System.out.print("Enter file name to save (e.g., students.txt): ");
                    String saveFile = sc.nextLine().trim();
                    manager.saveToFile(saveFile);
                    break;

                case 9:
                    System.out.print("Enter file name to load (e.g., students.txt): ");
                    String loadFile = sc.nextLine().trim();
                    manager.loadFromFile(loadFile);
                    break;

                case 0:
                    System.out.println(" Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println(" Invalid choice! Please try again.\n");
            }

        } while (choice != 0);

        sc.close();
    }
}
