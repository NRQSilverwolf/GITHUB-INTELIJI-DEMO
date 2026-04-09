import io.FileInputService;
import io.ReportGenerator;
import model.course;
import model.student;
import thread.GradeCalculatorTask;
import thread.Resource_Manager;
import thread.ThreadSafeGradeRepository;

import java.util.ArrayList;

public class Main {

  public static void main(String[] args) {
    try {
      // Creates course
      course course = new course("CS101", "Advanced Programming");

      // input files
      String[] filenames = {
              "data/students_1.txt",
              "data/students_2.txt",
              "data/students_3.txt"
      };

      // Read students from multiple files
      FileInputService fileInputService = new FileInputService();
      ArrayList<student> students = fileInputService.readMultipleFiles(filenames);

      // Add students to course
      for (student student : students) {
        course.addStudent(student);
      }

      // Process students using threads
      ThreadSafeGradeRepository repository = new ThreadSafeGradeRepository();
      ArrayList<Thread> gradeThreads = new ArrayList<>();

      for (student student : students) {
        GradeCalculatorTask task = new GradeCalculatorTask(student, repository);
        Thread thread = new Thread(task);
        gradeThreads.add(thread);
        thread.start();
      }

      // Wait for all processing threads to finish
      for (Thread thread : gradeThreads) {
        thread.join();
      }

      // Generate reports
      ReportGenerator reportGenerator = new ReportGenerator();
      reportGenerator.generateSummaryReport(course, "reports/summary_report.txt");
      reportGenerator.generateGradeDistribution(course, "reports/grade_distribution.txt");

      // Demonstrate deadlock prevention
      Resource_Manager resourceManager = new Resource_Manager();
      resourceManager.safeExecution();

      System.out.println("Project completed successfully.");
      System.out.println("Reports generated in the reports folder.");

    } catch (Exception e) {
      System.out.println("An error occurred: " + e.getMessage());
      e.printStackTrace(); // prints all the stacked trace of the errors (System.err)
    }
  }
}