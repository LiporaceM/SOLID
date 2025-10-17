package ex3;

public class CalculadoraDesconto {

    public double calcular(Desconto desconto, double valor) {
        return desconto.calcular(valor);
    }

    public static void main(String[] args) {
        CalculadoraDesconto calc = new CalculadoraDesconto();
        System.out.println("Desconto VIP: " + calc.calcular(new DescontoVIP(), 100));
        System.out.println("Desconto Regular: " + calc.calcular(new DescontoRegular(), 100));
    }
}
