
public class DescontoClienteComum implements Desconto {
    @Override
    public double aplicarDesconto(double valor) {
        return valor * 0.95; // 5% de desconto para clientes comuns
    }
}
