package Model;

import java.util.ArrayList;

public class SelectUnit {
    private  PresentedCourse presentedCourse;
    private String grade;
    private String rank;
    private String average;

    public PresentedCourse getPresentedCourse() {
        return presentedCourse;
    }

    public void setPresentedCourse(PresentedCourse presentedCourse) {
        this.presentedCourse = presentedCourse;
    }

    public SelectUnit(PresentedCourse presentedCourse,String grade, String rank, String average) {
        this.presentedCourse=presentedCourse;
        this.grade=grade;
        this.rank = rank;
        this.average = average;
    }
    public SelectUnit(PresentedCourse presentedCourse){
        this.presentedCourse=presentedCourse;

    }
    public SelectUnit(){

    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public String getAverage() {
        return average;
    }

    public void setAverage(String average) {
        this.average = average;
    }
}
