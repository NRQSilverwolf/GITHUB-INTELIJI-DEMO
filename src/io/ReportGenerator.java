package io;

import model.course;
import model.student;

import java.io.FileWriter; // write to files (duh)
import java.io.IOException; // catch file writing errors
import java.io.PrintWriter; // write lines easier cuz why not

public class ReportGenerator {

    public void generateSummaryReport(course course, String outputFile) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {
            //new FileWriter(outputFile)
            //opens the output file for writing

            //new PrintWriter()
            //lets us write lines like

            writer.println("===== COURSE SUMMARY REPORT =====");
            writer.println("Course Code: " + course.getCourseCode());
            writer.println("Course Name: " + course.getCourseName());
            writer.println("Total Students: " + course.getStudents().size());
            writer.println("Class Average: " + String.format("%.2f", course.getClassAverage()));

            student topStudent = course.TopStudent();
            if (topStudent != null) {
                writer.println("Top Student: " + topStudent.getName() +
                        " (" + String.format("%.2f", topStudent.calcAverage()) + ")");
            } else {
                writer.println("Top Student: N/A");
            }

            writer.println();
            writer.println("===== STUDENT DETAILS =====");
            for (student student : course.getStudents()) {
                writer.println(student);
            }

        } catch (IOException e) { // logs erros instead of shutting down
            generateErrorLog("Error generating summary report: " + e.getMessage(), "reports/error_log.txt");
        }
    }

    public void generateGradeDistribution(course course, String outputFile) {
        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countF = 0;

        for (student student : course.getStudents()) {
            String letter = student.getLetterGrades();

            switch (letter) {
                case "A":
                    countA++;
                    break;
                case "B":
                    countB++;
                    break;
                case "C":
                    countC++;
                    break;
                case "D":
                    countD++;
                    break;
                default:
                    countF++;
                    break;
            }
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) { // creates Histogram
            writer.println("===== GRADE DISTRIBUTION =====");
            writer.println("A: " + "*".repeat(countA));
            writer.println("B: " + "*".repeat(countB));
            writer.println("C: " + "*".repeat(countC));
            writer.println("D: " + "*".repeat(countD));
            writer.println("F: " + "*".repeat(countF));

        } catch (IOException e) {
            generateErrorLog("Error generating grade distribution: " + e.getMessage(), "reports/error_log.txt");
        }
    }

    public void generateErrorLog(String errorMessage, String logFile) { // write errors to a log file
        try (PrintWriter writer = new PrintWriter(new FileWriter(logFile, true))) {
            writer.println(errorMessage);
        } catch (IOException e) {
            System.out.println("Failed to write error log: " + e.getMessage());
        }
    }
}