
public class Main {
    public static void main(String[] args) {
        AveQueVoa aveQueVoa = new AveQueVoa();
        System.out.println("Testando ave que voa:");
        aveQueVoa.voar();

        Pinguim pinguim = new Pinguim();
        System.out.println("\nTestando pinguim:");
        // A compilação falharia aqui, o que é o comportamento esperado.
        // pinguim.voar(); 
    }
}
