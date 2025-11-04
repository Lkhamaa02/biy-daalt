package registration;

import java.io.*;
import java.util.*;

public class Registration {
    public ArrayList<Subject> subjectList = new ArrayList<>();
    public ArrayList<Major> majorList = new ArrayList<>();
    public ArrayList<Student> studentList = new ArrayList<>();

    // ---- Load Subjects ----
    public void loadSubjects(String fileName) {
        try (BufferedReader input = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = input.readLine()) != null) {
                String[] values = line.split("/");
                subjectList.add(new Subject(values[0], values[1], Float.parseFloat(values[2])));
            }
        } catch (Exception e) {
            System.out.println("Error loading subjects: " + e.getMessage());
        }
    }

    // ---- Load Majors ----
    public void loadMajors(String fileName) {
        try (BufferedReader input = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = input.readLine()) != null) {
                String[] values = line.split("/");
                majorList.add(new Major(values[0], values[1]));
            }
        } catch (Exception e) {
            System.out.println("Error loading majors: " + e.getMessage());
        }
    }

    // ---- Load Exams ----
    public void loadExams(String fileName) {
        try (BufferedReader input = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = input.readLine()) != null) {
                String[] values = line.split("/");
                String studentCode = values[0];
                String subjectCode = values[1];
                int score = Integer.parseInt(values[2]);

                Student student = findOrCreateStudent(studentCode);
                Subject subj = findSubject(subjectCode);
                if (subj != null) {
                    student.addLesson(new Lesson(subj, score));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading exams: " + e.getMessage());
        }
    }

    private Student findOrCreateStudent(String code) {
        for (Student s : studentList)
            if (s.code.equals(code))
                return s;
        Student s = new Student(code);
        studentList.add(s);
        return s;
    }

    private Subject findSubject(String code) {
        for (Subject s : subjectList)
            if (s.code.equals(code))
                return s;
        return null;
    }

    // ---- Display Functions ----
    public void showAllSubjects() {
        System.out.println("=== Хичээлүүд ===");
        for (Subject s : subjectList)
            System.out.println(s);
    }

    public void showAllMajors() {
        System.out.println("=== Мэргэжлүүд ===");
        for (Major m : majorList)
            System.out.println(m);
    }

    public void showAllStudents() {
        System.out.println("=== Оюутнууд ===");
        for (Student s : studentList)
            System.out.println(s);
    }

    public void showAverageGPA() {
        if (studentList.isEmpty()) return;
        float total = 0;
        for (Student s : studentList)
            total += s.getGPA();
        System.out.println("Нийт оюутны дундаж голч дүн: " + String.format("%.2f", total / studentList.size()));
    }

    public void showFailedStudents() {
        System.out.println("=== 3-аас дээш F-тэй оюутнууд ===");
        for (Student s : studentList)
            if (s.getFailCount() >= 3)
                System.out.println(s.code + " | Fail count: " + s.getFailCount());
    }
}
