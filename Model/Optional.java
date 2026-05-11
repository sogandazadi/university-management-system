package Model;

public class Optional extends Course{
    //public static final String type = "Optional";
    //Type type;
    private static final int unit = 1;

    public Optional(String courseCode, String courseName) {
        super(courseCode, courseName);
        this.type=Type.Optional;
    }

    public Optional() {
        super();
    }


    @Override
    public String toString() {
        return "OptionalCourse{" +
                "courseType='" + Type.Optional + '\'' +
                ", NumberOfUnits=" + unit +
                '}';
    }
}