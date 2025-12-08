import java.util.function.Consumer;

public class App {
    public static void main(String[] args) throws Exception {
        
        Consumer<Student> studentConsumer = student -> {
            if(student.isActive()){
                student.setScore(5.0);
                System.out.println("Active student "+student);
            }else{
                student.setScore(0.0);
                System.out.println("Inactive student "+student);
            }
        };

        studentConsumer.accept(new Student(true));

    }
}
