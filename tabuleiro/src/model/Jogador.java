package model;

// SOLID - SRP: unica responsabilidade — gerenciar o estado do jogador (posicao, pontos, movimentos).
// GRASP - Information Expert: e o unico que conhece e controla seus proprios dados.
// GRASP - Low Coupling: nao depende de Tabuleiro, View nem Controller.
public class Jogador {
    private static final int MAX_MOVIMENTOS = 10;

    private Posicao posicao;
    private int pontos;
    private int movimentosRealizados;

    public Jogador() {
        this.posicao = new Posicao(0, 0);
        this.pontos = 0;
        this.movimentosRealizados = 0;
    }

    public Posicao getPosicao() { return posicao; }
    public int getPontos() { return pontos; }
    public int getMovimentosRealizados() { return movimentosRealizados; }
    public int getMovimentosRestantes() { return MAX_MOVIMENTOS - movimentosRealizados; }

    public void mover(Posicao novaPosicao) {
        this.posicao = novaPosicao;
        this.movimentosRealizados++;
    }

    public void adicionarPontos(int valor) {
        this.pontos += valor;
    }

    // GRASP - Information Expert: o jogador e o unico que sabe se atingiu seu limite.
    public boolean atingiuLimiteMovimentos() {
        return movimentosRealizados >= MAX_MOVIMENTOS;
    }
}
