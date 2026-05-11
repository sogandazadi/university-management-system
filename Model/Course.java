package Model;

public class Course {
    protected String courseCode;
    protected String courseName;
    protected Type type;

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }


    public Course(String courseCode, String courseName) {
        this.courseCode = courseCode;
        this.courseName = courseName;
    }

    public Course() {

    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;

    }
    @Override
    public String toString() {
        return "Course{" +
                "CourseCode=" + courseCode +
                ", CourseName='" + courseName + '\'' +
                '}';
    }
}

