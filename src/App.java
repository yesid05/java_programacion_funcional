import java.util.function.Function;

public class App {
    public static void main(String[] args) throws Exception {
        
        Function<Integer,Integer> multiplyByThree = x -> {
            System.out.println("Multiply x "+x+" by 3 ");
            return x*3;
        };

        Function<Integer,Integer> addOne = multiplyByThree.compose(x -> {
            System.out.println("Add 1 to "+x);
            return x + 1;
        });
            

        Function<Integer,Integer> square = addOne.andThen(x -> {
            System.out.println("Squaring "+x);
            return x*x;
        });

        System.out.println(square.apply(3));

    }

}