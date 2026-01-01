import java.util.List;
import java.util.stream.Stream;

public class App {

    public <T> Stream<T> addOperator(Stream<T> aStream){
        return aStream.peek(data -> System.out.println("Data "+data+"!"));
    }

    public static void main(String[] args) throws Exception {

        List<String> coursesList = List.of("Java","JavaScript","PHP","Python");

        Stream<String> coursesStream = coursesList.stream();

        //coursesStream
        //    .map(course -> course + "!")
        //    .filter(course -> course.contains("J"))
        //    .forEach(System.out::println);

        App app = new App();

        app.addOperator(
                coursesStream
                    .filter(course -> course.contains("J"))
            )
            .forEach(System.out::println);


    }

} 