import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class App {
    public static void main(String[] args) throws Exception {
        
        List<String> heros = getList("Hulk","Iron Man", "Black widow");

        Consumer<String> heroConsumer = hero -> System.out.println(hero); 
        heros.forEach(heroConsumer);

        System.out.println();

        heros.forEach(System.out::println);

    }

    static <T> List<T> getList(T... elements){
        return Arrays.asList(elements);
    }
}
