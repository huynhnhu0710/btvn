package BTVN;

import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class StudentManager {

    private ArrayList<Student> studentList = new ArrayList<>();

    public void addStudent() {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();

        System.out.print("Enter Student ID: ");
        s.studentId = sc.nextLine().trim();

        System.out.print("Enter Full Name: ");
        s.fullName = sc.nextLine().trim();

        System.out.print("Enter Date of Birth (dd/MM/yyyy): ");
        String dobStr = sc.nextLine().trim();
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            s.dateOfBirth = sdf.parse(dobStr);
        } catch (ParseException e) {
            System.out.println(" Invalid date format. Set to today.");
            s.dateOfBirth = new Date();
        }

        System.out.print("Enter Major: ");
        s.major = sc.nextLine().trim();

        System.out.print("Enter GPA: ");
        try {
            s.gpa = Float.parseFloat(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println(" Invalid GPA. Set to 0.");
            s.gpa = 0;
        }

        studentList.add(s);
        System.out.println(" Student added successfully!\n");
    }

    public void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found.\n");
            return;
        }
        System.out.println("===== STUDENT LIST =====");
        for (Student s : studentList) {
            s.displayStudentInfo();
            System.out.println("-------------------------");
        }
    }

    public ArrayList<Student> findStudentByName(String name) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : studentList) {
            if (s.fullName != null && s.fullName.toLowerCase().contains(name.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }

    public void editStudentById(String id) {
        boolean found = false;
        for (Student s : studentList) {
            if (s.studentId.equalsIgnoreCase(id)) {
                s.editStudentById(id);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println(" Student not found.\n");
        }
    }

    public boolean deleteStudentById(String id) {
        Iterator<Student> it = studentList.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.studentId.equalsIgnoreCase(id)) {
                it.remove();
                System.out.println(" Student deleted successfully!\n");
                return true;
            }
        }
        System.out.println(" Student not found.\n");
        return false;
    }

    public void sortByName() {
        studentList.sort(Comparator.comparing(s -> s.fullName.toLowerCase()));
        System.out.println(" Sorted by name.\n");
    }

    public void sortByGpa() {
        studentList.sort((a, b) -> Float.compare(b.gpa, a.gpa));
        System.out.println(" Sorted by GPA.\n");
    }

    public void saveToFile(String fileName) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            for (Student s : studentList) {
                String dob = (s.dateOfBirth != null) ? sdf.format(s.dateOfBirth) : "";
                bw.write(s.studentId + ";" + s.fullName + ";" + dob + ";" + s.major + ";" + s.gpa);
                bw.newLine();
            }
            System.out.println("Saved to file successfully.\n");
        } catch (IOException e) {
            System.out.println(" Error saving file: " + e.getMessage());
        }
    }

    public void loadFromFile(String fileName) {
        studentList.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 5) {
                    Student s = new Student();
                    s.studentId = parts[0];
                    s.fullName = parts[1];
                    try {
                        s.dateOfBirth = sdf.parse(parts[2]);
                    } catch (ParseException e) {
                        s.dateOfBirth = new Date();
                    }
                    s.major = parts[3];
                    s.gpa = Float.parseFloat(parts[4]);
                    studentList.add(s);
                }
            }
            System.out.println(" Loaded from file successfully.\n");
        } catch (IOException e) {
            System.out.println(" Error reading file: " + e.getMessage());
        }
    }
}
