
public class Main {
    public static void main(String[] args) {
        // Criando instâncias dos componentes
        CalculadoraDesconto calculadoraDesconto = new CalculadoraDesconto();
        ProcessadorPedido processadorPedido = new ProcessadorPedido(calculadoraDesconto);

        // Cenário 1: Cliente comum pagando com cartão de crédito
        System.out.println("--- Cenário 1: Cliente Comum ---");
        Cliente clienteComum = new Cliente("João Silva", "joao.silva@email.com");
        Pedido pedidoComum = new Pedido(clienteComum, 200.0);
        Desconto descontoComum = new DescontoClienteComum();
        MetodoPagamento cartaoCredito = new PagamentoCartaoCredito();

        processadorPedido.processar(pedidoComum, descontoComum, cartaoCredito);

        System.out.println("\n------------------------------------\n");

        // Cenário 2: Cliente VIP pagando com boleto
        System.out.println("--- Cenário 2: Cliente VIP ---");
        Cliente clienteVIP = new Cliente("Maria Souza", "maria.souza@email.com");
        Pedido pedidoVIP = new Pedido(clienteVIP, 500.0);
        Desconto descontoVIP = new DescontoClienteVIP();
        MetodoPagamento boleto = new PagamentoBoleto();

        processadorPedido.processar(pedidoVIP, descontoVIP, boleto);
    }
}
