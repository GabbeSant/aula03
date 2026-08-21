package alunos;

public class Main {
    public static void main(String[] args) {
        // Instanciando o primeiro aluno
        aluno aluno1 = new aluno("Garibas", 20, 8.5);
        
        // Instanciando o segundo aluno
        aluno aluno2 = new aluno("Maria", 19, 5.5);

        // Operações para o primeiro aluno
        System.out.println("=== ALUNO 1 ===");
        aluno1.exibirInformacoes();
        aluno1.verificarAprovacao();

        System.out.println("\n=== ALUNO 2 ===");
        // Operações para o segundo aluno
        aluno2.exibirInformacoes();
        aluno2.verificarAprovacao();
    }
}