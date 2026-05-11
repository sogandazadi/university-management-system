package Model;

public class Teacher extends Person{
    public String TeacherCode;

    public Teacher(String name, String lastName, String nationalCode, String teacherCode) {
        super(name, lastName, nationalCode);
        TeacherCode = teacherCode;
    }
    public Teacher(){

    }

    public String getTeacherCode() {
        return TeacherCode;
    }

    public void setTeacherCode(String teacherCode) {
        TeacherCode = teacherCode;
    }
    @Override
    public String toString() {
        return "Teacher{" +
                "teacherCode='" + TeacherCode + '\'' +
                '}';
    }
}
