package model;

// SOLID - LSP: substitui ElementoTabuleiro sem alterar o contrato da classe base.
// GRASP - Polimorfismo: define seu proprio comportamento de interagir() e simbolo().
public class Tesouro extends ElementoTabuleiro {
    @Override
    public int interagir() { return 3; }

    @Override
    public String simbolo() { return "T"; }
}
