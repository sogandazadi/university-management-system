package Model;

public class PresentedCourse {
    public Section section;
    public Course course;
    public Teacher teacher;
    public String Capacity;

    public PresentedCourse(Section section, Course course, Teacher teacher, String capacity) {
        this.section = section;
        this.course = course;
        this.teacher = teacher;
        Capacity = capacity;
    }
    public PresentedCourse(){

    }

    public Section getSection() {
        return section;
    }

    public void setSection(Section section) {
        this.section = section;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public String getCapacity() {
        return Capacity;
    }

    public void setCapacity(String capacity) {Capacity = capacity;}

    @Override
    public String toString() {
        return "PresentedCourse{" +
                "Section=" + section +
                ", CourseName='" + course +
                ",TeacherName='" + teacher +
                ",Capacity ='" + Capacity +'\'' +
                '}';
    }
}
