import java.util.function.Predicate;

public class App {
    public static void main(String[] args) throws Exception {
        
        Predicate<Student> isApproved = student -> student.getScore() >= 3.0;

        System.out.println(isApproved.test(new Student(4.0)));

    }
}
