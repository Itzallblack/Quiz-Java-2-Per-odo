/**
 * Cabeçalho do quiz: UNIFAN - Engenharia de Software - Turma A | Marcos Antonio Rodrigues da Silva | Prof Brenno | Musica.
 * É escrito na tela assim que o programa é executado.
 */
public class Cabecalho {
    // TODO: troque pelos seus dados antes de entregar
    private final String faculdade = "NOME DA SUA FACULDADE";
    private final String aluno = "SEU NOME COMPLETO";
    private final String professor = "NOME DO PROFESSOR";
    private final String tema = "Instrumentos Musicais, Billie Eilish e Adele";

    public void escreva() {
        String linha = "=".repeat(60);
        System.out.println(linha);
        System.out.println("QUIZ - PERGUNTAS E RESPOSTAS");
        System.out.println(linha);
        System.out.println("Faculdade: " + faculdade);
        System.out.println("Aluno:     " + aluno);
        System.out.println("Professor: " + professor);
        System.out.println("Tema:      " + tema);
        System.out.println(linha);
        System.out.println();
    }
}
