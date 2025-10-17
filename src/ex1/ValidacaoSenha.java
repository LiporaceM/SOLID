package ex1;

public class ValidacaoSenha {
    public boolean validar(String senha) {
        return senha != null && senha.length() >= 8;
    }
}
