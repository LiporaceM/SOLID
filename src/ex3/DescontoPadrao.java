package ex3;

public class DescontoPadrao implements Desconto {
    @Override
    public double calcular(double valor) {
        return valor;
    }
}
