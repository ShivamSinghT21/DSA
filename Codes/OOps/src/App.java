import java.util.List;

public class App {
    public static void main(String[] args) {
        StudentCreate creator = new StudentCreate();
        List<Student> studentList = creator.getStudentList();
        data ds = new data();
        ds.finder(studentList);
    }
}