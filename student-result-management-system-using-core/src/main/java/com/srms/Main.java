package com.srms;

import com.srms.dao.ResultDAO;
import com.srms.dao.StudentDAO;
import com.srms.exception.SRMSException;
import com.srms.model.Result;
import com.srms.model.Student;
import com.srms.service.ReportService;
import com.srms.util.InputUtil;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private final StudentDAO studentDAO = new StudentDAO();
    private final ResultDAO resultDAO = new ResultDAO();
    private final ReportService reportService = new ReportService();
    private final InputUtil input;

    public Main(InputUtil input) {
        this.input = input;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new Main(new InputUtil(scanner)).start();
        }
    }

    private void start() {
        while (true) {
            printMenu();
            int choice = input.readInt("Enter choice: ", 0, 13);
            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewStudent();
                    case 3 -> updateStudent();
                    case 4 -> deleteStudent();
                    case 5 -> searchStudent();
                    case 6 -> enterMarks();
                    case 7 -> viewMarksheet();
                    case 8 -> viewAllStudents();
                    case 9 -> viewAllResults();
                    case 10 -> topperList();
                    case 11 -> exportStudentReport();
                    case 12 -> exportResultReport();
                    case 13 -> printGradeRules();
                    case 0 -> {
                        System.out.println("Thank you for using Student Result Management System.");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (SRMSException e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("==============================================");
        System.out.println(" Student Result Management System");
        System.out.println("==============================================");
        System.out.println("1. Add Student");
        System.out.println("2. View Student");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Search Student");
        System.out.println("6. Enter Marks");
        System.out.println("7. View Marksheet");
        System.out.println("8. View All Students");
        System.out.println("9. View All Results");
        System.out.println("10. Topper List");
        System.out.println("11. Export Student Report");
        System.out.println("12. Export Result Report");
        System.out.println("13. Grade Rules");
        System.out.println("0. Exit");
    }

    private void addStudent() throws SRMSException {
        Student student = readStudentDetails(0);
        studentDAO.addStudent(student);
        System.out.println("Student added successfully.");
    }

    private void viewStudent() throws SRMSException {
        int id = input.readInt("Enter student ID: ", 1, Integer.MAX_VALUE);
        Optional<Student> student = studentDAO.findById(id);
        student.ifPresentOrElse(this::printSingleStudent, () -> System.out.println("Student not found."));
    }

    private void updateStudent() throws SRMSException {
        int id = input.readInt("Enter student ID to update: ", 1, Integer.MAX_VALUE);
        if (studentDAO.findById(id).isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        Student student = readStudentDetails(id);
        if (studentDAO.updateStudent(student)) {
            System.out.println("Student updated successfully.");
        }
    }

    private void deleteStudent() throws SRMSException {
        int id = input.readInt("Enter student ID to delete: ", 1, Integer.MAX_VALUE);
        if (studentDAO.deleteStudent(id)) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private void searchStudent() throws SRMSException {
        String keyword = input.readRequiredString("Enter roll no, name, or course: ");
        printStudents(studentDAO.search(keyword));
    }

    private void enterMarks() throws SRMSException {
        String rollNo = input.readRequiredString("Enter student roll no: ");
        Optional<Student> student = studentDAO.findByRollNo(rollNo);
        if (student.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }

        int subject1 = input.readInt("Subject 1 marks: ", 0, 100);
        int subject2 = input.readInt("Subject 2 marks: ", 0, 100);
        int subject3 = input.readInt("Subject 3 marks: ", 0, 100);
        int subject4 = input.readInt("Subject 4 marks: ", 0, 100);
        int subject5 = input.readInt("Subject 5 marks: ", 0, 100);

        Result result = new Result(student.get().getId(), subject1, subject2, subject3, subject4, subject5);
        resultDAO.saveOrUpdate(result);
        System.out.printf("Result saved. Total: %d, Percentage: %.2f, Grade: %s%n",
                result.getTotal(), result.getPercentage(), result.getGrade());
    }

    private void viewMarksheet() throws SRMSException {
        String rollNo = input.readRequiredString("Enter student roll no: ");
        Optional<Student> student = studentDAO.findByRollNo(rollNo);
        if (student.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        Optional<Result> result = resultDAO.findByStudentId(student.get().getId());
        if (result.isEmpty()) {
            System.out.println("Result not entered yet.");
            return;
        }
        printMarksheet(student.get(), result.get());
    }

    private void viewAllStudents() throws SRMSException {
        printStudents(studentDAO.findAll());
    }

    private void viewAllResults() throws SRMSException {
        printResults(resultDAO.findAll());
    }

    private void topperList() throws SRMSException {
        List<Result> toppers = resultDAO.toppers();
        if (toppers.isEmpty()) {
            System.out.println("No results available.");
            return;
        }
        System.out.println("Topper List");
        printResults(toppers);
    }

    private void exportStudentReport() throws SRMSException {
        Path path = reportService.exportStudents(studentDAO.findAll());
        System.out.println("Student report exported to " + path.toAbsolutePath());
    }

    private void exportResultReport() throws SRMSException {
        Path path = reportService.exportResults(resultDAO.findAll());
        System.out.println("Result report exported to " + path.toAbsolutePath());
    }

    private Student readStudentDetails(int id) {
        Student student = new Student();
        student.setId(id);
        student.setRollNo(input.readRequiredString("Roll no: "));
        student.setName(input.readRequiredString("Name: "));
        student.setCourse(input.readRequiredString("Course: "));
        student.setSemester(input.readInt("Semester: ", 1, 12));
        student.setEmail(input.readOptionalString("Email (optional): "));
        student.setPhone(input.readOptionalString("Phone (optional): "));
        return student;
    }

    private void printSingleStudent(Student student) {
        printStudents(List.of(student));
    }

    private void printStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.printf("%-5s %-12s %-22s %-12s %-8s %-24s %-14s%n",
                "ID", "Roll No", "Name", "Course", "Sem", "Email", "Phone");
        students.forEach(System.out::println);
    }

    private void printResults(List<Result> results) {
        if (results.isEmpty()) {
            System.out.println("No results found.");
            return;
        }
        System.out.printf("%-12s %-22s %-5s %-5s %-5s %-5s %-5s %-7s %-10s %-5s%n",
                "Roll No", "Name", "S1", "S2", "S3", "S4", "S5", "Total", "Percent", "Grade");
        results.forEach(System.out::println);
    }

    private void printMarksheet(Student student, Result result) {
        System.out.println("--------------- MARKSHEET ---------------");
        System.out.println("Roll No : " + student.getRollNo());
        System.out.println("Name    : " + student.getName());
        System.out.println("Course  : " + student.getCourse());
        System.out.println("Semester: " + student.getSemester());
        System.out.println("-----------------------------------------");
        System.out.println("Subject 1: " + result.getSubject1());
        System.out.println("Subject 2: " + result.getSubject2());
        System.out.println("Subject 3: " + result.getSubject3());
        System.out.println("Subject 4: " + result.getSubject4());
        System.out.println("Subject 5: " + result.getSubject5());
        System.out.println("-----------------------------------------");
        System.out.println("Total     : " + result.getTotal());
        System.out.printf("Percentage: %.2f%n", result.getPercentage());
        System.out.println("Grade     : " + result.getGrade());
    }

    private void printGradeRules() {
        System.out.println("A+ : 90 - 100");
        System.out.println("A  : 80 - 89.99");
        System.out.println("B  : 70 - 79.99");
        System.out.println("C  : 60 - 69.99");
        System.out.println("D  : 50 - 59.99");
        System.out.println("F  : Below 50");
    }
}
