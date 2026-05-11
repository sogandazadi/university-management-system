package Model;

public class Specialized extends Course {
    private static final int unit = 3;
    //private static final String typee = "Specialized";
    //Type type;


    public Specialized(String courseCode, String courseName) {
        super(courseCode, courseName);
        this.type=Type.Specialized;
     }

    public Specialized() {

    }

    @Override
    public String toString() {
        return "OptionalCourse{" +
                "courseType='" + Type.Specialized + '\'' +
                ", NumberOfUnits=" + unit +
                '}';
    }
}
