package thread;

import model.student;

//THIS CLASS IS NOT A THREAD , IT IS MERELY A PROCESS THAT CAN BE EXECUTED
// we do this(implement Runnable, override run) to separate the task from the thread
//run later like this
// Thread t = new Thread(new GradeCalculatorTask(student, repository));
//t.start();


//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////



//ATTRIBUTES



public class GradeCalculatorTask implements Runnable {
    private student student; // needs 1 student to process
    private ThreadSafeGradeRepository repository; // shared repository



//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

//CONSTRUCTOR
    public GradeCalculatorTask(student student, ThreadSafeGradeRepository repository) {
        this.student = student;
        this.repository = repository;
    }

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


//METHODS
// 1 METHOD 2 RULE THEM ALL
    @Override
    public void run() {
        if (student != null) { // null check (انا زهقت)
            double average = student.calcAverage();
            String letterGrade = student.getLetterGrades();

            System.out.println(
                    "Processed Student: " + student.getName() +
                            " | Average: " + String.format("%.2f", average) +
                            " | Letter Grade: " + letterGrade
            );
            // EX: Processed Student: Ahmed Mohamed | Average: 86.25 | Letter Grade: B

            repository.addStudent(student);
        }
    }
}