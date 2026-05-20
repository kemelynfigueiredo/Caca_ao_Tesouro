package model;

// GRASP - Information Expert: conhece e encapsula suas proprias coordenadas.
// SOLID - SRP: unica responsabilidade — representar e comparar posicoes no tabuleiro.
public class Posicao {
    private int linha;
    private int coluna;

    public Posicao(int linha, int coluna) {
        this.linha = linha;
        this.coluna = coluna;
    }

    public int getLinha() { return linha; }
    public int getColuna() { return coluna; }

    // Sobrescrito para permitir comparacao por valor (equals/hashCode),
    // necessario para verificar se duas posicoes sao a mesma celula.
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Posicao)) return false;
        Posicao outra = (Posicao) obj;
        return this.linha == outra.linha && this.coluna == outra.coluna;
    }

    @Override
    public int hashCode() {
        return 31 * linha + coluna;
    }

    @Override
    public String toString() {
        return "(" + linha + ", " + coluna + ")";
    }
}
