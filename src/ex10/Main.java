
public class Main {
    public static void main(String[] args) {
        Leitor leitor = new LeitorArquivo();
        Processador p = new Processador(leitor);
        p.processar();
    }
}
