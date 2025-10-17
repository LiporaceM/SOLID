
public class CalculadoraDesconto {
    public void aplicarDesconto(Pedido pedido, Desconto desconto) {
        double valorComDesconto = desconto.aplicarDesconto(pedido.getValor());
        pedido.setValor(valorComDesconto);
    }
}
