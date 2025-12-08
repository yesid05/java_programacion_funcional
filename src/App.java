import java.util.function.Predicate;

public class App {
    public static void main(String[] args) throws Exception {
        
        Predicate<Integer> isOdd = x -> x % 2 == 1;

        System.out.println(isOdd.test(9));

    }
}
