import java.util.function.BiFunction;

public class App {
    public static void main(String[] args) throws Exception {
        
        BiFunction<Integer, Integer, Integer> multiply = (x,y) -> x * y;

        System.out.println(multiply.apply(5, 2));

    }
}
