package Serviços;

import Modelos.Jogador;

public class Main {
    static void main() {

        Jogador jogador = new Jogador("Fernando","Nando", 17);

        System.out.println("=== Jogador Cadastrado ===");
        System.out.println("Jogador: " + jogador.getNome());
        System.out.println("Nickname: " + jogador.getNickname());
        System.out.println("Idade: " + jogador.getIdade());
    }
}
