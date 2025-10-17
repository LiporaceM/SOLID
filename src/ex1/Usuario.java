package ex1;

public class Usuario {
    public static void main(String[] args) {
        CadastroUsuario cadastro = new CadastroUsuario();
        EmailService emailService = new EmailService();
        ValidacaoSenha validacaoSenha = new ValidacaoSenha();

        cadastro.cadastrar("Ana", "ana@email.com");

        if (validacaoSenha.validar("senha1234")) {
            System.out.println("Senha válida.");
        } else {
            System.out.println("Senha inválida.");
        }

        emailService.enviarEmailBoasVindas("ana@email.com");
    }
}
