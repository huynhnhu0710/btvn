package BTVN;

import java.text.ParseException;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Student {

    public String studentId;
    public String fullName;
    public Date dateOfBirth;
    public String major;
    public float gpa;

    public void editStudentById(String editId) {
        Scanner sc = new Scanner(System.in);
        if (this.studentId.equalsIgnoreCase(editId)) {
            System.out.println(" EDIT STUDENT INFORMATION ");

            System.out.print("Enter Full Name: ");
            fullName = sc.nextLine().trim();

            System.out.print("Enter Date of Birth (dd/MM/yyyy): ");
            String dateOfBirthString = sc.nextLine().trim();
            if (!dateOfBirthString.isEmpty()) {
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    dateOfBirth = sdf.parse(dateOfBirthString);
                } catch (ParseException e) {
                    System.out.println(" Invalid date format. Date not changed.");
                }
            }

            System.out.print("Enter Major: ");
            major = sc.nextLine().trim();

            System.out.print("Enter GPA: ");
            try {
                gpa = Float.parseFloat(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(" Invalid GPA. Value not changed.");
            }

            System.out.println(" Student updated successfully!\n");
        }
    }

    public void displayStudentInfo() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String dob = (dateOfBirth != null) ? sdf.format(dateOfBirth) : "N/A";
        System.out.println("Student ID : " + studentId);
        System.out.println("Full Name  : " + fullName);
        System.out.println("Date of Birth : " + dob);
        System.out.println("Major      : " + major);
        System.out.println("GPA        : " + gpa);
    }
}
