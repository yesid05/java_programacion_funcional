import java.util.function.BiFunction;

public class App {
    public static void main(String[] args) throws Exception {
        
        StringOperation stringOperation = () -> 5;
        stringOperation.operate("Jhon");

        DoOperation doOperation = text -> System.out.println(text);
        doOperation.doOpperation(5, "Doe");

    }

    @FunctionalInterface
    interface StringOperation{
        int getAmount();

        default void operate(String text){
            int x = getAmount();

            while (x-- > 0) {
                System.out.println(text+" "+x);
            }
        }
    }

    @FunctionalInterface
    interface DoOperation{
        void take(String text);

        default void doOpperation(int x,String text){
            while (x-- > 0) {
                take(text+" "+x);
            }
        }

    }

}
