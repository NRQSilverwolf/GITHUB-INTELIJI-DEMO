package model;
import exception.InvalidDataExeption;

import java.util.ArrayList;

public class student {
    private String name;
    private String studentID;
  ArrayList<Double> grades = new ArrayList<Double>();



  public student(String studentID,String name , ArrayList<Double> grades) {

      this.name = name;
      this.studentID = studentID;
      this.grades = (grades != null) ? grades : new ArrayList<>();;
  }

    public void setName(String name) throws InvalidDataExeption {

     if (name.isBlank()){

  throw new InvalidDataExeption("student name cannot be null");

     }

        this.name = name;
    }


    public String getName() {
        return name;
    }

    public String getStudentID() {
      return studentID;
    }
    public ArrayList<Double> getGrades() {
      return grades;

    }
    public void setGrades(ArrayList<Double> grades) {
        this.grades = (grades != null) ? grades : new ArrayList<>();
    }

    public void setStudentID(String studentID) throws InvalidDataExeption{
      if (studentID.isBlank()){
          throw new InvalidDataExeption("student ID cannot be null");
      }

      this.studentID = studentID;
    }



    public double calcAverage() {

      if  (grades.isEmpty()){
          return 0;

      }
      double sum = 0.0;
      for (double grade : grades){
          sum += grade;

      }
return  sum/grades.size();
    }

public String getLetterGrades(){
    double average = calcAverage();
    if (average >= 90) {
        return "A";
    } else if (average >= 80) {
        return "B";
    } else if (average >= 70) {
        return "C";
    } else if (average >= 60) {
        return "D";
    } else {
        return "F";
    }
}
    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentID + '\'' +
                ", name='" + name + '\'' +
                ", grades=" + grades +
                ", average=" + calcAverage() +
                ", letterGrade='" + getLetterGrades() + '\'' +
                '}';
    }












  }


