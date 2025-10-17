
public class DescontoClienteVIP implements Desconto {
    @Override
    public double aplicarDesconto(double valor) {
        return valor * 0.85; // 15% de desconto para clientes VIP
    }
}
