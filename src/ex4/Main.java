package ex4;

class CalculadoraArea {
    public double calcularArea(Forma forma) {
        return forma.calcularArea();
    }
}

public class Main {
    public static void main(String[] args) {
        CalculadoraArea calc = new CalculadoraArea();
        System.out.println("Área do círculo: " + calc.calcularArea(new Circulo(5)));
        System.out.println("Área do retângulo: " + calc.calcularArea(new Retangulo(4, 6)));
    }
}
