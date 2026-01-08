import java.util.stream.IntStream;

public class App {

    public static void main(String[] args) throws Exception {

        IntStream generateStream = IntStream.iterate(0, x -> x +1);

        generateStream
            .parallel()
            .limit(1000)
            .filter(x -> x % 2 == 0)
            .forEach(System.out::println);


    }

} 