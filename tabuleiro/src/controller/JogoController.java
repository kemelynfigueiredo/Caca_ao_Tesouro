package controller;

import java.util.Scanner;

import model.ElementoTabuleiro;
import model.Jogador;
import model.Movimento;
import model.Posicao;
import model.Tabuleiro;
import view.JogoView;

// MVC - Controller: coordena as interacoes entre Model (Tabuleiro, Jogador) e View (JogoView).
// SOLID - SRP: responsavel apenas pelo fluxo e regras do jogo, sem imprimir nada diretamente.
// GRASP - Controller: recebe os eventos do usuario e decide o que fazer com eles.
// GRASP - Low Coupling: depende das abstracoes (ElementoTabuleiro), nao das subclasses concretas.
public class JogoController {
    private final Tabuleiro tabuleiro;
    private final Jogador jogador;
    private final JogoView view;
    private final Scanner scanner;

    // SOLID - DIP (Dependency Inversion): recebe as dependencias pelo construtor,
    // facilitando substituicao (ex: trocar JogoView por uma versao grafica no futuro).
    public JogoController(Tabuleiro tabuleiro, Jogador jogador, JogoView view, Scanner scanner) {
        this.tabuleiro = tabuleiro;
        this.jogador = jogador;
        this.view = view;
        this.scanner = scanner;
    }

    public void iniciar() {
        view.exibirBoasVindas();
        interagirComCelulaAtual();

        while (!jogoTerminou()) {
            view.exibirTabuleiro(tabuleiro, jogador.getPosicao());
            view.exibirStatus(jogador.getPosicao(), jogador.getPontos(), jogador.getMovimentosRestantes());

            Posicao novaPosicao = lerMovimento();
            if (novaPosicao == null) continue;

            if (tabuleiro.foiRevelada(novaPosicao)) {
                view.exibirCelulaJaVisitada();
                continue;
            }

            jogador.mover(novaPosicao);
            interagirComCelulaAtual();
        }

        view.exibirTabuleiro(tabuleiro, jogador.getPosicao());
        view.exibirFimDeJogo(tabuleiro.todosTesourosEncontrados(), jogador.getPontos());
    }

    private void interagirComCelulaAtual() {
        Posicao pos = jogador.getPosicao();
        if (!tabuleiro.foiRevelada(pos)) {
            // GRASP - Polimorfismo: interagir() e chamado na abstracao ElementoTabuleiro.
            // O controller nao sabe (nem precisa saber) se e Tesouro, Armadilha ou Vazio —
            // cada subclasse retorna o valor correto automaticamente.
            ElementoTabuleiro elemento = tabuleiro.getElemento(pos);
            int resultado = elemento.interagir();
            jogador.adicionarPontos(resultado);
            tabuleiro.revelar(pos);
            view.exibirElementoEncontrado(elemento, resultado);
        }
    }

    private Posicao lerMovimento() {
        view.solicitarMovimento();
        // GRASP - Movimento (enum) conhece seus proprios deltas,
        // eliminando o switch manual que existia no codigo original.
        Movimento mov = Movimento.fromString(scanner.next());

        if (mov == null) {
            view.exibirMovimentoInvalido();
            return null;
        }

        Posicao atual = jogador.getPosicao();
        Posicao nova = new Posicao(
            atual.getLinha() + mov.getDeltaLinha(),
            atual.getColuna() + mov.getDeltaColuna()
        );

        if (!tabuleiro.dentroDoLimite(nova)) {
            view.exibirForaDoTabuleiro();
            return null;
        }

        return nova;
    }

    // GRASP - Information Expert: o controller consulta Jogador e Tabuleiro,
    // que sao os experts de seus proprios estados, para decidir se o jogo terminou.
    private boolean jogoTerminou() {
        return jogador.atingiuLimiteMovimentos() || tabuleiro.todosTesourosEncontrados();
    }
}
