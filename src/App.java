public class App {
    public static void main(String[] args) throws Exception {
        
        App appChain = new App();

        appChain
            .doHi()
            .doBye();

    }

    public App doHi(){
        System.out.println("Hi");
        return this;
    }

    public App doBye(){
        System.out.println("Bye");
        return this;
    }

}