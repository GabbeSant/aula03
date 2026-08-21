package alunos;

public class aluno {
    String aluno;
    int idade;
    double nota;

    public aluno(String aluno, int idade, double nota) {
        this.aluno = aluno;
        this.idade = idade;
        this.nota = nota;
    }

    public void exibirInformacoes() {
        // Correção dos especificadores: %s para String, %d para int, %.1f para double
        System.out.printf("O nome do aluno é %s \ncom a idade de %d \ne com a nota de %.1f\n", aluno, idade, nota);
    }

    public void verificarAprovacao() {
        if (nota < 7.0) {
            System.out.println("Status: Reprovado");
        } else {
            System.out.println("Status: Aprovado");
        }
    }
}