import java.util.function.Supplier;

public class App {
    public static void main(String[] args) throws Exception {
        
        Supplier<Student> studentSupplier = () -> new Student(true);

        System.out.println("Student "+studentSupplier.get());

    }
}
