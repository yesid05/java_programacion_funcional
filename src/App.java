import java.time.LocalDate;
import java.util.function.Function;

public class App {
    public static void main(String[] args) throws Exception {
        
        Function<Integer,String> addZeros = x -> x < 10 ? "0" + x : String.valueOf(x);

        TriFunction<Integer,Integer,Integer, LocalDate> parseDate = (day,month,year) -> LocalDate.parse(year+"-"+addZeros.apply(month)+"-"+addZeros.apply(day));

        System.out.println(parseDate.apply(5, 1, 1994));

    }

    @FunctionalInterface 
    interface TriFunction<A,B,C,D>{
            D apply(A a,B b,C c);
    }
}
