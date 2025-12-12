import java.util.function.BinaryOperator;

public class App {
    public static void main(String[] args) throws Exception {
        
        BinaryOperator<Integer> multiply = (x,y) -> x * y;

        System.out.println(multiply.apply(5, 2));

    }
}
