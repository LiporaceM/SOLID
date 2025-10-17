package ex2;

public class Relatorio {
    public static void main(String[] args) {
        GeradorRelatorio gerador = new GeradorRelatorio();
        gerador.gerar();

        PersistenciaRelatorio persistencia = new PersistenciaRelatorio();
        persistencia.salvarEmArquivo();
    }
}
