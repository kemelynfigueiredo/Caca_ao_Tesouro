package view;

import model.Armadilha;
import model.ElementoTabuleiro;
import model.Posicao;
import model.Tabuleiro;
import model.Tesouro;

// MVC - View: unica classe responsavel por toda saida para o usuario (System.out).
// SOLID - SRP: nenhum outro metodo de outra classe imprime na tela.
// GRASP - Low Coupling: recebe apenas os dados necessarios para exibir, sem conhecer o Controller.
public class JogoView {

    public void exibirBoasVindas() {
        System.out.println("=== Bem-vindo ao Caca ao Tesouro! ===");
        System.out.println("Legenda: @ = voce | T = tesouro | X = armadilha | . = vazio | ? = nao revelado");
    }

    // GRASP - Information Expert: a View pergunta ao Tabuleiro o que precisa saber
    // para exibir (foiRevelada, getElemento, getTamanho), sem acessar internos diretamente.
    public void exibirTabuleiro(Tabuleiro tabuleiro, Posicao posJogador) {
        int tam = tabuleiro.getTamanho();
        System.out.println("\n  0 1 2 3 4 5");
        for (int i = 0; i < tam; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < tam; j++) {
                Posicao pos = new Posicao(i, j);
                if (pos.equals(posJogador)) {
                    System.out.print("@ ");
                } else if (tabuleiro.foiRevelada(pos)) {
                    // GRASP - Polimorfismo: simbolo() e chamado na abstracao ElementoTabuleiro,
                    // sem precisar saber se e Tesouro, Armadilha ou Vazio.
                    System.out.print(tabuleiro.getElemento(pos).simbolo() + " ");
                } else {
                    System.out.print("? ");
                }
            }
            System.out.println();
        }
    }

    public void exibirStatus(Posicao pos, int pontos, int movimentosRestantes) {
        System.out.println("Posicao: " + pos
            + " | Pontos: " + pontos
            + " | Movimentos restantes: " + movimentosRestantes);
    }

    public void exibirElementoEncontrado(ElementoTabuleiro elemento, int pontos) {
        String descricao;
        if (elemento instanceof Tesouro) descricao = "Tesouro";
        else if (elemento instanceof Armadilha) descricao = "Armadilha";
        else descricao = "Celula vazia";

        String pontuacao = (pontos >= 0 ? "+" : "") + pontos + " pontos";
        System.out.println("Voce encontrou: [" + elemento.simbolo() + "] " + descricao + " (" + pontuacao + ")");
    }

    public void exibirCelulaJaVisitada() {
        System.out.println("Voce ja esteve nessa celula! Escolha outra direcao.");
    }

    public void exibirMovimentoInvalido() {
        System.out.println("Comando invalido. Use W, A, S ou D.");
    }

    public void exibirForaDoTabuleiro() {
        System.out.println("Movimento fora do tabuleiro!");
    }

    public void solicitarMovimento() {
        System.out.print("Mover (W=cima / S=baixo / A=esquerda / D=direita): ");
    }

    public void exibirFimDeJogo(boolean todosEncontrados, int pontos) {
        System.out.println("\n=== Fim de jogo! ===");
        if (todosEncontrados) {
            System.out.println("Voce encontrou todos os tesouros!");
        } else {
            System.out.println("Seus movimentos acabaram.");
        }
        System.out.println("Pontuacao final: " + pontos);
    }
}
