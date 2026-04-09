package processor;
// we  need to implement the static method in grade Processor otherwise wont work
import exception.InvalidGradeException;

import java.util.ArrayList;

public class GradeAnalyzer extends GradeProcessor {
// The attributes
    private double Highest_grade;
    private double Lowest_grade;
    private double Average_grade;
    private double standardDeviation;

    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

//the Constructor
    public GradeAnalyzer() {
        this.Highest_grade = 0.0;
        this.Lowest_grade = 0.0;
        this.Average_grade = 0.0;
        this.standardDeviation = 0.0;
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

// The Implementation Mentioned Above
    @Override
    public void processGrades(ArrayList<Double> grades) throws InvalidGradeException {
        validateGrades(grades);
        {
            Highest_grade = grades.get(0);
            Lowest_grade = grades.get(0);
            double sum = 0.0;
            // the loop basically uses the grades to find Max and Min (like the normal array) and sums all the grades
            for (Double grade  : grades) {
                if (grade > Highest_grade) {
                    Highest_grade = grade;
                }
                if (grade < Lowest_grade) {
                    Lowest_grade = grade;
                }
sum += grade;

            }
            Average_grade = sum / grades.size();

            // had to google how to use Standard Deviation :(

            double squreDiffSum = 0.0;
            for (Double grade  : grades) {
                squreDiffSum += Math.pow(grade - Average_grade, 2);

            }
            standardDeviation = Math.sqrt(squreDiffSum / grades.size());


        }

        }
        //////////////////////////////////////////////////////////////////////////////////////////////////////////////


// GETTERS for the Private Attributes


    public double getHighestGrade() {
        return Highest_grade;

    }
    public double getLowestGrade() {
        return Lowest_grade;
    }
    public double getAverageGrade() {
            return  Average_grade;
    }
    public double getStandardDeviation() {
        return standardDeviation;
    }
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override

    public String toString() {
        return "GradeAnalyzer{" +
                "highestGrade=" + Highest_grade +
                ", lowestGrade=" + Lowest_grade +
                ", averageGrade=" + Average_grade +
                ", standardDeviation=" + standardDeviation +
                '}';
    }

}