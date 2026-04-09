package processor;
import  java.util.ArrayList;
import exception.InvalidGradeException;
public abstract class  GradeProcessor {
    public abstract void processGrades(ArrayList<Double> grades) throws InvalidGradeException;






    public void validateGrades(ArrayList<Double> grades) throws InvalidGradeException {

        if (grades.isEmpty()) {
            throw new InvalidGradeException("grade list cannot be null");
        }
        for (Double grade : grades) {
            if (grade < 0 || grade > 100) {
                throw new InvalidGradeException("Grade not in system" + grade);
            }
        }
    }






}

