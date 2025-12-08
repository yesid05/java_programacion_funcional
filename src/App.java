import java.util.function.Function;

public class App {
    public static void main(String[] args) throws Exception {
        
        Function<Integer, Integer> square = new Function<Integer,Integer>() {
            @Override
            public Integer apply(Integer t) {
                return t*t;
            }
        };

        System.out.println(square.apply(5));

    }
}
