package Model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ReedFile {

    public static  ArrayList<PresentedCourse> presentedCourseArray = new ArrayList<>();
    public static ArrayList<SelectUnit> studentSelectUnit = new ArrayList<SelectUnit>();
    public static Student studentLogin = new Student("", "", "", "");
    public static Teacher teacherLogin = new Teacher("", "", "", "");
    // public static EditStudent editStudent = new EditStudent();
    //public static EditTeacher editTeacher = new EditTeacher();
    public static ArrayList<Student> studentArrayList = new ArrayList<>();
    public static ArrayList<Teacher> teacherArrayList = new ArrayList<>();
    public static ArrayList<Course> courseArrayList = new ArrayList<>();
    public static ArrayList<Section> sectionArrayList = new ArrayList<>();

    public ReedFile() {
    }

    public static void readStudentFromFile() throws IOException {

        FileReader fileReader = new FileReader("E:\\finalproject\\src\\students.txt");
        BufferedReader bufferedReader = new BufferedReader(fileReader);
        String str;
        while ((str = bufferedReader.readLine()) != null) {

            String[] tmp = str.split(" ");
            Student student = new Student(tmp[0], tmp[1], tmp[2], tmp[3]);
            studentArrayList.add(student);
        }

        bufferedReader.close();
        fileReader.close();
    }

    public static void readTeacherFromFile() throws IOException {
        FileReader fileReader1 = new FileReader("E:\\finalproject\\src\\teachers.txt");
        BufferedReader bufferedReader1 = new BufferedReader(fileReader1);
        String str1;
        while ((str1 = bufferedReader1.readLine()) != null) {

            String[] tmp = str1.split(" ");
            Teacher teacher = new Teacher(tmp[0], tmp[1], tmp[2], tmp[3]);
            teacherArrayList.add(teacher);
        }

        bufferedReader1.close();
        fileReader1.close();
    }

    public static void readSectionFromFile() throws IOException {
        FileReader fileReader1 = new FileReader("E:\\finalproject\\src\\sections.txt");
        BufferedReader bufferedReader1 = new BufferedReader(fileReader1);
        String str1;
        while ((str1 = bufferedReader1.readLine()) != null) {
            String[] tmp = str1.split(" ");
            Days d=null;

            switch (tmp[0]) {
                case "Monday":
                    d = Days.Monday;
                    break;
                case "Tuesday":
                    d = Days.Tuesday;
                    break;
                case "Wednesday":
                    d = Days.Wednesday;
                    break;
                case "Saturday":
                    d = Days.Saturday;
                    break;
                case "Sunday":
                    d = Days.Sunday;
                    break;
            }
            ;
            Section section = new Section(d, tmp[1]);
            sectionArrayList.add(section);
        }

        bufferedReader1.close();
        fileReader1.close();

    }
    public static void readCourseFromFile() throws IOException {
        FileReader fileReader1 = new FileReader("E:\\finalproject\\src\\courses.txt");
        BufferedReader bufferedReader1 = new BufferedReader(fileReader1);
        String str1;
        while ((str1 = bufferedReader1.readLine()) != null) {
            String[] tmp = str1.split(" ");
            Course course;

            switch (tmp[2]) {
                case "Specialized":
                    course = new Specialized(tmp[0],tmp[1]);
                    break;
                case "General":
                    course = new General(tmp[0],tmp[1]);
                    break;
                default:
                    course = new Optional(tmp[0],tmp[1]);
                    break;
            }
            ;
            courseArrayList.add(course);
        }

        bufferedReader1.close();
        fileReader1.close();

    }
    public static void readPresentedCourseFromFile() throws IOException{

    FileReader fileReader1 = new FileReader("E:\\finalproject\\src\\presentedCourse.txt");
    BufferedReader bufferedReader1 = new BufferedReader(fileReader1);
    String str1;
        while ((str1 = bufferedReader1.readLine()) != null) {

        String[] tmp = str1.split(" ");

        PresentedCourse presentedCourse = new PresentedCourse(new Section(), new Course(), new Teacher(), tmp[3]);
        presentedCourseArray.add(presentedCourse);
    }

        bufferedReader1.close();
        fileReader1.close();
     }

    /*public static void readStudentUnitSelectionFromFile() throws IOException{

        FileReader fileReader1 = new FileReader("E:\\finalproject\\src\\studentUnitSelection.txt");
        BufferedReader bufferedReader1 = new BufferedReader(fileReader1);
        String str1;
        while ((str1 = bufferedReader1.readLine()) != null) {

            String[] tmp = str1.split(" ");

            SelectUnit selectUnit = new SelectUnit(new PresentedCourse(),(tmp[1]),(tmp[2]),(tmp[3]));
            studentSelectUnit.add(selectUnit);
        }

        bufferedReader1.close();
        fileReader1.close();
    }*/



}
