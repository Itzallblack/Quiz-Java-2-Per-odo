import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        new Cabecalho().escreva();

        List<Questao> questoes = criarQuestoes();

        int acertos = 0;
        for (int i = 0; i < questoes.size(); i++) {
            Questao questao = questoes.get(i);

            System.out.println("Questão " + (i + 1) + " de " + questoes.size());
            questao.escrevaQuestao();

            String resposta = questao.leiaResposta();
            if (questao.isCorreta(resposta)) {
                acertos++;
            }
        }

        int total = questoes.size();
        double media = (acertos * 100.0) / total;

        System.out.println("=".repeat(60));
        System.out.println("RESULTADO FINAL");
        System.out.println("=".repeat(60));
        System.out.println("Você acertou " + acertos + " de " + total + " questões.");
        System.out.println(String.format(Locale.forLanguageTag("pt-BR"),
                "Média de acerto: %.2f%%", media));
        System.out.println();
        System.out.println("Obrigado por participar do quiz!");
    }

    private static Questao criarQuestao(String pergunta, String a, String b, String c,
                                        String d, String e, String correta) {
        Questao q = new Questao();
        q.pergunta = pergunta;
        q.opcaoA = "A) " + a;
        q.opcaoB = "B) " + b;
        q.opcaoC = "C) " + c;
        q.opcaoD = "D) " + d;
        q.opcaoE = "E) " + e;
        q.correta = correta;
        return q;
    }

    private static List<Questao> criarQuestoes() {
        List<Questao> lista = new ArrayList<>();

        lista.add(criarQuestao(
                "O violino pertence a qual família de instrumentos?",
                "Metais", "Percussão", "Madeiras", "Cordas", "Teclas", "D"));

        lista.add(criarQuestao(
                "Quantas cordas tem um violão tradicional?",
                "4", "6", "5", "8", "12", "B"));

        lista.add(criarQuestao(
                "Quantas teclas tem um piano padrão?",
                "61", "76", "100", "92", "88", "E"));

        lista.add(criarQuestao(
                "Qual destes instrumentos pertence à família das madeiras, mesmo sendo feito de metal?",
                "Saxofone", "Trompete", "Trombone", "Tuba", "Trompa", "A"));

        lista.add(criarQuestao(
                "Em uma bateria, qual peça produz o som mais grave e é tocada com um pedal?",
                "Caixa", "Tom-tom", "Bumbo", "Prato de ataque", "Prato de condução", "C"));

        lista.add(criarQuestao(
                "Qual destes instrumentos da orquestra tem o som mais grave?",
                "Violino", "Contrabaixo acústico", "Violoncelo", "Flauta transversal", "Oboé", "B"));

        lista.add(criarQuestao(
                "Qual componente da guitarra elétrica converte a vibração das cordas em sinal elétrico?",
                "Ponte", "Tarraxa", "Captador", "Braço", "Traste", "C"));

        lista.add(criarQuestao(
                "Qual é a afinação padrão das cordas soltas do violão, da mais grossa para a mais fina?",
                "E B G D A E", "D A D G B E", "A D G C E A", "E A D G B E", "C G D A E B", "D"));

        lista.add(criarQuestao(
                "Qual pedal de efeito é usado para deixar o som da guitarra \"sujo\" e saturado?",
                "Delay", "Reverb", "Chorus", "Wah-wah", "Distorção", "E"));

        lista.add(criarQuestao(
                "Qual destes instrumentos de percussão consegue tocar notas musicais com alturas definidas?",
                "Xilofone", "Pandeiro", "Triângulo", "Caixa-clara", "Bumbo", "A"));

        lista.add(criarQuestao(
                "Qual é o nome do irmão de Billie Eilish, que co-escreve e produz as músicas dela?",
                "Jacob", "Finneas", "Dylan", "Noah", "Gabriel", "B"));

        lista.add(criarQuestao(
                "Qual é o álbum de estreia de Billie Eilish, lançado em 2019?",
                "Happier Than Ever", "Hit Me Hard and Soft", "When We All Fall Asleep, Where Do We Go?",
                "Guitar Songs", "Everything I Wanted", "C"));

        lista.add(criarQuestao(
                "Os títulos dos álbuns de Adele (19, 21, 25 e 30) fazem referência a quê?",
                "À data de lançamento de cada álbum", "Ao número de músicas de cada álbum",
                "À cidade onde cada álbum foi gravado", "À idade dela na fase em que cada álbum foi composto",
                "Ao número de prêmios que ela tinha ganhado", "D"));

        lista.add(criarQuestao(
                "A música \"Rolling in the Deep\", de Adele, faz parte de qual álbum?",
                "19", "25", "30", "23", "21", "E"));

        lista.add(criarQuestao(
                "Billie Eilish e Adele já gravaram músicas-tema de qual franquia de filmes?",
                "James Bond (007)", "Missão Impossível", "Velozes e Furiosos", "Harry Potter", "Star Wars", "A"));

        return lista;
    }
}
