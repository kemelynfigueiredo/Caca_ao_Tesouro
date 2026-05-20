package model;

// SOLID - OCP (Open/Closed Principle): aberta para extensão (novas subclasses),
// fechada para modificação (o controller nunca precisa mudar ao adicionar novos elementos).
// SOLID - LSP (Liskov Substitution): qualquer subclasse pode substituir ElementoTabuleiro
// sem quebrar o comportamento esperado pelo controller.
// GRASP - Polimorfismo: interagir() e simbolo() são sobrescritos por cada subclasse,
// eliminando a necessidade de if/switch para verificar o tipo do elemento.
public abstract class ElementoTabuleiro {
    public abstract int interagir();
    public abstract String simbolo();
}
