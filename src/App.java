import java.util.function.BiFunction;

public class App {
    public static void main(String[] args) throws Exception {
        
        useNumber(() -> 2);

        useBiFunction((x,y) -> x*y);

        useBiFunction((x,y) -> {
            System.out.println("X "+x+" "+"Y "+y);
            return x*y;
        });

        useEmpty(() -> {});

        useEmpty(() -> {System.out.println("Hello empty");});

    }


    static void useBiFunction(BiFunction<Integer,Integer,Integer> biFunction){}

    static void useNumber(GetNumber getNumber){}

    static void useEmpty(Empty empty){}

    @FunctionalInterface
    interface GetNumber {
        int get();
    }

    @FunctionalInterface
    interface Empty{
        void empty();
    }
}
