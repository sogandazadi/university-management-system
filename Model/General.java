package Model;

public class General extends Course {
    //public static final String type = "General";
    //Type type;
    public static final int unit = 2;

    public General(String courseCode, String courseName) {
        super(courseCode, courseName);
        this.type=Type.General;
    }

    public General() {

    }

    @Override
    public String toString() {
        return "OptionalCourse{" +
                "courseType='" + Type.General + '\'' +
                ", NumberOfUnits=" + unit +
                '}';
    }
}
