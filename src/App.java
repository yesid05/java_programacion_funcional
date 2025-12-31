import java.util.Optional;
import java.util.stream.Stream;

public class App {

    public static void main(String[] args) throws Exception {

        Stream<String> courses = Stream.of("Java","JavaScript","PHP","Python");

        //Stream<Integer> coursesLength = courses.map(course -> course.length());

        //Optional<Integer> courseMax = coursesLength.max((x,y) -> x - y);

        //System.out.println(""+courseMax.get());

        //Stream<String> coursesEmphasis = courses.map(course -> course + "!");

        //coursesEmphasis.forEach(System.out::println);

        Stream<String> coursesFind = courses.filter(course -> course.contains("J"));

        coursesFind.forEach(System.out::println);
    }

} 