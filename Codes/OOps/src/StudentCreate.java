import java.util.ArrayList;
import java.util.List;

public class StudentCreate {
    public List<Student> getStudentList() {
        List<Student> list = new ArrayList<>();
        list.add(new Student(101, "Aarav", 19, 88));
        list.add(new Student(102, "Priya", 21, 95));
        list.add(new Student(103, "Rohan", 20, 74));
        list.add(new Student(104, "Ananya", 22, 91));
        list.add(new Student(105, "Kabir", 19, 82));
        return list;
    }
}