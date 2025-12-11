import java.util.function.UnaryOperator;

public class App {
    public static void main(String[] args) throws Exception {
        
        UnaryOperator<String> quote = text -> "\"" + text + "\"!";

        System.out.println(quote.apply("Hello World"));

    }
}
