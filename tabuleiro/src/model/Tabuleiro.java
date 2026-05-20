package model;

import java.util.Random;

// SOLID - SRP: unica responsabilidade — gerenciar o estado e a estrutura do tabuleiro.
// GRASP - Information Expert: e o unico que conhece a matriz de celulas e quais foram reveladas.
// GRASP - Low Coupling: nao depende de View nem de Controller.
public class Tabuleiro {
    private static final int TAMANHO = 6;
    private static final int QTD_TESOUROS = 3;
    private static final int QTD_ARMADILHAS = 3;

    private final ElementoTabuleiro[][] celulas;
    private final boolean[][] reveladas;
    private int tesourosRestantes;

    public Tabuleiro() {
        celulas = new ElementoTabuleiro[TAMANHO][TAMANHO];
        reveladas = new boolean[TAMANHO][TAMANHO];
        tesourosRestantes = QTD_TESOUROS;
        inicializar();
    }

    private void inicializar() {
        for (int i = 0; i < TAMANHO; i++)
            for (int j = 0; j < TAMANHO; j++)
                celulas[i][j] = new Vazio();

        posicionar(new Tesouro(), QTD_TESOUROS);
        posicionar(new Armadilha(), QTD_ARMADILHAS);
    }

    private void posicionar(ElementoTabuleiro elemento, int quantidade) {
        Random rand = new Random();
        int colocados = 0;
        while (colocados < quantidade) {
            int i = rand.nextInt(TAMANHO);
            int j = rand.nextInt(TAMANHO);
            if (celulas[i][j] instanceof Vazio) {
                celulas[i][j] = elemento instanceof Tesouro ? new Tesouro() : new Armadilha();
                colocados++;
            }
        }
    }

    // GRASP - Information Expert: o tabuleiro e o unico responsavel por expor seus elementos.
    public ElementoTabuleiro getElemento(Posicao pos) {
        return celulas[pos.getLinha()][pos.getColuna()];
    }

    public void revelar(Posicao pos) {
        reveladas[pos.getLinha()][pos.getColuna()] = true;
        if (celulas[pos.getLinha()][pos.getColuna()] instanceof Tesouro) {
            tesourosRestantes--;
        }
    }

    public boolean foiRevelada(Posicao pos) {
        return reveladas[pos.getLinha()][pos.getColuna()];
    }

    public boolean dentroDoLimite(Posicao pos) {
        return pos.getLinha() >= 0 && pos.getLinha() < TAMANHO
            && pos.getColuna() >= 0 && pos.getColuna() < TAMANHO;
    }

    public boolean todosTesourosEncontrados() {
        return tesourosRestantes == 0;
    }

    public int getTamanho() { return TAMANHO; }
}
