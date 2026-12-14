package Serviços;

import Modelos.Equipe;
import Modelos.Jogador;

public class Main {
    static void main() {

        Jogador jogador = new Jogador("Fernando", "Nando", 17);
        Jogador jogador2 = new Jogador("Pedro", "Pe20", 20);

        Equipe equipe = new Equipe("Red dragons");

        equipe.adicionarJogador(jogador);
        equipe.adicionarJogador(jogador2);

        System.out.println("=== ARENA ===");
        System.out.println("Equipe: " + equipe.getNomeEquipe());
        System.out.println("Jogadores:");
        for (Jogador jogadores : equipe.getJogadores()) {
            System.out.println("Jogador: " + jogadores.getNome());
        }
    }
}
