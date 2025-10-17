
public class PagamentoBoleto implements MetodoPagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Processando pagamento de R$" + valor + " com boleto bancário.");
    }
}
