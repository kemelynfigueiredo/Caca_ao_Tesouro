package model;

// SOLID - LSP: substitui ElementoTabuleiro sem alterar o contrato da classe base.
// GRASP - Polimorfismo: define seu proprio comportamento de interagir() e simbolo().
public class Vazio extends ElementoTabuleiro {
    @Override
    public int interagir() { return 0; }

    @Override
    public String simbolo() { return "."; }
}
