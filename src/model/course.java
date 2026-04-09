package model;

import exception.InvalidDataExeption;

import java.util.ArrayList;

// ATTRIBUTES
public class course {
    private String courseName;
    private String courseCode;
    ArrayList<student> students;

    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // CONSTRUCTOR (Exceptions in SETTERS)
    public course(String courseName, String courseCode ) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.students = new ArrayList<>();
    }
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

                                                // SETTERS
    public void setCourseCode(String courseCode) throws InvalidDataExeption {
        if (courseCode.isBlank()) {
            throw new InvalidDataExeption("Invalid course code");
        }
        this.courseCode = courseCode;

        // IS BLANK checks Strings for null and white spaces SO IS BEST
    }

    public void setStudents(ArrayList<student> students) {
        this.students = (students != null) ? students : new ArrayList<>();

    // ? means its true and this.Students=students , : means if False create new array list
    }


    public void setCourseName(String courseName) throws InvalidDataExeption {
        if (courseName.isBlank()) {
            throw new InvalidDataExeption("Invalid course name");

        }
        this.courseName = courseName;

    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

                                                     //GETTERS
    public String getCourseCode() {

        return courseCode;

    }
    public String getCourseName() {
        return courseName;
    }




    public ArrayList<student> getStudents() {
        return students;
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

//                                                        METHODS

    public void addStudent(student student) {
        if (student != null) {
            students.add(student);

        }
    }

    public double getClassAverage(){
if (students.isEmpty()){
    return 0;


}
double sum = 0;
for (student student : students) {
    sum +=student.calcAverage();
}


return sum/students.size();
    }
    public student TopStudent(){
        if (students.isEmpty()){
            return null;
        }
        student Topstudent = students.get(0);
        for (student student : students) {
            if (student.calcAverage()>Topstudent.calcAverage()){
                Topstudent = student;
            }
        }
        return Topstudent;
    }


    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

//                                                      REPORT
    // USED SB + APPEND aho PLZ Raise 7th marks

    public StringBuilder generateReport() {

        StringBuilder report = new StringBuilder();
        report.append("Course Name: " + courseName + "\n");
        report.append("Course Code: " + courseCode + "\n");
        report.append("Students: " + students.size() + "\n");
        report.append("Class Average: " + getClassAverage() + "\n");
        if (TopStudent() != null) {
            student topStudent = TopStudent();
            report.append("Top Student: " + topStudent.getName()+ "\n");
            report.append("His Average: " + topStudent.calcAverage()+ "\n");

        }
     else {
        report.append("Top Student: N/A\n");
    }
        report.append("\nStudent Details:\n");
        for (student student : students) {
            report.append(student).append("\n");
        }



    return report;
    }


// THE END





}