import java.util.function.Function;

public class App {
    public static void main(String[] args) throws Exception {
        
        Function<Integer, Integer> square = x -> x*x;

        System.out.println(square.apply(5));

    }
}
