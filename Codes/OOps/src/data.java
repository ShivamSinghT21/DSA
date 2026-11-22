import java.util.List;

public class data {
    public void finder(List<Student> list) {
        for (Student s : list) {
            System.out.println("Student ID: " + s.getID());
        }
    }
}