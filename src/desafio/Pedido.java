
public class Pedido {
    private Cliente cliente;
    private double valor;

    public Pedido(Cliente cliente, double valor) {
        this.cliente = cliente;
        this.valor = valor;
    }

    // Getters e Setters
    public Cliente getCliente() {
        return cliente;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
