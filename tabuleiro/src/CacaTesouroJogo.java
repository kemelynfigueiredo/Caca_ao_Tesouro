import controller.JogoController;
import model.Jogador;
import model.Tabuleiro;
import view.JogoView;

import java.util.Scanner;

// MVC - ponto de entrada: instancia as tres camadas (Model, View, Controller) e inicia o jogo.
// SOLID - SRP: nenhuma logica aqui, apenas composicao e delegacao ao Controller.
public class CacaTesouroJogo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Model
        Tabuleiro tabuleiro = new Tabuleiro();
        Jogador jogador = new Jogador();

        // View
        JogoView view = new JogoView();

        // Controller — recebe Model e View por injecao (SOLID - DIP)
        JogoController controller = new JogoController(tabuleiro, jogador, view, scanner);
        controller.iniciar();

        scanner.close();
    }
}
