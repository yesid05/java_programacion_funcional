import java.util.List;
import java.util.Optional;

public class App {

    public Optional<List<String>> getAnimals(){
        return Optional.of(List.of("Cat","Dog","Rabbit"));
    }

    public static void main(String[] args) throws Exception {
        
        App app = new App();

        Optional<List<String>> animalOptional = app.getAnimals();

        List<String> animalList = animalOptional.orElseGet(() -> List.of("Lion", "Tiger"));

        //animalList.forEach(animal -> System.out.println(animal));

        animalOptional.ifPresent(animals -> animals.forEach(System.out::println));


    }

}