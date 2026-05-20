package model;

// SOLID - SRP: unica responsabilidade — representar direcoes e calcular deslocamentos.
// GRASP - Information Expert: cada constante conhece seu proprio delta de linha e coluna,
// eliminando o switch (W/A/S/D) que existia no controller original.
public enum Movimento {
    W(-1, 0),
    S(1, 0),
    A(0, -1),
    D(0, 1);

    private final int deltaLinha;
    private final int deltaColuna;

    Movimento(int deltaLinha, int deltaColuna) {
        this.deltaLinha = deltaLinha;
        this.deltaColuna = deltaColuna;
    }

    public int getDeltaLinha() { return deltaLinha; }
    public int getDeltaColuna() { return deltaColuna; }

    public static Movimento fromString(String input) {
        try {
            return Movimento.valueOf(input.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
