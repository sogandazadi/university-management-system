package Model;

import javafx.scene.control.TextField;

public class Student extends Person{
    private String studentNumber;
    private SelectUnit selectUnit;
    private String grade;

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public Student(String name, String lastName, String nationalCode, String studentNumber) {
        super(name, lastName, nationalCode);
        this.studentNumber = studentNumber;
        this.selectUnit = new SelectUnit();
    }
    public Student(){

    }

    public SelectUnit getSelectUnit() {
        return this.selectUnit;
    }

    public void setSelectUnit(SelectUnit selectUnit) {
        this.selectUnit = selectUnit;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }
    @Override
    public String toString() {
        return "Student{" +
                "studentNumber='" + studentNumber + '\'' +
                '}';
    }
}
