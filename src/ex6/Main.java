
public class Main {
    public static void main(String[] args) {
        VeiculoMotorizado veiculoMotorizado = new VeiculoMotorizado();
        System.out.println("Testando veículo motorizado:");
        veiculoMotorizado.acelerar();

        Bicicleta bicicleta = new Bicicleta();
        System.out.println("\nTestando bicicleta:");
        // A compilação falharia aqui, o que é o comportamento esperado.
        // bicicleta.acelerar();
    }
}
