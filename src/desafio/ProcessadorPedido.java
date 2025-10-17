
public class ProcessadorPedido {
    private CalculadoraDesconto calculadoraDesconto;

    public ProcessadorPedido(CalculadoraDesconto calculadoraDesconto) {
        this.calculadoraDesconto = calculadoraDesconto;
    }

    public void processar(Pedido pedido, Desconto desconto, MetodoPagamento metodoPagamento) {
        System.out.println("Processando pedido para o cliente: " + pedido.getCliente().getNome());
        System.out.println("Valor original do pedido: R$" + pedido.getValor());

        calculadoraDesconto.aplicarDesconto(pedido, desconto);
        System.out.println("Valor do pedido após desconto: R$" + pedido.getValor());

        metodoPagamento.processarPagamento(pedido.getValor());
        System.out.println("Pedido processado com sucesso!");
    }
}
