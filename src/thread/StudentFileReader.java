package thread;

import exception.InvalidDataExeption;
import model.student;
import exception.InvalidGradeException;
import exception.FileProcessingException;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
// each object of this class = 1 thread, files may run simultaneously on diff threads
public class StudentFileReader extends Thread {

    private String filename;
    private ThreadSafeGradeRepository repository;

    public StudentFileReader(String filename, ThreadSafeGradeRepository repository) {
        this.filename = filename;
        this.repository = repository;// the shared storage betwween threads
    }

    @Override

    public void run() {   // this is what runs when we call thread.start();
        try {
            File file = new File(filename);
            Scanner scanner = new Scanner(file); // open file

            while (scanner.hasNextLine()) { // read line by line
                String line = scanner.nextLine();

                try {
                    student student = parseStudent(line); // converts the line in the txt to student
                    repository.addStudent(student); // saves the student in the shared storage (con)

                } catch (InvalidDataExeption | InvalidGradeException e) {
                    System.out.println("Error processing line: " + line);
                    System.out.println("Reason: " + e.getMessage());
                }
            }

            scanner.close();

        } catch (FileNotFoundException e) {
            throw new FileProcessingException("File not found: " + filename, e);
        }
    }


// the data is split into 3 equal parts,  id,name , grades and cannot be less. each part is read by using trim as a space between parts, then stored in the corresponding student object

    private student parseStudent(String line) throws InvalidDataExeption, InvalidGradeException {
        String[] parts = line.split(",");

        if (parts.length < 3) {
            throw new InvalidDataExeption("Invalid student data format.");
        }

        String studentId = parts[0].trim();
        String name = parts[1].trim();

        ArrayList<Double> grades = new ArrayList<>();

        for (int i = 2; i < parts.length; i++) {
            double grade = Double.parseDouble(parts[i].trim());

            if (grade < 0 || grade > 100) {
                throw new InvalidGradeException("Grade must be between 0 and 100.");
            }

            grades.add(grade);
        }

        return new student(studentId, name, grades);
    }
}