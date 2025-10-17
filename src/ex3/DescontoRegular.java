package ex3;

public class DescontoRegular implements Desconto {
    @Override
    public double calcular(double valor) {
        return valor * 0.9;
    }
}
