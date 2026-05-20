package model;

// SOLID - LSP: substitui ElementoTabuleiro sem alterar o contrato da classe base.
// GRASP - Polimorfismo: define seu proprio comportamento de interagir() e simbolo().
public class Armadilha extends ElementoTabuleiro {
    @Override
    public int interagir() { return -2; }

    @Override
    public String simbolo() { return "X"; }
}
